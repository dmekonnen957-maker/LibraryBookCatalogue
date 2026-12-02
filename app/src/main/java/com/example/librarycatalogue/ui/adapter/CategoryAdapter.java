package com.example.librarycatalogue.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.librarycatalogue.R;
import com.example.librarycatalogue.ui.categories.LibraryCategory;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {
    public interface Listener {
        void onEditCategory(LibraryCategory category, int position);
        void onDeleteCategory(LibraryCategory category, int position);
    }

    private final List<LibraryCategory> categories;
    private final Listener listener;

    public CategoryAdapter(List<LibraryCategory> categories, Listener listener) {
        this.categories = categories;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category_card, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        LibraryCategory category = categories.get(position);
        holder.name.setText(category.getName());
        holder.count.setText(holder.itemView.getResources()
                .getQuantityString(R.plurals.book_count, category.getBookCount(), category.getBookCount()));
        holder.art.setImageResource(category.getIllustration());
        holder.card.setCardBackgroundColor(ContextCompat.getColor(
                holder.itemView.getContext(), category.getColor()));
        holder.more.setOnClickListener(view -> {
            int currentPosition = holder.getBindingAdapterPosition();
            if (currentPosition == RecyclerView.NO_POSITION) return;
            LibraryCategory selected = categories.get(currentPosition);
            PopupMenu menu = new PopupMenu(holder.itemView.getContext(), holder.more);
            menu.getMenu().add(0, R.id.action_edit_category, 0, R.string.edit);
            menu.getMenu().add(0, R.id.action_delete_category, 1, R.string.delete);
            menu.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == R.id.action_edit_category) {
                    listener.onEditCategory(selected, currentPosition);
                    return true;
                }
                if (item.getItemId() == R.id.action_delete_category) {
                    listener.onDeleteCategory(selected, currentPosition);
                    return true;
                }
                return false;
            });
            menu.show();
        });
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class CategoryViewHolder extends RecyclerView.ViewHolder {
        final MaterialCardView card;
        final TextView name;
        final TextView count;
        final ImageView art;
        final View more;

        CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.category_card);
            name = itemView.findViewById(R.id.category_card_name);
            count = itemView.findViewById(R.id.category_book_count);
            art = itemView.findViewById(R.id.category_art);
            more = itemView.findViewById(R.id.category_more);
        }
    }
}
