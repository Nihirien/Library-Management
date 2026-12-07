package model;


public class Librarian extends User{
    public Librarian(String name, String password){
        super(name, password);
    }

    public void displayMenu(){
        System.out.println("1.Restock.\n2.Add member.\n3.Remove member.\n4.Add book.\n5.Remove book.\n6.Change password.\n7.Log out.");
    }
    
    public void Restock(Book book){
        if(book.isAvailable())
            return;
        book.setisAvailable();
    }

    public Member addMember(String name, String password, Library library){
        return library.addMember(name, password);
    }

    public void removeMember(Library library, Member member){
        library.removeMember(member);
    }

    public Book addBook(Library library, String title, String author){
        return library.addBook(title, author);
    }

}