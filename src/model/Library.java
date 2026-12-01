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

    public int addMember(String name, String password){
        members.add(new Member(name,password));
        return members.get(members.size()-1).getID();
    }

    public void removeMember(Member member){
        if(!members.contains(member)){
            System.out.println("Member doesn't exist");
            return;
        }
        members.remove(member);
    }

    public int addBook(String title, String author){
        books.add(new Book(title,author));
        return books.get(books.size()-1).getBookID();
    }

    public void removeBook(Book book){
        if(!books.contains(book)){
            System.out.println("Book doesn't exist");
            return;
        }
        books.remove(book);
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