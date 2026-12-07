package model;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private Librarian librarian;

    public Library() {
        loadSampleData();
    }

    private void loadSampleData() {
        // Single predefined librarian
        this.librarian = new Librarian("Jensen","crazy");

        // Predefined books
        books.add(new Book("Alchemist","Arthur Scophenhauer"));
        books.add(new Book("Crime And Punishment","Fyodor Dostoyevsky"));
        // Predefined members
        members.add(new Member("Ahad","1234"));
        members.add(new Member("Akil","1235"));
    }

    public Member addMember(String name, String password){
        members.add(new Member(name,password));
        return members.get(members.size()-1);
    }

    public void removeMember(Member member){
            members.remove(member);
        }
    

    public Book addBook(String title, String author){
        books.add(new Book(title,author));
        return books.get(books.size()-1);
    }

    public void removeBook(Book book){
        books.remove(book);
    }
    public Librarian librarianLogIn(int ID, String password){
        if(librarian.getID() == ID && librarian.checkPassword(password)){
            return librarian;
        }
        return null;
    }

    public Member memberLogIn(int id, String password){
        for(Member member: members){
            if(member.getID() == id){
                if(member.checkPassword(password)){
                    return member;
                }
            }
        }
        return null;
    }

    public Member getMemberByID(int id){
        for(Member member: members){
            if(member.getID()==id){
                return member;
            }
        }
        return null;
    }

    public Book getBookByID(int id){
        for(Book book : books){
            if(book.getBookID() ==id){
                return book;
            }
        }
        return null;
    }
    public Librarian getLibrarian() {
        return librarian;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }
}