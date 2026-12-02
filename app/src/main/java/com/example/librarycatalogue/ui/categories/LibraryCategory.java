package com.example.librarycatalogue.ui.categories;

public class LibraryCategory {
    private String name;
    private int color;
    private int illustration;
    private final int bookCount;

    public LibraryCategory(String name, int color, int illustration, int bookCount) {
        this.name = name;
        this.color = color;
        this.illustration = illustration;
        this.bookCount = bookCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public int getIllustration() {
        return illustration;
    }

    public void setIllustration(int illustration) {
        this.illustration = illustration;
    }

    public int getBookCount() {
        return bookCount;
    }
}
