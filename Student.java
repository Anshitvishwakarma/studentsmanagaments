
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.*;

public class Student {
    static LinkedList<Student> list = new LinkedList<>();

    Student(String id, String name, String addss, String college) {
        this.id = id;
        this.name = name;
        this.addss = addss;
    }

    Student(String id, String name, String addss) {
        this.id = id;
        this.name = name;
        this.addss = addss;
    }

    String name;
    String id;
    String addss;
    final static String college = "BANSAL COLLEGE OF ENGINEERING";

    public static void searchstudent() {
        Scanner sc = new Scanner(System.in);
        // System.out.println("ENTER STUDENT ID");
        // String ID = sc.nextLine().trim();
        try {
            BufferedReader file = new BufferedReader(new FileReader("Anshit.txt"));
            String l;
            boolean found = false;
            System.out.println("ENTER STUDENT ID");
            String ID = sc.nextLine().trim();
            while ((l = file.readLine()) != null) {

                if (l.contains(ID)) {

                    System.out.println(l);
                    found = true;
                    break;
                }
            }
            file.close();
            if (!found) {
                System.out.println("Invali Id");

            }
        } catch (Exception e) {
            System.out.println("file is null !!");
        }
    }

    public static void addstudent() throws Exception {
        Scanner sc = new Scanner(System.in);

        File f = new File("Anshit.txt");
        f.createNewFile();

        System.out.println("Enter ID:");
        String id = sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Address:");
        String addss = sc.nextLine();
        System.out.println(college);

        FileWriter w = new FileWriter("Anshit.txt", true);
        w.write("ID = " + id + " NAME =  " + name + "  ADDRESS = " + addss + "\n");
        w.close();

        Student s = new Student(id, name, addss);
        list.add(s);
        System.out.println("Student Added");

    }

    public static void displaystudents() {

        try {
            BufferedReader file = new BufferedReader(new FileReader("Anshit.txt"));
            String l;
            while ((l = file.readLine()) != null) {
                System.out.println(l);
            }
            System.out.println("display all studens:");
            file.close();
        } catch (Exception e) {
            System.out.println("file is null");
        }
    }

    public static void updatestudent() {
    try {
        Scanner sc = new Scanner(System.in);

        File file = new File("Anshit.txt");
        File tempFile = new File("temp.txt");

        BufferedReader br = new BufferedReader(new FileReader(file));
        BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

        System.out.print("Enter ID to update: ");
        String ID = sc.nextLine().trim();

        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {

            // 👉 match "ID = 101"
            if (line.contains("ID = " + ID)) {

                found = true;

                System.out.print("Enter new ID: ");
                String newId = sc.nextLine();

                System.out.print("Enter new Name: ");
                String name = sc.nextLine();

                System.out.print("Enter new Address: ");
                String address = sc.nextLine();

                // same format me write karo
                bw.write("ID = " + newId + " NAME = " + name + " ADDRESS = " + address);
                bw.newLine();

            } else {
                bw.write(line);
                bw.newLine();
            }
        }

        br.close();
        bw.close();

        file.delete();
        tempFile.renameTo(file);

        if (found) {
            System.out.println("✅ Update successful");
        } else {
            System.out.println("❌ ID not found");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
        

 public static void deletestudent() {
    try {
        Scanner sc = new Scanner(System.in);

        File file = new File("Anshit.txt");
        File tempFile = new File("temp.txt");

        BufferedReader br = new BufferedReader(new FileReader(file));
        BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

        System.out.print("Enter ID to delete: ");
        String ID = sc.nextLine().trim();

        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {

            // 👉 match "ID = 101"
            if (line.contains("ID = " + ID)) {
                found = true;
                continue; // skip = delete
            }

            bw.write(line);
            bw.newLine();
        }

        br.close();
        bw.close();

        file.delete();
        tempFile.renameTo(file);

        if (found) {
            System.out.println("✅ Student deleted successfully");
        } else {
            System.out.println("❌ ID not found");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public static void exitprogram() {
        System.out.println("thankyou !!!Exit ");
    }

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student  ");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("ENTER YOUR CHOICE ::");
            int choose = sc.nextInt();

            switch (choose) {

                case 1:

                    addstudent();

                    break;

                case 2:

                    displaystudents();

                    break;

                case 3:
                    searchstudent();
                    break;

                case 4:
                    updatestudent();
                    break;

                case 5:
                    deletestudent();
                    break;

                case 6:
                    exitprogram();
                    break;
                default:
                    System.out.println("Invalid choice! Try again");
            }

        }
    }
}