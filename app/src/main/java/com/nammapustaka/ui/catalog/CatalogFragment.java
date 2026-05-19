package com.nammapustaka.ui.catalog;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.*;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.*;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.nammapustaka.R;
import com.nammapustaka.utils.SessionManager;
import com.nammapustaka.viewmodel.BookViewModel;

public class CatalogFragment extends Fragment {

    private BookViewModel viewModel;
    private BookAdapter adapter;
    private SessionManager session;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_catalog, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        session = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(BookViewModel.class);

        // RecyclerView — 2-column grid
        RecyclerView recyclerView = view.findViewById(R.id.rvBooks);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        adapter = new BookAdapter(book -> {
            Intent intent = new Intent(requireContext(), BookDetailActivity.class);
            intent.putExtra("book_id", book.id);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        // Search
        EditText etSearch = view.findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.setSearchQuery(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // Category chips
        ChipGroup chipGroup = view.findViewById(R.id.chipGroup);
        String[] categories = {"ALL", "Story", "Science", "History", "Poetry", "General"};
        for (String cat : categories) {
            Chip chip = new Chip(requireContext());
            chip.setText(cat);
            chip.setCheckable(true);
            chip.setChecked(cat.equals("ALL"));
            chip.setOnClickListener(v -> viewModel.setCategory(cat));
            chipGroup.addView(chip);
        }

        // Observe books
        viewModel.books.observe(getViewLifecycleOwner(), books -> adapter.submitList(books));

        // FAB — only visible to teachers
        FloatingActionButton fab = view.findViewById(R.id.fabAddBook);
        if (session.isTeacher()) {
            fab.setVisibility(View.VISIBLE);
            fab.setOnClickListener(v ->
                    startActivity(new Intent(requireContext(), AddBookActivity.class)));
        } else {
            fab.setVisibility(View.GONE);
        }
    }
}
