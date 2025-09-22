import java.util.Scanner;

public class main{
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.loadFromFile("students.txt");

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: manager.addStudent(sc); break;
                case 2: manager.viewAll(); break;
                case 3: manager.searchStudent(sc); break;
                case 4: manager.deleteStudent(sc); break;
                case 5: manager.saveToFile("students.txt"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
