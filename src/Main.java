import java.util.Scanner;
import model.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            // Return to this role menu after the librarian logs out.
            System.out.println("1. Librarian\n2. Member\n3. Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                Librarian librarian = null;
                while (librarian == null) {
                    System.out.println("Enter your ID: ");
                    int id = sc.nextInt();
                    System.out.println("Enter your password: ");
                    String password = sc.next();

                    librarian = library.librarianLogIn(id, password);
                    if (librarian == null) {
                        // Keep asking until the credentials match.
                        System.out.println("Invalid ID/Password! Try again.");
                    }
                }

                // Show the menu only after a successful login.
                System.out.println("===Welcome " + librarian.getName() + "===");
                boolean sessionActive = true;
                while (sessionActive) {
                    librarian.displayMenu();
                    int menuChoice = sc.nextInt();

                    switch (menuChoice) {
                        case 1:
                            System.out.println("Enter book ID: ");
                            Book book = library.getBookByID(sc.nextInt());
                            if (book == null) {
                                System.out.println("Invalid book ID!");
                            } else {
                                librarian.Restock(book);
                            }
                            break;
                        case 2:
                            System.out.println("Enter member name: ");
                            String name = sc.next();
                            System.out.println("Enter password: ");
                            String memberPassword = sc.next();
                            Member member = library.addMember(name, memberPassword);
                            System.out.println("Member added: please remember your ID");
                            member.userInfo();
                            break;
                        case 3:
                            System.out.println("Enter member ID: ");
                            Member memberToRemove = library.getMemberByID(sc.nextInt());
                            if (memberToRemove == null) {
                                System.out.println("Invalid member ID!");
                            } else {
                                library.removeMember(memberToRemove);
                                System.out.println("Member removed.");
                            }
                            break;
                        case 4:
                            System.out.println("Enter author: ");
                            String author = sc.next();
                            System.out.println("Enter title: ");
                            String title = sc.next();
                            Book addedBook = library.addBook(title, author);
                            System.out.println("Book added successfully!");
                            addedBook.bookInfo();
                            break;
                        case 5:
                            System.out.println("Enter book ID: ");
                            Book bookToRemove = library.getBookByID(sc.nextInt());
                            if (bookToRemove == null) {
                                System.out.println("Invalid book ID!");
                            } else {
                                library.removeBook(bookToRemove);
                                System.out.println("Book removed.");
                            }
                            break;
                        case 6:
                            boolean wrongPass = true;
                            while(wrongPass){
                            System.out.println("Enter old password: ");
                            if (librarian.checkPassword(sc.next())) {
                                System.out.println("Enter new password: ");
                                librarian.setPassword(sc.next());
                                System.out.println("Password changed successfully.");
                            } else {
                                System.out.println("Wrong password!");
                            }
                        }
                            break;
                        case 7:
                            // End this session; the outer loop presents the role menu again.
                            sessionActive = false;
                            break;
                        default:
                            System.out.println("Invalid menu choice.");
                    }
                }
            } else if (choice == 2) {
                Member member = null;
                while(member == null){
                    int id = 0;
                    String password = "";
                    System.out.println("Enter ID:");
                    id = sc.nextInt();
                    System.out.println("Enter passsword: ");
                    password = sc.next();
                    member = library.memberLogIn(id,password);
                    if (member == null) {
                        // Keep asking until the credentials match.
                        System.out.println("Invalid ID/Password! Try again.");
                    }
                }
                System.out.println("===Welcome " + member.getName() + "===");
                boolean sessionActive = true;
                while(sessionActive){
                    System.out.println("Enter choice: ");
                    member.displayMenu();
                    switch(sc.nextInt()){
                        case 1:{
                            System.out.println("Enter book ID: ");
                            Book book = library.getBookByID(sc.nextInt());
                            if(book == null){
                                System.out.println("Book doesnt exist.");
                            }else{
                                member.borrowBook(book);
                            }
                            break;
                        }
                        case 2:{
                            System.out.println("Enter book ID: ");
                            Book book = library.getBookByID(sc.nextInt());
                            if(book == null){
                                System.out.println("This book does not exist!");
                            }
                            else{
                            member.returnBook(book);
                            }
                            break;
                        }
                        case 3:{
                            member.myBooks();
                            break;
                        }
                        case 4:{
                            boolean wrongPass = true;
                            while(wrongPass){
                            System.out.println("Enter previous password: ");
                            if(member.checkPassword(sc.next())){
                                System.out.println("Enter new password: ");
                                member.setPassword(sc.next());
                                System.out.println("Password changed succesfully!");
                                wrongPass = false;
                            }else{
                                System.out.println("Wrong previous password. Try again.");
                            }
                        }
                        break;
                        }
                        case 5:{
                            sessionActive = false;
                            break;
                        }
                        default:
                            System.out.println("Enter a valid choice");
                    }  
              }
            } else if (choice == 3) {
                System.out.println("Thanks for visiting. Bye!");
                return;
            } else {
                System.out.println("Invalid choice. Select 1, 2, or 3.");
            }
        }
    }
}
