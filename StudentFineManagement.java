import java.util.*;

public class StudentFineManagement {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<User> users = new ArrayList<User>();
    static ArrayList<Payment> payments = new ArrayList<Payment>();

    static int fineIdCounter = 1;

    public static void main(String args[]) {

        while (true) {

            System.out.println("\n------ STUDENT FINE MANAGEMENT ------");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1)
                register();

            else if (ch == 2)
                login();

            else if (ch == 3) {
                System.out.println("Program Closed");
                break;
            }

            else
                System.out.println("Invalid choice");
        }
    }

    // register
    static void register() {

        System.out.print("Enter username: ");
        String u = sc.nextLine();

        System.out.print("Enter password: ");
        String p = sc.nextLine();

        System.out.print("Enter role (Admin/Cashier/Student): ");
        String r = sc.nextLine();

        users.add(new User(u, p, r));

        System.out.println("Registration Successful");
    }

    // login
    static void login() {

        System.out.print("Enter username: ");
        String u = sc.nextLine();

        System.out.print("Enter password: ");
        String p = sc.nextLine();

        for (User user : users) {

            if (user.username.equals(u) && user.password.equals(p)) {

                System.out.println("Login Successful");

                if (user.role.equalsIgnoreCase("Admin"))
                    adminMenu();

                else if (user.role.equalsIgnoreCase("Cashier"))
                    cashierMenu();

                else
                    studentMenu(user);

                return;
            }
        }

        System.out.println("Invalid login");
    }

    // ADMIN MENU
    static void adminMenu() {

        while (true) {

            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Fine");
            System.out.println("2. View All Fines");
            System.out.println("3. Delete Fine");
            System.out.println("4. Search Fine");
            System.out.println("5. Update Fine");
            System.out.println("6. Total Collection");
            System.out.println("7. Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1)
                addFine();

            else if (ch == 2)
                viewFine();

            else if (ch == 3)
                deleteFine();

            else if (ch == 4)
                searchFine();

            else if (ch == 5)
                updateFine();

            else if (ch == 6)
                totalCollection();

            else if (ch == 7)
                break;
        }
    }

    // CASHIER MENU
    static void cashierMenu() {

        while (true) {

            System.out.println("\n--- CASHIER MENU ---");
            System.out.println("1. Add Fine");
            System.out.println("2. View All Fines");
            System.out.println("3. Search Fine");
            System.out.println("4. Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1)
                addFine();

            else if (ch == 2)
                viewFine();

            else if (ch == 3)
                searchFine();

            else if (ch == 4)
                break;
        }
    }

    // STUDENT MENU
    static void studentMenu(User s) {

        while (true) {

            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. View Profile");
            System.out.println("2. View My Fines");
            System.out.println("3. View Balance");
            System.out.println("4. Pay Fine");
            System.out.println("5. Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {

                System.out.println("Name : " + s.username);
                System.out.println("Role : " + s.role);
            }

            else if (ch == 2) {

                for (Payment p : payments) {

                    if (p.student.equals(s.username)) {

                        System.out.println("Fine ID : " + p.id);
                        System.out.println("Type : " + p.type);
                        System.out.println("Total Amount : " + p.amount);
                        System.out.println("Remaining Balance : " + p.balance);
                        System.out.println("Status : " + p.status);
                        System.out.println("---------------------");
                    }
                }
            }

            else if (ch == 3) {

                System.out.println("Total Balance : " + s.balance);
            }

            else if (ch == 4) {

                payFine(s);
            }

            else if (ch == 5)
                break;
        }
    }

    // ADD FINE
    static void addFine() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.println("Fine Types:");
        System.out.println("1. Library Fine");
        System.out.println("2. Late Fee");
        System.out.println("3. ID Card Fine");

        int t = sc.nextInt();
        sc.nextLine();

        String type = "";

        if (t == 1)
            type = "Library Fine";
        else if (t == 2)
            type = "Late Fee";
        else
            type = "ID Card Fine";

        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        Payment p = new Payment(fineIdCounter++, name, type, amt, "Unpaid");

        payments.add(p);

        for (User u : users)
            if (u.username.equals(name))
                u.balance += amt;

        System.out.println("Fine Added Successfully");
    }

    // VIEW FINES
    static void viewFine() {

        for (Payment p : payments) {

            System.out.println("ID : " + p.id);
            System.out.println("Student : " + p.student);
            System.out.println("Type : " + p.type);
            System.out.println("Total Amount : " + p.amount);
            System.out.println("Remaining Balance : " + p.balance);
            System.out.println("Status : " + p.status);
            System.out.println("---------------------");
        }
    }

    // DELETE FINE
    static void deleteFine() {

        System.out.print("Enter Fine ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        payments.removeIf(p -> p.id == id);

        System.out.println("Fine Deleted");
    }

    // SEARCH FINE
    static void searchFine() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        for (Payment p : payments)

            if (p.student.equals(name))

                System.out.println(p.id + "  " + p.type + "  " + p.amount + "  " + p.status);
    }

    // UPDATE FINE
    static void updateFine() {

        System.out.print("Enter Fine ID: ");
        int id = sc.nextInt();

        for (Payment p : payments)

            if (p.id == id) {

                System.out.print("Enter new amount: ");
                p.amount = sc.nextDouble();
                p.balance = p.amount;

                System.out.println("Fine Updated");
            }
    }

    // TOTAL COLLECTION
    static void totalCollection() {

        double total = 0;

        for (Payment p : payments)

            if (p.status.equals("Paid"))
                total += p.amount;

        System.out.println("Total Collection = " + total);
    }

    // ADVANCED PAY FINE (PARTIAL PAYMENT)
    static void payFine(User s) {

        System.out.print("Enter Fine ID to pay: ");
        int id = sc.nextInt();

        for (Payment p : payments) {

            if (p.id == id && p.student.equals(s.username)) {

                System.out.println("Total Amount : " + p.amount);
                System.out.println("Remaining Balance : " + p.balance);

                System.out.print("Enter amount to pay: ");
                double pay = sc.nextDouble();

                if (pay > p.balance) {

                    System.out.println("You cannot pay more than remaining balance");
                    return;
                }

                p.balance = p.balance - pay;
                s.balance = s.balance - pay;

                if (p.balance == 0)
                    p.status = "Paid";
                else
                    p.status = "Partially Paid";

                System.out.println("Payment Successful");
                System.out.println("Remaining Balance : " + p.balance);

                return;
            }
        }

        System.out.println("Fine not found");
    }
}

// USER CLASS
class User {

    String username;
    String password;
    String role;
    double balance = 0;

    User(String u, String p, String r) {

        username = u;
        password = p;
        role = r;
    }
}

// PAYMENT CLASS
class Payment {

    int id;
    String student;
    String type;
    double amount;
    double balance;
    String status;

    Payment(int i, String s, String t, double a, String st) {

        id = i;
        student = s;
        type = t;
        amount = a;
        balance = a;
        status = st;
    }
}