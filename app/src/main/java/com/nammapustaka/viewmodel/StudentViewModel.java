package com.nammapustaka.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.nammapustaka.data.db.entities.Student;
import com.nammapustaka.data.repository.LibraryRepository;
import java.util.List;

public class StudentViewModel extends AndroidViewModel {

    private final LibraryRepository repository;
    public final LiveData<List<Student>> allStudents;
    public final LiveData<List<Student>> leaderboard;

    public StudentViewModel(@NonNull Application application) {
        super(application);
        repository = new LibraryRepository(application);
        allStudents = repository.getAllStudents();
        leaderboard = repository.getLeaderboard();
    }

    public void addStudent(Student student) {
        repository.insertStudent(student);
    }
}
