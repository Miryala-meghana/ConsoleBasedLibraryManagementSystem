package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LibraryOperations {
    private final List<BooksData> books = new ArrayList<>();
    private final Path dataFile;
    private final char delimiter = ',';
    public LibraryOperations(Path dataFile) {

        this.dataFile = dataFile;
    }
     public void load()throws IOException{
        if(!Files.exists(dataFile))
        {
            Files.createDirectories(dataFile.getParent());
            Files.createFile(dataFile);
            return;
        }
        try(BufferedReader br=Files.newBufferedReader(dataFile)){
            String line;
            while ((line=br.readLine()) != null){
                line=line.trim();
                if(line.isEmpty()) continue;
                books.add(BooksData.fromCsv(line,delimiter));
            }

        }
     }
    public void save() throws IOException {
        if (!Files.exists(dataFile.getParent())) {
            Files.createDirectories(dataFile.getParent());
        }
        try (BufferedWriter bw = Files.newBufferedWriter(dataFile)) {
            for (BooksData b : books) {
                bw.write(b.toCsv(delimiter));
                bw.newLine();
            }
        }
    }
    public List<BooksData> listAll() {
        return books.stream().sorted(Comparator.comparingInt(BooksData::getId)).collect(Collectors.toList());
    }
    public List<BooksData> listAvailable() {

        return books.stream().filter(b -> !b.isIssued()).collect(Collectors.toList());
    }
    public BooksData addBook(String title, String author) {
        int nextId = books.stream().mapToInt(BooksData::getId).max().orElse(0) + 1;
        BooksData b = new BooksData(nextId, title, author, false);
        books.add(b);
        return b;
    }
    public Optional<BooksData> findById(int id) {

        return books.stream().filter(b -> b.getId() == id).findFirst();
    }

    public List<BooksData> search(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(q) || b.getAuthor().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }
    public boolean issueBook(int id) {
        Optional<BooksData> opt = findById(id);
        if (opt.isPresent() && !opt.get().isIssued()) {
            opt.get().setIssued(true);
            return true;
        }
        return false;
    }
    public boolean returnBook(int id) {
        Optional<BooksData> opt = findById(id);
        if (opt.isPresent() && opt.get().isIssued()) {
            opt.get().setIssued(false);
            return true;
        }
        return false;
    }
    public boolean removeBook(int id) {

        return books.removeIf(b -> b.getId() == id);
    }



}
