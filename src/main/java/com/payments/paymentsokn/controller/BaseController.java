package com.payments.paymentsokn.controller;

import com.payments.paymentsokn.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BaseController {
    List<Book> bookList=new ArrayList<>();
@GetMapping("/about")
    public List<String> index()
    {
        List<String> returnList=new ArrayList<>();
        returnList.add("Tom");
        returnList.add("Jon");
        returnList.add("Joseph");
        return  returnList;
    }

    @GetMapping("/books")
    public List<Book> getBooks()
    {

        return  bookList;
    }
    @PostMapping("/book/add")
    public String addBooks(@RequestBody Book book )
    {

       bookList.add(book);
        return  " Book "+book.getTitle()+" created";
    }

}
