package model;

import java.util.ArrayList;

public class Member extends User{
    ArrayList<Book> borrowedBooks = new ArrayList<>();

    

    public Member(String name, String password){
        super(name, password);
    }
      
    public void displayMenu(){
        System.out.println("===Member Menu===");
        System.out.println("1.Borrow Book.\n2.Return Book.\n3.my Books.\n4.Change password.\n5.Log out.");
    }

    public void borrowBook(Book book){
        if(book.isAvailable()){
            borrowedBooks.add(book);
            book.setisAvailable();
        }
    }

    public void returnBook(Book book){
        for(Book bk: borrowedBooks){
            if(bk == book){
             book.setisAvailable();
             borrowedBooks.remove(book);
             return;
            }
        }
        System.out.println("You have not borrowed this Book.");
        return;
    }
    
    public void myBooks(){
        for(Book book : borrowedBooks){
            book.bookInfo();
        }
    }
    
}