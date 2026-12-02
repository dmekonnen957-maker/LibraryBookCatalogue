package com.example.librarycatalogue;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.librarycatalogue.data.sample.SampleBookData;
import com.example.librarycatalogue.model.Book;
import com.example.librarycatalogue.ui.adapter.BookAdapter;
import com.example.librarycatalogue.ui.adapter.CategoryAdapter;
import com.example.librarycatalogue.ui.adapter.FavouriteBookAdapter;
import com.example.librarycatalogue.ui.categories.LibraryCategory;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity
        implements CategoryAdapter.Listener, BookAdapter.Listener {
    private final List<LibraryCategory> categories = new ArrayList<>();
    private final List<Book> books = SampleBookData.getBooks();
    private final List<Book> favourites = new ArrayList<>();
    private int currentScreen = R.id.navigation_home;
    private int appearanceMode;
    private boolean notificationsEnabled = true;
    private boolean showingCatalogue;
    private CategoryAdapter categoryAdapter;
    private OnBackPressedCallback catalogueBackCallback;

    private final int[] categoryColors = {
            R.color.category_blue, R.color.category_teal, R.color.category_gold,
            R.color.category_violet, R.color.category_coral, R.color.category_green,
            R.color.category_navy, R.color.category_plum
    };
    private final int[] categoryIllustrations = {
            R.drawable.ic_menu_book, R.drawable.ic_code, R.drawable.ic_calculator,
            R.drawable.ic_network, R.drawable.ic_database, R.drawable.ic_brain,
            R.drawable.ic_category, R.drawable.ic_palette
    };
    private final String[] imageChoices = {
            "Library books", "Code", "Mathematics", "Network", "Database", "Ideas",
            "Knowledge grid", "Creative palette"
    };
    private final String[] colorChoices = {
            "Ocean blue", "Soft teal", "Warm gold", "Lavender", "Terracotta", "Sage green",
            "Midnight blue", "Berry plum"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        addDefaultCategories();

        BottomNavigationView navigation = findViewById(R.id.bottom_navigation);
        navigation.setOnItemSelectedListener(item -> {
            showScreen(item.getItemId());
            return true;
        });
        navigation.setSelectedItemId(currentScreen);
        catalogueBackCallback = new OnBackPressedCallback(false) {
            @Override
            public void handleOnBackPressed() {
                showScreen(R.id.navigation_home);
            }
        };
        getOnBackPressedDispatcher().addCallback(this, catalogueBackCallback);
    }

    private void addDefaultCategories() {
        String[] names = getResources().getStringArray(R.array.default_categories);
        int[] counts = {24, 18, 32, 14, 21, 11, 16, 9};
        for (int i = 0; i < names.length; i++) {
            categories.add(new LibraryCategory(names[i], categoryColors[i % categoryColors.length],
                    categoryIllustrations[i % categoryIllustrations.length], counts[i]));
        }
    }

    private void showScreen(int screenId) {
        showingCatalogue = false;
        if (catalogueBackCallback != null) catalogueBackCallback.setEnabled(false);
        currentScreen = screenId;
        int layout;
        if (screenId == R.id.navigation_categories) {
            layout = R.layout.fragment_categories;
        } else if (screenId == R.id.navigation_favourites) {
            layout = R.layout.fragment_favourites;
        } else if (screenId == R.id.navigation_settings) {
            layout = R.layout.fragment_settings;
        } else {
            currentScreen = R.id.navigation_home;
            layout = R.layout.fragment_home;
        }

        ViewGroup container = findViewById(R.id.screen_container);
        container.removeAllViews();
        View screen = LayoutInflater.from(this).inflate(layout, container, false);
        container.addView(screen);

        if (currentScreen == R.id.navigation_categories) {
            setupCategories(screen);
        } else if (currentScreen == R.id.navigation_home) {
            setupHome(screen);
        } else if (currentScreen == R.id.navigation_favourites) {
            setupFavourites(screen);
        } else if (currentScreen == R.id.navigation_settings) {
            setupSettings(screen);
        }
    }

    private void setupHome(View screen) {
        RecyclerView popularBooks = screen.findViewById(R.id.home_popular_recycler);
        popularBooks.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        popularBooks.setAdapter(new BookAdapter(
                new ArrayList<>(books.subList(0, Math.min(6, books.size()))),
                this, dpToPx(154)));

        int recentStart = Math.max(0, books.size() - 5);
        RecyclerView recentBooks = screen.findViewById(R.id.home_recent_recycler);
        recentBooks.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        recentBooks.setAdapter(new BookAdapter(
                new ArrayList<>(books.subList(recentStart, books.size())),
                this, dpToPx(154)));

        screen.findViewById(R.id.home_popular_view_all).setOnClickListener(v -> showCatalogue());
        screen.findViewById(R.id.home_recent_view_all).setOnClickListener(v -> showCatalogue());

        EditText search = screen.findViewById(R.id.search_input);
        search.setOnEditorActionListener((view, actionId, event) -> {
            Toast.makeText(this, R.string.search_coming_soon, Toast.LENGTH_SHORT).show();
            return true;
        });
        screen.findViewById(R.id.home_avatar).setOnClickListener(v ->
                ((BottomNavigationView) findViewById(R.id.bottom_navigation))
                        .setSelectedItemId(R.id.navigation_settings));
        screen.findViewById(R.id.notification_button).setOnClickListener(v ->
                Toast.makeText(this, R.string.no_new_notifications, Toast.LENGTH_SHORT).show());
    }

    private void showCatalogue() {
        showingCatalogue = true;
        catalogueBackCallback.setEnabled(true);
        ViewGroup container = findViewById(R.id.screen_container);
        container.removeAllViews();
        View screen = LayoutInflater.from(this).inflate(R.layout.fragment_book_list, container, false);
        container.addView(screen);
        setupCatalogue(screen);
    }

    private void setupCatalogue(View screen) {
        RecyclerView recycler = screen.findViewById(R.id.catalogue_recycler);
        recycler.setLayoutManager(new GridLayoutManager(this, 2));
        recycler.setAdapter(new BookAdapter(books, this, 0));
        screen.findViewById(R.id.catalogue_back_button).setOnClickListener(v ->
                showScreen(R.id.navigation_home));
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    public void onBookClick(Book book) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(book.getTitle())
                .setMessage(book.getAuthor() + "\n" + book.getCategory()
                        + "\n\n" + book.getDescription())
                .setPositiveButton(R.string.got_it, null)
                .show();
    }

    @Override
    public void onFavouriteClick(Book book) {
        for (int i = 0; i < favourites.size(); i++) {
            if (favourites.get(i).getId() == book.getId()) {
                favourites.remove(i);
                Toast.makeText(this, R.string.favourite_removed, Toast.LENGTH_SHORT).show();
                return;
            }
        }
        favourites.add(book);
        Toast.makeText(this, R.string.favourite_added, Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean isFavourite(Book book) {
        for (Book favourite : favourites) {
            if (favourite.getId() == book.getId()) return true;
        }
        return false;
    }

    private void setupFavourites(View screen) {
        RecyclerView recycler = screen.findViewById(R.id.favourites_recycler);
        View emptyState = screen.findViewById(R.id.favourites_empty_state);
        recycler.setLayoutManager(new GridLayoutManager(this, 2));
        recycler.setAdapter(new FavouriteBookAdapter(favourites, () -> {
            boolean empty = favourites.isEmpty();
            emptyState.setVisibility(empty ? View.VISIBLE : View.GONE);
            recycler.setVisibility(empty ? View.GONE : View.VISIBLE);
        }));
        boolean empty = favourites.isEmpty();
        emptyState.setVisibility(empty ? View.VISIBLE : View.GONE);
        recycler.setVisibility(empty ? View.GONE : View.VISIBLE);
    }

    private void setupCategories(View screen) {
        RecyclerView recyclerView = screen.findViewById(R.id.categories_recycler);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        categoryAdapter = new CategoryAdapter(categories, this);
        recyclerView.setAdapter(categoryAdapter);
        MaterialButton createButton = screen.findViewById(R.id.create_category_button);
        createButton.setOnClickListener(v -> showCategoryDialog(null, -1));
    }

    private void showCategoryDialog(LibraryCategory category, int position) {
        View form = LayoutInflater.from(this).inflate(R.layout.dialog_category, null);
        TextInputEditText nameInput = form.findViewById(R.id.category_name_input);
        Spinner colorSpinner = form.findViewById(R.id.category_color_spinner);
        Spinner imageSpinner = form.findViewById(R.id.category_image_spinner);
        setSpinnerOptions(colorSpinner, colorChoices);
        setSpinnerOptions(imageSpinner, imageChoices);

        if (category != null) {
            nameInput.setText(category.getName());
            colorSpinner.setSelection(indexOf(categoryColors, category.getColor()));
            imageSpinner.setSelection(indexOf(categoryIllustrations, category.getIllustration()));
        }

        String title = category == null ? getString(R.string.create_category) : getString(R.string.edit_category);
        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle(title)
                .setView(form)
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(category == null ? R.string.create : R.string.save, null)
                .create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = nameInput.getText() == null ? "" : nameInput.getText().toString().trim();
            if (name.isEmpty()) {
                nameInput.setError(getString(R.string.category_name_required));
                return;
            }
            int color = categoryColors[colorSpinner.getSelectedItemPosition()];
            int illustration = categoryIllustrations[imageSpinner.getSelectedItemPosition()];
            if (category == null) {
                categories.add(new LibraryCategory(name, color, illustration, 0));
                categoryAdapter.notifyItemInserted(categories.size() - 1);
            } else {
                category.setName(name);
                category.setColor(color);
                category.setIllustration(illustration);
                categoryAdapter.notifyItemChanged(position);
            }
            dialog.dismiss();
        });
    }

    private void setSpinnerOptions(Spinner spinner, String[] choices) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, choices);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private int indexOf(int[] values, int value) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == value) return i;
        }
        return 0;
    }

    @Override
    public void onEditCategory(LibraryCategory category, int position) {
        showCategoryDialog(category, position);
    }

    @Override
    public void onDeleteCategory(LibraryCategory category, int position) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.delete_category)
                .setMessage(getString(R.string.delete_category_confirmation, category.getName()))
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    categories.remove(position);
                    categoryAdapter.notifyItemRemoved(position);
                })
                .show();
    }

    private void setupSettings(View screen) {
        screen.findViewById(R.id.edit_profile_button).setOnClickListener(v -> showProfileDialog());
        screen.findViewById(R.id.language_setting).setOnClickListener(v -> showLanguageDialog());
        screen.findViewById(R.id.appearance_setting).setOnClickListener(v -> showAppearanceDialog());
        screen.findViewById(R.id.about_setting).setOnClickListener(v -> showInfo(R.string.about_title, R.string.about_message));
        screen.findViewById(R.id.help_setting).setOnClickListener(v -> showInfo(R.string.help_title, R.string.help_message));
        screen.findViewById(R.id.privacy_setting).setOnClickListener(v -> showInfo(R.string.privacy_title, R.string.privacy_message));
        bindSettingRow(screen, R.id.about_setting, R.string.about_title, R.drawable.ic_info);
        bindSettingRow(screen, R.id.help_setting, R.string.help_title, R.drawable.ic_help);
        bindSettingRow(screen, R.id.privacy_setting, R.string.privacy_title, R.drawable.ic_lock);
        MaterialSwitch notificationSwitch = screen.findViewById(R.id.notification_switch);
        notificationSwitch.setChecked(notificationsEnabled);
        notificationSwitch.setOnCheckedChangeListener((button, checked) ->
        {
            notificationsEnabled = checked;
            Toast.makeText(this, checked ? R.string.notifications_on : R.string.notifications_off,
                    Toast.LENGTH_SHORT).show();
        });
        TextView appearanceValue = screen.findViewById(R.id.appearance_value);
        appearanceValue.setText(getResources().getStringArray(R.array.appearance_options)[appearanceMode]);
    }

    private void bindSettingRow(View screen, int rowId, int titleId, int iconId) {
        View row = screen.findViewById(rowId);
        ((TextView) row.findViewById(R.id.setting_label)).setText(titleId);
        ((android.widget.ImageView) row.findViewById(R.id.setting_icon)).setImageResource(iconId);
    }

    private void showProfileDialog() {
        View form = LayoutInflater.from(this).inflate(R.layout.dialog_profile, null);
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.edit_profile)
                .setView(form)
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.save, (dialog, which) ->
                        Toast.makeText(this, R.string.profile_saved_placeholder, Toast.LENGTH_SHORT).show())
                .show();
    }

    private void showLanguageDialog() {
        String[] languages = getResources().getStringArray(R.array.languages);
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.language)
                .setItems(languages, (dialog, which) ->
                        Toast.makeText(this, languages[which], Toast.LENGTH_SHORT).show())
                .show();
    }

    private void showAppearanceDialog() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.appearance)
                .setSingleChoiceItems(R.array.appearance_options, appearanceMode, (dialog, which) -> {
                    appearanceMode = which;
                    dialog.dismiss();
                    if (currentScreen == R.id.navigation_settings) {
                        showScreen(R.id.navigation_settings);
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void showInfo(int title, int message) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton(R.string.got_it, null)
                .show();
    }
}
