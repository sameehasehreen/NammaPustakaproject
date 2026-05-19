package com.nammapustaka.ui.leaderboard;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.*;
import com.nammapustaka.R;
import com.nammapustaka.data.db.entities.Student;
import com.nammapustaka.data.repository.LibraryRepository;
import java.util.List;

public class LeaderboardFragment extends Fragment {

    private LibraryRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_leaderboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = new LibraryRepository(requireActivity().getApplication());

        RecyclerView rv = view.findViewById(R.id.rvLeaderboard);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        LeaderboardAdapter adapter = new LeaderboardAdapter();
        rv.setAdapter(adapter);

        repository.getLeaderboard().observe(getViewLifecycleOwner(), adapter::submitList);
    }

    // ─── Adapter ─────────────────────────────────────────────────────────────
    static class LeaderboardAdapter extends ListAdapter<Student, LeaderboardAdapter.VH> {
        LeaderboardAdapter() {
            super(new DiffUtil.ItemCallback<Student>() {
                @Override public boolean areItemsTheSame(@NonNull Student a, @NonNull Student b) { return a.id == b.id; }
                @Override public boolean areContentsTheSame(@NonNull Student a, @NonNull Student b) { return a.booksRead == b.booksRead; }
            });
        }

        @NonNull @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_leaderboard, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Student s = getItem(position);
            holder.tvRank.setText(String.valueOf(position + 1));
            holder.tvName.setText(s.name);
            holder.tvClass.setText(s.classSection);
            holder.tvBooksRead.setText(s.booksRead + " books");
            // Highlight top 3
            if (position == 0) holder.tvRank.setText("🥇");
            else if (position == 1) holder.tvRank.setText("🥈");
            else if (position == 2) holder.tvRank.setText("🥉");
        }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvRank, tvName, tvClass, tvBooksRead;
            VH(@NonNull View v) {
                super(v);
                tvRank      = v.findViewById(R.id.tvRank);
                tvName      = v.findViewById(R.id.tvName);
                tvClass     = v.findViewById(R.id.tvClass);
                tvBooksRead = v.findViewById(R.id.tvBooksRead);
            }
        }
    }
}
