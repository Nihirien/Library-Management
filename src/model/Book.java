package model;


public class Book{
    static int nextID = 100;
    private int bookID;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String title, String author){
        this.bookID = nextID++;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public Book(String title){
        this(title, "Unknown");
    }

    public boolean isAvailable(){
        if(this.isAvailable){
            System.out.println("Book is available to be borrowed.");
            return true;
        }
        else{
            System.out.println("The book isn't currently available");
            return false;
    }
}


    public void bookInfo(){
        System.out.println("Book ID: " + this.bookID + "\nTitle: " + this.title + "\nAuthor: " + this.author + "\nAvailability: " + this.isAvailable() );
    }

   public int getBookID(){
        return this.bookID;
   }

   public void setisAvailable(){
        if(this.isAvailable)
            this.isAvailable = false;
        else
            this.isAvailable = true;
   }
}
