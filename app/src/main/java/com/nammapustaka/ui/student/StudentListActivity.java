package com.nammapustaka.ui.student;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.*;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.nammapustaka.R;
import com.nammapustaka.data.db.entities.Student;
import com.nammapustaka.viewmodel.StudentViewModel;
import java.util.List;

public class StudentListActivity extends AppCompatActivity {

    private StudentViewModel viewModel;
    private StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        viewModel = new ViewModelProvider(this).get(StudentViewModel.class);

        RecyclerView rv = findViewById(R.id.rvStudents);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StudentAdapter();
        rv.setAdapter(adapter);

        viewModel.allStudents.observe(this, adapter::submitList);

        FloatingActionButton fab = findViewById(R.id.fabAddStudent);
        fab.setOnClickListener(v ->
                startActivity(new Intent(this, AddStudentActivity.class)));
    }

    // ─── Inline adapter ───────────────────────────────────────────────────────
    static class StudentAdapter extends ListAdapter<Student, StudentAdapter.VH> {
        StudentAdapter() {
            super(new DiffUtil.ItemCallback<Student>() {
                @Override public boolean areItemsTheSame(@NonNull Student a, @NonNull Student b) { return a.id == b.id; }
                @Override public boolean areContentsTheSame(@NonNull Student a, @NonNull Student b) { return a.name.equals(b.name); }
            });
        }

        @NonNull @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_student, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Student s = getItem(position);
            holder.tvName.setText(s.name);
            holder.tvRoll.setText("Roll: " + s.rollNumber + "  |  Class: " + s.classSection);
            holder.tvBooks.setText("Books read: " + s.booksRead);
        }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvName, tvRoll, tvBooks;
            VH(@NonNull View v) {
                super(v);
                tvName  = v.findViewById(R.id.tvStudentName);
                tvRoll  = v.findViewById(R.id.tvRollClass);
                tvBooks = v.findViewById(R.id.tvBooksRead);
            }
        }
    }
}
