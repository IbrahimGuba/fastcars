package com.fastcars.model;

// A customer review shown on the website
public class Testimonial {

    private String author;
    private String city;
    private int rating;   // 1 to 5 stars
    private String text;

    public Testimonial(String author, String city, int rating, String text) {
        this.author = author;
        this.city = city;
        this.rating = rating;
        this.text = text;
    }

    public String getAuthor() { return author; }
    public String getCity() { return city; }
    public int getRating() { return rating; }
    public String getText() { return text; }
}