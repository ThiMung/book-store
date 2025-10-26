package FinalProject;

import java.util.ArrayList;

public class Author extends Person {
    private String hometown;
    private String penName;
    protected static int countAuthor;
    private ArrayList<Book> books = new ArrayList<Book>();
    public Author(String id, String name, int age, String hometown, String penName) {
        super(id, name, age);
        this.hometown = hometown;
        this.penName = penName;
        countAuthor++;
    }
    public void addBook(Book book){
        books.add(book);
    }
    public void displayBooks(){
        System.out.println("Danh sach sach cua tac gia " + getName() + " la:");
        if (books.size()==0){
            System.out.println("Chua co sach nao");
        } else {
            for (int i=0;i<books.size();i++){
                System.out.println((i+1) + ". " + books.get(i).getTitle());
            }
        }
    }
    public void setHometown(String hometown) {
        this.hometown = hometown;
    }
    public String getHometown() {
        return this.hometown;
    }
    public void setPenName(String penName) {
        this.penName = penName;
    }
    public String getPenName() {
        return this.penName;
    }
    @Override
    public String displayInfo() {
        return "- Tac gia(" + getId() + "): " + getName() + 
                "\n          - But danh: " + penName + 
                "\n          - Que quan: " + hometown;
    }
}