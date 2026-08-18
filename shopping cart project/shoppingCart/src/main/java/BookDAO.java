/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ivan
 */
package com.mycompany.shoppingcart;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        books.add(new Book(1, "Java Programming", "James mwangi", 1500.00));
        books.add(new Book(2, "Web Development", "peter Ndegwa", 1200.00));
        books.add(new Book(3, "Database Systems", "gideon muriuki", 1800.00));

        return books;
    }
}