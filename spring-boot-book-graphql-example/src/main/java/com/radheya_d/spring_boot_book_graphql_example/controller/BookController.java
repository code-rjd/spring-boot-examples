package com.radheya_d.spring_boot_book_graphql_example.controller;

import com.radheya_d.spring_boot_book_graphql_example.model.Author;
import com.radheya_d.spring_boot_book_graphql_example.model.Book;
import com.radheya_d.spring_boot_book_graphql_example.serivce.AuthorService;
import com.radheya_d.spring_boot_book_graphql_example.serivce.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorService authorService;

    @SchemaMapping
    public Author author(Book book){
        return authorService.getbyId(book.authorId());
    }

    @QueryMapping
    public Book bookById(@Argument int id) {
        Book book = bookService.getById(id);
        System.out.println("Book = " + book);
        return book;
    }

    @MutationMapping
    public Book addBook(@Argument Book book) {
        return bookService.addBook(book);
    }
}
