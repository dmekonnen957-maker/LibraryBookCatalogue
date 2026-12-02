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

public class FavouriteBookAdapter extends RecyclerView.Adapter<FavouriteBookAdapter.BookViewHolder> {
    public interface Listener {
        void onFavouriteRemoved();
    }

    private final List<Book> books;
    private final Listener listener;

    public FavouriteBookAdapter(List<Book> books, Listener listener) {
        this.books = books;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = books.get(position);
        holder.title.setText(book.getTitle());
        holder.author.setText(book.getAuthor());
        holder.category.setText(book.getCategory());
        holder.cover.setImageResource(book.getCoverImage());
        holder.favourite.setImageResource(R.drawable.ic_favorite);
        holder.favourite.setColorFilter(ContextCompat.getColor(
                holder.itemView.getContext(), R.color.cover_coral));
        holder.favourite.setOnClickListener(v -> {
            int currentPosition = holder.getBindingAdapterPosition();
            if (currentPosition == RecyclerView.NO_POSITION) return;
            books.remove(currentPosition);
            notifyItemRemoved(currentPosition);
            listener.onFavouriteRemoved();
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
