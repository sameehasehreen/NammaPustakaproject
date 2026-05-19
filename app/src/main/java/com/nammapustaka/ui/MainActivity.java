package com.nammapustaka.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.nammapustaka.R;
import com.nammapustaka.ui.auth.LoginActivity;
import com.nammapustaka.ui.borrow.BorrowFragment;
import com.nammapustaka.ui.borrow.MyBooksFragment;
import com.nammapustaka.ui.catalog.CatalogFragment;
import com.nammapustaka.ui.dashboard.DashboardFragment;
import com.nammapustaka.ui.leaderboard.LeaderboardFragment;
import com.nammapustaka.ui.overdue.OverdueFragment;
import com.nammapustaka.ui.student.StudentListActivity;
import com.nammapustaka.utils.OverdueCheckWorker;
import com.nammapustaka.utils.SessionManager;

public class MainActivity extends AppCompatActivity {

    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        session = new SessionManager(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        OverdueCheckWorker.scheduleDaily(this);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Teacher menu: Dashboard, Catalog, Issue/Return, Overdue, Leaderboard
        // Student menu:           Catalog, My Books,              Leaderboard
        if (session.isTeacher()) {
            bottomNav.inflateMenu(R.menu.bottom_nav_teacher);
            switchFragment(R.id.nav_dashboard);
        } else {
            bottomNav.inflateMenu(R.menu.bottom_nav_student);
            switchFragment(R.id.nav_catalog);
        }

        bottomNav.setOnItemSelectedListener(item -> {
            switchFragment(item.getItemId());
            return true;
        });
    }

    private void switchFragment(int itemId) {
        Fragment fragment = null;
        if      (itemId == R.id.nav_dashboard)   fragment = new DashboardFragment();
        else if (itemId == R.id.nav_catalog)      fragment = new CatalogFragment();
        else if (itemId == R.id.nav_borrow)       fragment = new BorrowFragment();
        else if (itemId == R.id.nav_overdue)      fragment = new OverdueFragment();
        else if (itemId == R.id.nav_leaderboard)  fragment = new LeaderboardFragment();
        else if (itemId == R.id.nav_my_books)     fragment = new MyBooksFragment();
        if (fragment != null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, fragment).commit();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        // Show "Students" only to teacher
        menu.findItem(R.id.action_students).setVisible(session.isTeacher());
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_students) {
            startActivity(new Intent(this, StudentListActivity.class));
            return true;
        } else if (id == R.id.action_logout) {
            session.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
