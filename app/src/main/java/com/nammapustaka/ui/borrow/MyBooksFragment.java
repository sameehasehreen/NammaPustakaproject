package com.nammapustaka.ui.borrow;

import android.content.Intent;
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
import com.nammapustaka.ui.review.ReviewActivity;
import com.nammapustaka.utils.SessionManager;
import com.nammapustaka.viewmodel.BorrowViewModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class MyBooksFragment extends Fragment {

    private BorrowViewModel viewModel;
    private SessionManager session;
    private MyBooksAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_my_books, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        session   = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(BorrowViewModel.class);

        RecyclerView rv = view.findViewById(R.id.rvMyBooks);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new MyBooksAdapter(bookId -> {
            Intent i = new Intent(requireContext(), ReviewActivity.class);
            i.putExtra("book_id", bookId);
            startActivity(i);
        });
        rv.setAdapter(adapter);

        viewModel.getStudentTransactions(session.getUserId())
                .observe(getViewLifecycleOwner(), adapter::submitList);
    }

    // ─── Adapter ─────────────────────────────────────────────────────────────
    static class MyBooksAdapter extends ListAdapter<BorrowTransaction, MyBooksAdapter.VH> {
        interface ReviewClickListener { void onClick(int bookId); }
        private final ReviewClickListener listener;

        MyBooksAdapter(ReviewClickListener l) {
            super(new DiffUtil.ItemCallback<BorrowTransaction>() {
                @Override public boolean areItemsTheSame(@NonNull BorrowTransaction a, @NonNull BorrowTransaction b) { return a.id == b.id; }
                @Override public boolean areContentsTheSame(@NonNull BorrowTransaction a, @NonNull BorrowTransaction b) { return a.status.equals(b.status); }
            });
            this.listener = l;
        }

        @NonNull @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_my_book, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            BorrowTransaction tx = getItem(position);
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());

            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase db = AppDatabase.getInstance(holder.itemView.getContext());
                com.nammapustaka.data.db.entities.Book book = db.bookDao().getBookByIdSync(tx.bookId);
                holder.itemView.post(() -> {
                    holder.tvTitle.setText(book != null ? book.title : "Unknown");
                    holder.tvStatus.setText("Status: " + tx.status);
                    if (tx.dueDate > 0)
                        holder.tvDue.setText("Due: " + sdf.format(new Date(tx.dueDate)));
                    else
                        holder.tvDue.setText("");

                    if (tx.isOverdue()) {
                        holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.overdue_red));
                    }

                    // Show Review button only if returned
                    if ("RETURNED".equals(tx.status)) {
                        holder.btnReview.setVisibility(View.VISIBLE);
                        holder.btnReview.setOnClickListener(v -> listener.onClick(tx.bookId));
                    } else {
                        holder.btnReview.setVisibility(View.GONE);
                    }
                });
            });
        }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvTitle, tvStatus, tvDue;
            android.widget.Button btnReview;
            VH(@NonNull View v) {
                super(v);
                tvTitle   = v.findViewById(R.id.tvMyBookTitle);
                tvStatus  = v.findViewById(R.id.tvMyBookStatus);
                tvDue     = v.findViewById(R.id.tvMyBookDue);
                btnReview = v.findViewById(R.id.btnWriteReview);
            }
        }
    }
}
