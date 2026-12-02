package com.example.librarycatalogue.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.librarycatalogue.R;
import com.example.librarycatalogue.model.Book;

import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {
    public interface Listener {
        void onBookClick(Book book);
        void onFavouriteClick(Book book);
        boolean isFavourite(Book book);
    }

    private final List<Book> books;
    private final Listener listener;
    private final int itemWidth;

    public BookAdapter(List<Book> books, Listener listener, int itemWidth) {
        this.books = books;
        this.listener = listener;
        this.itemWidth = itemWidth;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        itemView.setLayoutParams(new RecyclerView.LayoutParams(
                itemWidth > 0 ? itemWidth : ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        return new BookViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = books.get(position);
        holder.title.setText(book.getTitle());
        holder.author.setText(book.getAuthor());
        holder.category.setText(book.getCategory());
        holder.cover.setImageResource(book.getCoverImage());

        boolean favourite = listener.isFavourite(book);
        holder.favourite.setImageResource(
                favourite ? R.drawable.ic_favorite : R.drawable.ic_favorite_outline);
        holder.favourite.setColorFilter(ContextCompat.getColor(holder.itemView.getContext(),
                favourite ? R.color.cover_coral : R.color.primary_blue));
        holder.itemView.setOnClickListener(view -> listener.onBookClick(book));
        holder.favourite.setOnClickListener(view -> {
            int currentPosition = holder.getBindingAdapterPosition();
            if (currentPosition == RecyclerView.NO_POSITION) return;
            listener.onFavouriteClick(book);
            notifyItemChanged(currentPosition);
        });
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        final TextView title;
        final TextView author;
        final TextView category;
        final ImageView cover;
        final ImageButton favourite;

        BookViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.book_title);
            author = itemView.findViewById(R.id.book_author);
            category = itemView.findViewById(R.id.book_category);
            cover = itemView.findViewById(R.id.book_cover_art);
            favourite = itemView.findViewById(R.id.book_favourite);
        }
    }
}
