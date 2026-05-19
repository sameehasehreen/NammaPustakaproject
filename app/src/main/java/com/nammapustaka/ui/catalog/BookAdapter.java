package com.nammapustaka.ui.catalog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.nammapustaka.R;
import com.nammapustaka.data.db.entities.Book;
import java.io.File;
import java.util.List;

public class BookAdapter extends ListAdapter<Book, BookAdapter.BookViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(Book book);
    }

    private final OnBookClickListener listener;

    public BookAdapter(OnBookClickListener listener) {
        super(new DiffUtil.ItemCallback<Book>() {
            @Override public boolean areItemsTheSame(@NonNull Book a, @NonNull Book b) { return a.id == b.id; }
            @Override public boolean areContentsTheSame(@NonNull Book a, @NonNull Book b) {
                return a.title.equals(b.title) && a.issuedCopies == b.issuedCopies;
            }
        });
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book_grid, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        holder.bind(getItem(position), listener);
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCover;
        TextView tvTitle, tvAuthor, tvAvailable;

        BookViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCover    = itemView.findViewById(R.id.ivCover);
            tvTitle    = itemView.findViewById(R.id.tvTitle);
            tvAuthor   = itemView.findViewById(R.id.tvAuthor);
            tvAvailable = itemView.findViewById(R.id.tvAvailable);
        }

        void bind(Book book, OnBookClickListener listener) {
            tvTitle.setText(book.title);
            tvAuthor.setText(book.author);

            int avail = book.availableCopies();
            tvAvailable.setText("Available: " + avail);
            tvAvailable.setTextColor(avail > 0
                    ? itemView.getContext().getColor(R.color.available_green)
                    : itemView.getContext().getColor(R.color.overdue_red));

            if (book.coverImagePath != null && !book.coverImagePath.isEmpty()) {
                Glide.with(itemView.getContext())
                        .load(new File(book.coverImagePath))
                        .placeholder(R.drawable.ic_book_placeholder)
                        .centerCrop()
                        .into(ivCover);
            } else {
                ivCover.setImageResource(R.drawable.ic_book_placeholder);
            }

            itemView.setOnClickListener(v -> listener.onBookClick(book));
        }
    }
}
