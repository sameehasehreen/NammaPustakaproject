package com.nammapustaka.ui.student;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.nammapustaka.R;
import com.nammapustaka.data.db.entities.Student;
import com.nammapustaka.utils.SessionManager;
import com.nammapustaka.viewmodel.StudentViewModel;

public class AddStudentActivity extends AppCompatActivity {

    private EditText etName, etRoll, etClass;
    private Button btnSave;
    private StudentViewModel viewModel;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        session  = new SessionManager(this);
        viewModel = new ViewModelProvider(this).get(StudentViewModel.class);

        etName  = findViewById(R.id.etStudentName);
        etRoll  = findViewById(R.id.etRollNumber);
        etClass = findViewById(R.id.etClass);
        btnSave = findViewById(R.id.btnSaveStudent);

        btnSave.setOnClickListener(v -> saveStudent());
    }

    private void saveStudent() {
        String name  = etName.getText().toString().trim();
        String roll  = etRoll.getText().toString().trim();
        String cls   = etClass.getText().toString().trim();

        if (name.isEmpty() || roll.isEmpty()) {
            Toast.makeText(this, "Name and Roll Number are required", Toast.LENGTH_SHORT).show();
            return;
        }

        Student s = new Student();
        s.name         = name;
        s.rollNumber   = roll;
        s.classSection = cls;
        s.schoolCode   = session.getSchoolCode();
        s.booksRead    = 0;
        s.badges       = "";

        viewModel.addStudent(s);
        Toast.makeText(this, "Student added: " + name, Toast.LENGTH_SHORT).show();
        finish();
    }
}
