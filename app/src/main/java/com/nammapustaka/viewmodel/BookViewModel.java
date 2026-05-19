package com.nammapustaka.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.*;
import com.nammapustaka.data.db.entities.Book;
import com.nammapustaka.data.repository.LibraryRepository;
import java.util.List;

public class BookViewModel extends AndroidViewModel {

    private final LibraryRepository repository;
    private final MutableLiveData<String> searchQuery = new MutableLiveData<>("");
    private final MutableLiveData<String> selectedCategory = new MutableLiveData<>("ALL");

    public final LiveData<List<Book>> books;

    public BookViewModel(@NonNull Application application) {
        super(application);
        repository = new LibraryRepository(application);

        // Switch between search / category / all based on live data
        books = Transformations.switchMap(searchQuery, query -> {
            if (query == null || query.isEmpty()) {
                String cat = selectedCategory.getValue();
                if (cat == null || cat.equals("ALL")) {
                    return repository.getAllBooks();
                } else {
                    return repository.getBooksByCategory(cat);
                }
            }
            return repository.searchBooks(query);
        });
    }

    public void setSearchQuery(String query) { searchQuery.setValue(query); }
    public void setCategory(String category) {
        selectedCategory.setValue(category);
        searchQuery.setValue(""); // reset search when filtering
    }

    public LiveData<Book> getBookById(int id) { return repository.getBookById(id); }

    public void addBook(Book book, Runnable onComplete) {
        repository.insertBook(book, onComplete);
    }

    public void updateBook(Book book) { repository.updateBook(book); }
    public void deleteBook(Book book) { repository.deleteBook(book); }

    public void saveKannadaSummary(int bookId, String summary) {
        repository.updateKannadaSummary(bookId, summary);
    }
}
