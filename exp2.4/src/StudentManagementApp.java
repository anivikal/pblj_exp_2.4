import java.util.*;

public class StudentManagementApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            StudentDAO dao = new StudentDAO("jdbc:mysql://localhost:3306/CompanyDB", "root", "your_password");

            int choice;
            do {
                System.out.println("\n1. Add Student\n2. View All Students\n3. Update Student\n4. Delete Student\n5. Exit");
                System.out.print("Choose: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Name: "); String name = sc.nextLine();
                        System.out.print("Dept: "); String dept = sc.nextLine();
                        System.out.print("Marks: "); double marks = sc.nextDouble();

                        dao.addStudent(new Student(id, name, dept, marks));
                        break;
                    case 2:
                        List<Student> students = dao.getAllStudents();
                        for (Student s : students) {
                            System.out.println(s);
                        }
                        break;
                    case 3:
                        System.out.print("ID to update: "); int uid = sc.nextInt(); sc.nextLine();
                        System.out.print("New Name: "); String uname = sc.nextLine();
                        System.out.print("New Dept: "); String udept = sc.nextLine();
                        System.out.print("New Marks: "); double umarks = sc.nextDouble();

                        dao.updateStudent(new Student(uid, uname, udept, umarks));
                        break;
                    case 4:
                        System.out.print("ID to delete: ");
                        int did = sc.nextInt();
                        dao.deleteStudent(did);
                        break;
                }

            } while (choice != 5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
