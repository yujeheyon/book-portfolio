package test;

import java.util.List;

import model.Book;
import model.BookRepository;

public class BookTest 
{
    public static void main(String[] args) 
    {
        List<Book> books = BookRepository.findAll();
        System.out.println("도서 개수: " + books.size());
    }

}
