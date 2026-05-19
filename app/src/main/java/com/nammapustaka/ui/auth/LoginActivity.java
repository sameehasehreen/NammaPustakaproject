package com.nammapustaka.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputLayout;
import com.nammapustaka.R;
import com.nammapustaka.data.db.AppDatabase;
import com.nammapustaka.data.db.entities.Student;
import com.nammapustaka.ui.MainActivity;
import com.nammapustaka.utils.SessionManager;
import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {

    private RadioGroup roleGroup;
    private EditText etSchoolCode, etCredential, etPin;
    private TextInputLayout tilPin;
    private Button btnLogin;
    private SessionManager session;
    private static final String TEACHER_PIN = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        session = new SessionManager(this);
        if (session.isLoggedIn()) { goToMain(); return; }

        setContentView(R.layout.activity_login);

        roleGroup    = findViewById(R.id.roleGroup);
        etSchoolCode = findViewById(R.id.etSchoolCode);
        etCredential = findViewById(R.id.etCredential);
        etPin        = findViewById(R.id.etPin);
        tilPin       = findViewById(R.id.tilPin);
        btnLogin     = findViewById(R.id.btnLogin);

        roleGroup.setOnCheckedChangeListener((g, checkedId) ->
                tilPin.setVisibility(checkedId == R.id.rbTeacher ? View.VISIBLE : View.GONE));

        btnLogin.setOnClickListener(v -> attemptLogin());
    }

    private void attemptLogin() {
        String schoolCode = etSchoolCode.getText().toString().trim();
        String credential = etCredential.getText().toString().trim();
        if (schoolCode.isEmpty() || credential.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean isTeacher = roleGroup.getCheckedRadioButtonId() == R.id.rbTeacher;
        if (isTeacher) {
            String pin = etPin.getText().toString().trim();
            if (!pin.equals(TEACHER_PIN)) {
                Toast.makeText(this, "Incorrect PIN", Toast.LENGTH_SHORT).show();
                return;
            }
            session.saveSession(SessionManager.ROLE_TEACHER, 0, schoolCode);
            goToMain();
        } else {
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase db = AppDatabase.getInstance(this);
                Student student = db.studentDao().getStudentByRollAndSchool(credential, schoolCode);
                runOnUiThread(() -> {
                    if (student != null) {
                        session.saveSession(SessionManager.ROLE_STUDENT, student.id, schoolCode);
                        goToMain();
                    } else {
                        Toast.makeText(this, "Student not found. Contact your teacher.", Toast.LENGTH_LONG).show();
                    }
                });
            });
        }
    }

    private void goToMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
