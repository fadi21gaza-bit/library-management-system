package library.management.system;

import java.util.Scanner;

public class MainApp {

    private static final Library library = new Library();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose: ");
            String choice = in.nextLine();
            try {
                switch (choice) {
                    case "1":
                        addBook(in);
                        break;
                    case "2":
                        registerMember(in);
                        break;
                    case "3":
                        borrow(in);
                        break;
                    case "4":
                        returnBook(in);
                        break;
                    case "5":
                        listBooks();
                        break;
                    case "6":
                        listMembers();
                        break;
                    case "7":
                        listTransactions();
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("خيار غير صحيح.");
                }
            } catch (Exception e) {
                System.out.println("خطأ: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- قائمة النظام ---");
        System.out.println("1) إضافة كتاب");
        System.out.println("2) تسجيل عضو");
        System.out.println("3) استعارة كتاب");
        System.out.println("4) إرجاع كتاب");
        System.out.println("5) عرض الكتب");
        System.out.println("6) عرض الأعضاء");
        System.out.println("7) عرض المعاملات");
        System.out.println("0) خروج");
    }

    private static void addBook(Scanner in) {
        System.out.println("عنوان الكتاب: ");
        String title = in.nextLine();
        System.out.println("اسم المؤلف: ");
        String author = in.nextLine();
        System.out.println("ISBN: ");
        String isbn = in.nextLine();
        library.addBook(new Book(title, author, isbn));
        System.out.println("✅ تم إضافة الكتاب");
    }

    private static void registerMember(Scanner in) {
        System.out.println("رقم العضو: ");
        String id = in.nextLine();
        System.out.println("اسم العضو: ");
        String name = in.nextLine();
        library.registerMember(new Member(id, name));
        System.out.println("✅ تم تسجيل العضو");
    }

    private static void borrow(Scanner in) {
        System.out.println("رقم العضو: ");
        String id = in.nextLine();
        System.out.println("ISBN: ");
        String isbn = in.nextLine();
        System.out.println(library.borrowBook(id, isbn));
    }

    private static void returnBook(Scanner in) {
        System.out.println("رقم العضو: ");
        String id = in.nextLine();
        System.out.println("ISBN: ");
        String isbn = in.nextLine();
        System.out.println(library.returnBook(id, isbn));
    }

    private static void listBooks() {
        library.getAllBooks().forEach(System.out::println);
    }

    private static void listMembers() {
        library.getAllMembers().forEach(System.out::println);
    }

    private static void listTransactions() {
        library.getAllTransactions().forEach(System.out::println);
    }
}
