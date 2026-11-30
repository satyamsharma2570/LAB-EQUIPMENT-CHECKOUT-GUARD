package javaproject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EquipmentDAO equipmentDAO = new EquipmentDAO();
        StudentDAO studentDAO = new StudentDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        int choice;

        do {

            System.out.println("\n===== LAB EQUIPMENT CHECKOUT GUARD =====");

            System.out.println("1. Add Equipment");
            System.out.println("2. View Equipment");
            System.out.println("3. Add Student");
            System.out.println("4. View Students");
            System.out.println("5. Issue Equipment");
            System.out.println("6. Return Equipment");
            System.out.println("7. Overdue Report");
            System.out.println("8. Maintenance Report");
            System.out.println("9. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Equipment Name: ");
                    String name = sc.nextLine();

                    System.out.print("Identification Number: ");
                    String number = sc.nextLine();

                    System.out.print("Total Quantity: ");
                    int quantity = sc.nextInt();

                    if (quantity <= 0) {
                        System.out.println("Quantity must be positive!");
                        break;
                    }

                    equipmentDAO.addEquipment(name, number, quantity);
                    break;

                case 2:

                    equipmentDAO.showEquipment();
                    break;

                case 3:

                    System.out.print("Student Name: ");
                    String studentName = sc.nextLine();

                    System.out.print("Roll Number: ");
                    String roll = sc.nextLine();

                    studentDAO.addStudent(studentName, roll);
                    break;

                case 4:

                    studentDAO.showStudents();
                    break;

                case 5:

                    System.out.print("Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Equipment ID: ");
                    int equipmentId = sc.nextInt();

                    System.out.print("Number of Days: ");
                    int days = sc.nextInt();

                    try {

                        transactionDAO.issueEquipment(
                                studentId, equipmentId, days);

                    } catch (InvalidRequestException e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 6:

                    System.out.print("Transaction ID: ");
                    int transactionId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Condition (GOOD/DAMAGED): ");
                    String condition = sc.nextLine();

                    transactionDAO.returnEquipment(
                            transactionId, condition);

                    break;

                case 7:

                    transactionDAO.showOverdueEquipment();
                    break;

                case 8:

                    transactionDAO.showMaintenanceReport();
                    break;

                case 9:

                    System.out.println("Thank You! Exiting Project.");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
