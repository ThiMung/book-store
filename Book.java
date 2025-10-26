package FinalProject;

public class Book {
    // Các thuộc tính
    private int bookID;
    private String title;
    private Author author;
    private double price;
    private int quantity;
    private boolean available=true;
    protected static int countBook;

    // Constructor
    public Book(int bookID, String title, Author author, double price, int quantity, boolean available){
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.price = price;
        this.quantity = quantity;
        this.available = available;
        countBook++; // tự động tăng sl sách khi tạo mới
    }

    // Các phương thức
    public void setBookID(int bookID) {
        this.bookID = bookID;
    }
    public int getBookID() {
        return this.bookID;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return this.title;
    }
    public void setAuthor(Author author) {
        this.author = author;
    }
    public Author getAuthor() {
        return this.author;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return this.price;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public int getQuantity() {
        return this.quantity;
    }
    public boolean isAvailable(){
        return this.available;
    }
    public void updateAvailable(){
        this.available = this.quantity>0;
    }
    public String sellBook(){
        if (available==true){
            quantity--;
            updateAvailable();
            return "Ban da mua sach "+this.title;
        }
        else
            return "Sach "+this.title+" da het, khong co san de mua";
    }

    public String display() {
        return "\n- BookID: " + bookID + 
                "\n- Title: " + title + 
                "\n- Author: " + author.displayInfo() + 
                "\n- Price: " + price + 
                "\n- Quantity: " + quantity + 
                "\n- Available: " + available;
    }
}