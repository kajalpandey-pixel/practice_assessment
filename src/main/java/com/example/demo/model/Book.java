package com.example.demo.model;

import java.util.UUID;

public class Book {
    private String id  ;
    private String title ; 
    private BookStatus status   ;  
     

    public Book() {

    }

    public Book(String title, BookStatus status){
        this.id = UUID.randomUUID().toString() ;
        this.title = title ;
        this.status = status ;
    }   

    public String getId()  {return id ;} 
    public void setId(String id)  {
        this.id = id ;
    }  
    public String getTitle()  {return title ;}
    public void setTitle(String title)  {
        this.title = title ;
    }
    public BookStatus getStatus()  {return status ;}
    public void setStatus (BookStatus status)  {
        this.status = status ;
    }



}
