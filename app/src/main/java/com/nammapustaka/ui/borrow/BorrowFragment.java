package com.nammapustaka.ui.borrow;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.nammapustaka.R;
import com.nammapustaka.data.db.AppDatabase;
import com.nammapustaka.data.db.entities.*;
import com.nammapustaka.utils.QrUtils;
import com.nammapustaka.viewmodel.BorrowViewModel;
import java.util.List;
import java.util.concurrent.Executors;

public class BorrowFragment extends Fragment {

    private BorrowViewModel viewModel;
    private TextView tvScannedBook, tvStatus;
    private Button btnScanIssue, btnScanReturn;
    private AppDatabase db;

    private Book scannedBook = null;
    private BorrowTransaction activeTransaction = null;

    private final ActivityResultLauncher<Intent> qrLauncherIssue =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == getActivity().RESULT_OK && result.getData() != null) {
                    String qrData = result.getData().getStringExtra(QrScanActivity.EXTRA_QR_RESULT);
                    handleQrForIssue(qrData);
                }
            });

    private final ActivityResultLauncher<Intent> qrLauncherReturn =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == getActivity().RESULT_OK && result.getData() != null) {
                    String qrData = result.getData().getStringExtra(QrScanActivity.EXTRA_QR_RESULT);
                    handleQrForReturn(qrData);
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_borrow, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(BorrowViewModel.class);
        db = AppDatabase.getInstance(requireContext());

        tvScannedBook = view.findViewById(R.id.tvScannedBook);
        tvStatus      = view.findViewById(R.id.tvStatus);
        btnScanIssue  = view.findViewById(R.id.btnScanIssue);
        btnScanReturn = view.findViewById(R.id.btnScanReturn);

        btnScanIssue.setOnClickListener(v ->
                qrLauncherIssue.launch(new Intent(requireContext(), QrScanActivity.class)));

        btnScanReturn.setOnClickListener(v ->
                qrLauncherReturn.launch(new Intent(requireContext(), QrScanActivity.class)));
    }

    private void handleQrForIssue(String qrData) {
        int bookId = QrUtils.parseBookId(qrData);
        if (bookId < 0) { showStatus("Invalid QR code"); return; }

        Executors.newSingleThreadExecutor().execute(() -> {
            Book book = db.bookDao().getBookByIdSync(bookId);
            requireActivity().runOnUiThread(() -> {
                if (book == null) { showStatus("Book not found in catalog"); return; }
                if (book.availableCopies() <= 0) { showStatus("No copies available"); return; }
                scannedBook = book;
                tvScannedBook.setText("Book: " + book.title);
                showStudentPicker(book);
            });
        });
    }

    private void showStudentPicker(Book book) {
        db.studentDao().getAllStudents().observe(getViewLifecycleOwner(), students -> {
            if (students == null || students.isEmpty()) {
                showStatus("No students found. Add students first.");
                return;
            }
            String[] names = students.stream().map(s -> s.name + " (" + s.rollNumber + ")").toArray(String[]::new);
            new AlertDialog.Builder(requireContext())
                    .setTitle("Select Student to Issue")
                    .setItems(names, (dialog, which) -> {
                        Student student = students.get(which);
                        viewModel.issueBook(book.id, student.id, () ->
                                requireActivity().runOnUiThread(() ->
                                        showStatus("✓ Issued \"" + book.title + "\" to " + student.name)));
                    })
                    .show();
        });
    }

    private void handleQrForReturn(String qrData) {
        int bookId = QrUtils.parseBookId(qrData);
        if (bookId < 0) { showStatus("Invalid QR code"); return; }

        Executors.newSingleThreadExecutor().execute(() -> {
            Book book = db.bookDao().getBookByIdSync(bookId);
            BorrowTransaction tx = db.transactionDao().getActiveTransactionForBook(bookId);
            requireActivity().runOnUiThread(() -> {
                if (book == null) { showStatus("Book not found"); return; }
                if (tx == null) { showStatus("No active loan for this book"); return; }
                viewModel.returnBook(book.id, tx.id, tx.studentId, () ->
                        requireActivity().runOnUiThread(() ->
                                showStatus("✓ Returned: " + book.title)));
            });
        });
    }

    private void showStatus(String msg) {
        tvStatus.setText(msg);
        tvStatus.setVisibility(View.VISIBLE);
    }
}
