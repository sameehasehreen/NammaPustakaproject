package com.nammapustaka.ui.overdue;

import android.graphics.Color;
import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.*;
import com.nammapustaka.R;
import com.nammapustaka.data.db.AppDatabase;
import com.nammapustaka.data.db.entities.BorrowTransaction;
import com.nammapustaka.viewmodel.BorrowViewModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class OverdueFragment extends Fragment {

    private BorrowViewModel viewModel;
    private OverdueAdapter adapter;
    private TextView tvEmpty;
    private AppDatabase db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_overdue, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(BorrowViewModel.class);
        db = AppDatabase.getInstance(requireContext());

        tvEmpty = view.findViewById(R.id.tvEmpty);
        RecyclerView rv = view.findViewById(R.id.rvOverdue);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new OverdueAdapter();
        rv.setAdapter(adapter);

        viewModel.overdueTransactions.observe(getViewLifecycleOwner(), list -> {
            if (list == null || list.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                rv.setVisibility(View.GONE);
            } else {
                tvEmpty.setVisibility(View.GONE);
                rv.setVisibility(View.VISIBLE);
                adapter.submitList(list);
            }
        });
    }

    // ─── Simple inline adapter ────────────────────────────────────────────────
    static class OverdueAdapter extends ListAdapter<BorrowTransaction, OverdueAdapter.VH> {

        private AppDatabase db;

        OverdueAdapter() {
            super(new DiffUtil.ItemCallback<BorrowTransaction>() {
                @Override public boolean areItemsTheSame(@NonNull BorrowTransaction a, @NonNull BorrowTransaction b) { return a.id == b.id; }
                @Override public boolean areContentsTheSame(@NonNull BorrowTransaction a, @NonNull BorrowTransaction b) { return a.status.equals(b.status); }
            });
        }

        @NonNull @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_overdue, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            BorrowTransaction tx = getItem(position);
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());

            // Load book & student names asynchronously
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase localDb = AppDatabase.getInstance(holder.itemView.getContext());
                com.nammapustaka.data.db.entities.Book book = localDb.bookDao().getBookByIdSync(tx.bookId);
                com.nammapustaka.data.db.entities.Student student = localDb.studentDao().getStudentByIdSync(tx.studentId);
                holder.itemView.post(() -> {
                    holder.tvBookTitle.setText(book != null ? book.title : "Unknown Book");
                    holder.tvStudent.setText(student != null ? student.name : "Unknown Student");
                    holder.tvDueDate.setText("Due: " + sdf.format(new Date(tx.dueDate)));
                    // Red color for overdue
                    holder.tvDueDate.setTextColor(Color.RED);
                });
            });
        }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvBookTitle, tvStudent, tvDueDate;
            VH(@NonNull View v) {
                super(v);
                tvBookTitle = v.findViewById(R.id.tvBookTitle);
                tvStudent   = v.findViewById(R.id.tvStudent);
                tvDueDate   = v.findViewById(R.id.tvDueDate);
            }
        }
    }
}
