package com.cfs.Book_Api.entity;

//this is a model class , ye book ka data represent krta h, service & controller me use hoga
public class Book {
    private Long id;
    private String title;
    private String author;
    private Double price;

    public Book () {    //no argument / default constructor h - spring ko object banane k liye chahiye
    }

    public Book(Long id, String title, String author, Double price) {       // all- args constructor (manual object creation k liye) - jab object bnate waqt sari values sari values ek sath deni ho
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}



