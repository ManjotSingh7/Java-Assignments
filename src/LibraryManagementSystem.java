import java.util.Scanner;

class Book {

    int bookId;
    String title;
    String author;
    double price;
    int quantity;

    static String libraryName = "Chitkara Central Library";
    static int totalBooksCreated = 0;

    // PARAMETERIZED CONSTRUCTOR
    Book(int bookId, String title, String author,
         double price, int quantity) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.quantity = quantity;

        totalBooksCreated++;
    }

    // DISPLAY DETAILS METHOD
    void displayDetails() {

        System.out.println("Book ID : " + bookId);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
        System.out.println("Quantity : " + quantity);
    }

    // PRICE UPDATE
    void updatePrice(double price) {

        this.price = price;
    }

    // PRICE UPDATE BUT WITH OVERRIDING
    void updatePrice(double price, double discountPercentage) {

        this.price = price - (price * discountPercentage / 100);

    }

    // PURCHASE BOOK
    void purchaseBook(int qty) {

        if(qty <= quantity){

            quantity -= qty;

            System.out.println("Purchase Successful.");
        }
        else{

            System.out.println("Not enough stock.");
        }

    }

    // PURCHASE BOOK BUT WITH METHOD OVERRIDING
    void purchaseBook(int quantity, boolean applyDiscount) {

        if (quantity <= this.quantity) {

            this.quantity -= quantity;

            if (applyDiscount) {
                System.out.println("Discount Applied.");
            }

            System.out.println("Purchase Successful.");

        } else {

            System.out.println("Not enough stock.");
        }

    }

    // RESTOCK
    void restockBook(int qty){

        quantity += qty;

        System.out.println("Stock Updated.");
    }

    // DISPLAY LIBRARY INFO
    static void displayLibraryInfo(){

        System.out.println("Library Name : " + libraryName);
    }

    // TOTAL BOOKS
    static void displayTotalBooks(){

        System.out.println("Total Books Created : "
                + totalBooksCreated);
    }
}

// FIRST CHILD CLASS
class PrintedBook extends Book {

    int numberOfPages;
    String publisher;

    // Since Book already has a parameterized constructor, we'll call it using super().
    PrintedBook(int bookId, String title, String author, double price, int quantity, int numberOfPages, String publisher) {
        super(bookId, title, author, price, quantity);

        this.numberOfPages = numberOfPages;
        this.publisher = publisher;
    }

    // PARENT CLASS ALREADY HAS THIS METHOD SO WE'LL OVERRIDE IT
    @Override
    void displayDetails() {

        super.displayDetails();

        System.out.println("Pages : " + numberOfPages);
        System.out.println("Publisher : " + publisher);
    }
}

//
class EBook extends Book {

    double fileSize;
    String fileFormat;


    EBook(int bookId, String title, String author, double price, int quantity, double fileSize, String fileFormat ) {
        super(bookId, title, author, price, quantity);

        this.fileSize = fileSize;
        this.fileFormat = fileFormat;
    }

    @Override
    void displayDetails() {

        super.displayDetails();

        System.out.println("File Size : " + fileSize + " MB");
        System.out.println("File Format : " + fileFormat);

    }
}


public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book[] books = new Book[100];
        int count = 0;

        int choice;

        do {

            System.out.println("\nLIBRARY MANAGEMENT SYSTEM");
            System.out.println("1. Add Printed Book");
            System.out.println("2. Add EBook");
            System.out.println("3. Display All Books");
            System.out.println("4. Search Book by ID");
            System.out.println("5. Purchase Book");
            System.out.println("6. Restock Book");
            System.out.println("7. Update Price");
            System.out.println("8. Display Total Books Created");
            System.out.println("9. Display Library Information");
            System.out.println("10. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice){

                case 1:

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Number of Pages: ");
                    int pages = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Publisher: ");
                    String publisher = sc.nextLine();

                    books[count] = new PrintedBook(id, title, author,
                            price, quantity, pages, publisher);

                    count++;

                    System.out.println("Printed Book Added Successfully.");

                    break;

                case 2:

                    System.out.print("Book ID: ");
                    id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Title: ");
                    title = sc.nextLine();

                    System.out.print("Author: ");
                    author = sc.nextLine();

                    System.out.print("Price: ");
                    price = sc.nextDouble();

                    System.out.print("Quantity: ");
                    quantity = sc.nextInt();

                    System.out.print("File Size (MB): ");
                    double size = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("File Format: ");
                    String format = sc.nextLine();

                    books[count] = new EBook(id, title, author,
                            price, quantity, size, format);

                    count++;

                    System.out.println("EBook Added Successfully.");

                    break;

                case 3:

                    if(count==0){

                        System.out.println("No Books Available.");
                    }

                    else{

                        for(int i=0;i<count;i++){

                            books[i].displayDetails();
                            System.out.println("------------------------");
                        }
                    }

                    break;

                case 4:

                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for(int i=0;i<count;i++){

                        if(books[i].bookId==searchId){

                            books[i].displayDetails();
                            found = true;
                            break;
                        }

                    }

                    if(!found){

                        System.out.println("Book Not Found.");
                    }

                    break;

                case 5:

                    System.out.print("Enter Book ID: ");
                    searchId = sc.nextInt();

                    for(int i=0;i<count;i++){

                        if(books[i].bookId==searchId){

                            System.out.print("Quantity to Purchase: ");
                            int qty = sc.nextInt();

                            books[i].purchaseBook(qty);

                            break;
                        }

                    }

                    break;

                case 6:

                    System.out.print("Enter Book ID: ");
                    searchId = sc.nextInt();

                    for(int i=0;i<count;i++){

                        if(books[i].bookId==searchId){

                            System.out.print("Quantity to Restock: ");
                            int qty = sc.nextInt();

                            books[i].restockBook(qty);

                            break;
                        }

                    }

                    break;

                case 7:

                    System.out.print("Enter Book ID: ");
                    searchId = sc.nextInt();

                    for(int i=0;i<count;i++){

                        if(books[i].bookId==searchId){

                            System.out.println("1. Normal Update");
                            System.out.println("2. Discount Update");

                            int ch = sc.nextInt();

                            if(ch==1){

                                System.out.print("New Price: ");
                                double newPrice = sc.nextDouble();

                                books[i].updatePrice(newPrice);

                            }

                            else{

                                System.out.print("Price: ");
                                double newPrice = sc.nextDouble();

                                System.out.print("Discount(%): ");
                                double discount = sc.nextDouble();

                                books[i].updatePrice(newPrice,discount);

                            }

                            System.out.println("Price Updated.");

                            break;
                        }

                    }

                    break;

                case 8:

                    Book.displayTotalBooks();

                    break;

                case 9:

                    Book.displayLibraryInfo();

                    break;

                case 10:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while(choice!=10);

        sc.close();

    }

}



