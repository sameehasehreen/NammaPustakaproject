package com.nammapustaka.ui.dashboard;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.nammapustaka.R;
import com.nammapustaka.data.repository.LibraryRepository;

public class DashboardFragment extends Fragment {

    private LibraryRepository repository;
    private TextView tvTotalBooks, tvIssued, tvOverdue, tvStudents;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = new LibraryRepository(requireActivity().getApplication());

        tvTotalBooks = view.findViewById(R.id.tvTotalBooks);
        tvIssued     = view.findViewById(R.id.tvIssued);
        tvOverdue    = view.findViewById(R.id.tvOverdue);
        tvStudents   = view.findViewById(R.id.tvStudents);

        loadStats();
    }

    private void loadStats() {
        repository.getDashboardStats((totalBooks, issued, overdue, students) ->
                requireActivity().runOnUiThread(() -> {
                    tvTotalBooks.setText(String.valueOf(totalBooks));
                    tvIssued.setText(String.valueOf(issued));
                    tvOverdue.setText(String.valueOf(overdue));
                    tvStudents.setText(String.valueOf(students));
                    if (overdue > 0) tvOverdue.setTextColor(getResources().getColor(R.color.overdue_red, null));
                }));
    }
}
