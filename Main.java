
import java.util.ArrayList;
import java.util.Scanner;

enum Status {
    PENDING, APPROVED, REJECTED
}

class Reimbursement {
    int id;
    String employee;
    String category;
    double amount;
    Status status;

    Reimbursement(int id, String employee,
                  String category, double amount) {
        this.id = id;
        this.employee = employee;
        this.category = category;
        this.amount = amount;
        this.status = Status.PENDING;
    }
}

public class Main {

    static ArrayList<Reimbursement> requests = new ArrayList<>();
    static int nextId = 1001;
    static final double APPROVAL_LIMIT = 5000.0;

    static void submitRequest(String employee,
                              String category, double amount) {

        if (employee.isEmpty() || category.isEmpty() || amount <= 0) {
            System.out.println("Invalid reimbursement details.");
            return;
        }

        Reimbursement request = new Reimbursement(
                nextId++, employee, category, amount
        );

        requests.add(request);

        System.out.println("Request submitted successfully!");
        System.out.println("Request ID: " + request.id);
    }

    static Reimbursement findRequest(int id) {
        for (Reimbursement request : requests) {
            if (request.id == id) {
                return request;
            }
        }
        return null;
    }

    static void updateStatus(int id, boolean approve) {

        Reimbursement request = findRequest(id);

        if (request == null) {
            System.out.println("Request not found.");
            return;
        }

        if (request.status != Status.PENDING) {
            System.out.println("Request has already been processed.");
            return;
        }

        if (approve && request.amount > APPROVAL_LIMIT) {
            System.out.println("Amount exceeds approval limit of Rs. "
                    + APPROVAL_LIMIT);
            System.out.println("Requires senior manager approval.");
            return;
        }

        request.status = approve ? Status.APPROVED : Status.REJECTED;

        System.out.println("Request " + request.status + " successfully.");
    }

    static void displayRequests() {

        if (requests.isEmpty()) {
            System.out.println("No reimbursement requests found.");
            return;
        }

        System.out.println("\n===== REIMBURSEMENT RECORDS =====");

        for (Reimbursement request : requests) {
            System.out.println("\nID: " + request.id);
            System.out.println("Employee: " + request.employee);
            System.out.println("Category: " + request.category);
            System.out.printf("Amount: Rs. %.2f%n", request.amount);
            System.out.println("Status: " + request.status);
        }
    }

    static void displaySummary() {

        double approved = 0;
        double pending = 0;
        double rejected = 0;

        for (Reimbursement request : requests) {

            switch (request.status) {
                case APPROVED:
                    approved += request.amount;
                    break;

                case PENDING:
                    pending += request.amount;
                    break;

                case REJECTED:
                    rejected += request.amount;
                    break;
            }
        }

        System.out.println("\n===== EXPENSE SUMMARY =====");
        System.out.printf("Approved: Rs. %.2f%n", approved);
        System.out.printf("Pending: Rs. %.2f%n", pending);
        System.out.printf("Rejected: Rs. %.2f%n", rejected);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n===== REIMBURSEMENT MANAGER =====");
            System.out.println("1. Submit Request");
            System.out.println("2. Approve Request");
            System.out.println("3. Reject Request");
            System.out.println("4. View All Requests");
            System.out.println("5. View Expense Summary");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Enter a valid menu number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Employee name: ");
                    String employee = sc.nextLine().trim();

                    System.out.print("Expense category: ");
                    String category = sc.nextLine().trim();

                    System.out.print("Expense amount: ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        sc.nextLine();
                        break;
                    }

                    double amount = sc.nextDouble();
                    sc.nextLine();

                    submitRequest(employee, category, amount);
                    break;

                case 2:
                case 3:
                    System.out.print("Enter request ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid request ID.");
                        sc.nextLine();
                        break;
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    updateStatus(id, choice == 2);
                    break;

                case 4:
                    displayRequests();
                    break;

                case 5:
                    displaySummary();
                    break;

                case 6:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}
