package FinalProject;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Book> listBooks = new ArrayList<Book>();
        ArrayList<Author> listAuthors = new ArrayList<Author>();
        ArrayList<Customer> listCustomers = new ArrayList<Customer>();

        // Tạo 4 tác giả
        Author tg1 = new Author("TG1", "Nguyen Nhat Anh", 68, "Quang Nam", "Anh");
        Author tg2 = new Author("TG2", "J.K. Rowling", 59, "Anh", "Rowling");
        Author tg3 = new Author("TG3", "Dan Brown", 60, "America", "Brown");
        Author tg4 = new Author("TG4", "Haruki Murakami", 72, "Japan", "Murakami");

        // Thêm các tác giả vừa tạo vào danh sách tác giả
        listAuthors.add(tg1);
        listAuthors.add(tg2);
        listAuthors.add(tg3);
        listAuthors.add(tg4);
        
        // Tạo 10 cuốn sách đầu tiên
        Book book1 = new Book(1, "Mat biec", tg1, 50000, 5, true);
        Book book2 = new Book(2, "Cho toi xin mot ve di tuoi tho", tg1, 45000, 3, true);
        Book book3 = new Book(3, "Harry Potter", tg2, 99000, 7, true);
        Book book4 = new Book(4, "Fantastic Beasts", tg2, 89000, 4, true);
        Book book5 = new Book(5, "The Da Vinci Code", tg3, 120000, 6, true);
        Book book6 = new Book(6, "Inferno", tg3, 115000, 5, true);
        Book book7 = new Book(7, "1Q84", tg4, 88000, 3, true);
        Book book8 = new Book(8, "Norwegian Wood", tg4, 78000, 4, true);
        Book book9 = new Book(9, "Kafka on the Shore", tg4, 83000, 2, true);
        Book book10 = new Book(10, "Toi thay hoa vang tren co xanh", tg1, 47000, 6, true);
        
        // Thêm sách vào danh sách sách
        listBooks.add(book1);
        listBooks.add(book2);
        listBooks.add(book3);
        listBooks.add(book4);
        listBooks.add(book5);
        listBooks.add(book6);
        listBooks.add(book7);
        listBooks.add(book8);
        listBooks.add(book9);
        listBooks.add(book10);

        // Thêm sách vào danh sách sách của từng tác giả
        tg1.addBook(book1);
        tg1.addBook(book2);
        tg1.addBook(book10);
        tg2.addBook(book3);
        tg2.addBook(book4);
        tg3.addBook(book5);
        tg3.addBook(book6);
        tg4.addBook(book7);
        tg4.addBook(book8);
        tg4.addBook(book9);

        int choose = 0;
        System.out.println("\n*** QUAN LY CUA HANG SACH ONLINE ***");
        while (choose != 6) {
            System.out.println("\n======== MENU ========");
            System.out.println("1. Xem danh sach sach");
            System.out.println("2. Tim sach theo ten tac gia");
            System.out.println("3. Them sach moi");
            System.out.println("4. Mua sach");
            System.out.println("5. Xem so lan mua hang cua khach hang");
            System.out.println("6. Thoat chuong trinh");
            
            System.out.print("\nMoi ban chon chuc nang: ");
            choose = input.nextInt();
            input.nextLine();

            switch (choose) {
                case 1: // Hiển thị danh sách sách có trong cửa hàng
                    System.out.println("\n--- DANH SACH SACH ---");
                    for (int i = 0; i < listBooks.size(); i++) {
                        System.out.println(listBooks.get(i).display());
                    }
                    break;

                case 2: // Tìm sách theo ID tác giả
                    System.out.print("Nhap ID tac gia: ");
                    String nhapid = input.nextLine();
                    boolean tim = false;
                    for (int i=0;i<listAuthors.size();i++){
                        if (listAuthors.get(i).getId().equals(nhapid)){
                            listAuthors.get(i).displayBooks();
                            tim = true;
                            break;
                        }
                    }
                    if (!tim){
                        System.out.println("Khong tim thay sach nao cua tac gia nay");
                    }
                    break;

                case 3: // Thêm sách mới
                    int idSach = listBooks.size()+1;
                    System.out.print("Nhap ten sach: ");
                    String tenSach = input.nextLine();
                    String idTG = "TG" + (listAuthors.size()+1);
                    System.out.print("Nhap ten tac gia: ");
                    String tenTG = input.nextLine();
                    System.out.print("Nhap tuoi tac gia: ");
                    int tuoi = input.nextInt();
                    input.nextLine();
                    System.out.print("Nhap que quan: ");
                    String que = input.nextLine();
                    System.out.print("Nhap but danh: ");
                    String butDanh = input.nextLine();
                    System.out.print("Nhap gia sach: ");                        
                    double gia = input.nextDouble();
                    input.nextLine();
                    System.out.print("Nhap so luong: ");
                    int sl = input.nextInt();
                    input.nextLine();

                    Author tacGiaMoi = new Author(idTG, tenTG, tuoi, que, butDanh);
                    Book sachMoi = new Book(idSach, tenSach, tacGiaMoi, gia, sl,true);
        
                    listAuthors.add(tacGiaMoi);
                    listBooks.add(sachMoi);                        
                    tacGiaMoi.addBook(sachMoi);
                    System.out.println("Da them sach thanh cong!");
                    break;

                case 4: // Mua sách
                    System.out.print("Nhap ID khach hang: ");
                    String idKH = input.nextLine();
                    Customer khach = null;
                    for (int i =0;i<listCustomers.size();i++){
                        if (listCustomers.get(i).getId().equals(idKH)){
                            khach = listCustomers.get(i);
                            break;
                        }
                    }
                    if (khach == null){
                        System.out.println("Nhap thong tin cho khach hang moi:");
                        System.out.print("Nhap ten: ");
                        String tenKH = input.nextLine();
                        System.out.print("Nhap tuoi: ");
                        int tuoiKH = input.nextInt();
                        System.out.print("Nhap SDT: ");
                        int sdt = input.nextInt();
                        input.nextLine();
                        System.out.print("Nhap dia chi: ");
                        String diaChi = input.nextLine();
                        khach = new Customer(idKH, tenKH, tuoiKH, sdt, diaChi);
                        listCustomers.add(khach);
                    }
                    System.out.print("Nhap ID sach muon mua: ");
                    int idBook = input.nextInt();
                    input.nextLine();
                    boolean daMua = false;
                    for (int i = 0; i < listBooks.size(); i++) {
                        if (listBooks.get(i).getBookID() == (idBook)) {
                            System.out.println(listBooks.get(i).sellBook());
                            khach.tangSoLanMua();
                            daMua = true;
                            break;
                        }
                    }
                    if (!daMua) {
                        System.out.println("Khong tim thay sach co ID nay");
                    }
                    break;

                case 5: // Xem số lần mua hàng của từng khách hàng
                    System.out.print("Nhap ID khach hang de xem so lan mua hang: ");
                    String idXem = input.nextLine();
                    boolean timKH = false;
                    for (int i = 0;i<listCustomers.size();i++){
                        if (listCustomers.get(i).getId().equals(idXem)){
                            System.out.println(listCustomers.get(i).displayInfo());
                            System.out.println("So lan mua: " + listCustomers.get(i).getSoLanMua());
                            timKH = true;
                            break;
                        }
                    }
                    if (!timKH){
                        System.out.println("Khong tim thay khach hang nay!");
                    }
                    break;

                case 6: // Thoát chương trình
                    System.out.println("Ban da thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}