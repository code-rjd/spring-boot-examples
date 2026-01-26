package com.radheya_d.spring_boot_book_graphql_example.serivce;

import com.radheya_d.spring_boot_book_graphql_example.model.Author;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {
    private List<Author> authors = new ArrayList<>();
    public AuthorService() {
        authors.add(new Author(1, "Vijay", "Khandekar"));
        authors.add(new Author(2, "Julia", "tendulkar"));
        authors.add(new Author(3, "Julia", "test"));
    }
public Author getbyId(int id){
        return authors.stream()
                .filter(author -> author.id() == id)
                .findFirst()
                .orElse(null);
    }
}
