package org.example;

import java.util.Objects;

public class BooksData {

    private final int id;
    private String title;
    private String author;
    private boolean issued;


    public BooksData(int id, String title, String author, boolean issued) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = issued;
    }

    public int getId() {return id;}

    public String getTitle() {return title;}

    public String getAuthor() {return author;}

    public void setTitle(String title) {this.title = title;}

    public void setAuthor(String author) {this.author = author;}

    public void setIssued(boolean issued) {this.issued = issued;}

    public boolean isIssued(){return issued;}

    @Override
    public String toString() {
        return "BooksData{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", issued=" + issued +
                '}';
    }
    public String toCsv(char delimiter){
      return id+delimiter+title+delimiter+author+delimiter+issued;
    }

    public static BooksData fromCsv(String line,char delimiter){
//        String[] parts = line.split("\n" + delimiter, -1);
        String[] parts = line.split(String.valueOf(delimiter), -1);
        if (parts.length < 4) throw new IllegalArgumentException("Invalid CSV line: " + line);
        int id = Integer.parseInt(parts[0]);
        String title = parts[1];
        String author = parts[2];
        boolean issued = Boolean.parseBoolean(parts[3]);
        return new BooksData(id, title, author, issued);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BooksData book = (BooksData) o;
        return id == book.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
