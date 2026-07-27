package com.zipcodewilmington.centrallibrary;

public class Book extends LibraryItem {

    private String author;
    private String isbn;
    private int pages;
    private String genre;

    public Book(
            String id,
            String title,
            String location,
            String author,
            String isbn,
            int pages,
            String genre) {

        super(id, title, location);

        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPages() {
        return pages;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 0.50;
    }

    @Override
    public int getMaxBorrowDays() {
        return 14;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public java.util.List<String> getSearchableFields() {
        return java.util.List.of(getTitle(), author, isbn, genre);
    }
}