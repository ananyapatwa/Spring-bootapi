package com.ananya.restapi;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class Service {
    private static List<Book> list=new ArrayList<>();
    static {
        list.add(new Book(121,"Mystery Omnibus","Ruskin Bond"));
        list.add(new Book(131,"The Boy Who Loved","Durjoy Datta"));
        list.add(new Book(141,"Alchemist","Paulo Cohleo"));
    }
    public List<Book> getAllBooks(){
        return list;
    }
    // get book by id
    public Book getbookbyid(int id){
        Book book=null;
        book=list.stream().filter(e->e.getBookid()==id).findFirst().get();
        return book;
    }
    public Book addBook(Book b){
        list.add(b);
        return b;
    }
    public void deleteBook(int bid){
      list=  list.stream().filter(e->e.getBookid()!=bid).collect(Collectors.toList());
    }
    public void updatebook(Book book, int bookId){
        list.stream().map(b->{
            if(b.getBookid()==bookId){
                b.setTitle(book.getTitle());
                b.setAuthor(book.getAuthor());
            }
            return b;
        }).collect(Collectors.toList());
    }
}
