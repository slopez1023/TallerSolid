package org.example.domain.model;

public class Book {
    private final String id;
    private final String title;
    private final String author;
    private final String isbn;
    private int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, String isbn, int copies) {
        this.id = id; this.title = title; this.author = author; this.isbn = isbn;
        this.totalCopies = copies; this.availableCopies = copies;
    }

    public String getId(){ return id; }
    public String getTitle(){ return title; }
    public int getAvailableCopies(){ return availableCopies; }

    public void borrowOne(){
        if(availableCopies <= 0) throw new IllegalStateException("No copies available");
        availableCopies--;
    }
    public void returnOne(){
        if(availableCopies < totalCopies) availableCopies++;
    }
}
