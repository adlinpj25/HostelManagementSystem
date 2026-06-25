import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        FileManager fm = new FileManager();

        RoomManager rm = new RoomManager();

        Scanner sc = new Scanner(System.in);

        StudentManager sm = new StudentManager();

        sm.setStudents(fm.loadStudents());

        Admin admin = new Admin();

           System.out.println("===== HOSTEL LOGIN =====");

           System.out.print("Username: ");
           String user = sc.nextLine();

           System.out.print("Password: ");
           String pass = sc.nextLine();

        if (!admin.login(user, pass)) {

           System.out.println("Invalid Login");
           return;
}

System.out.println("Login Successful");

    
        while (true) {

            System.out.println("\n===== HOSTEL MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Add Room");
            System.out.println("6. View Rooms");
            System.out.println("7. Allocate Room");
            System.out.println("8. Pay fees");
            System.out.println("9. Show Vacant Rooms");
            System.out.println("10. View All Students");
            System.out.println("11. View Pending Fees");
            System.out.println("12. Exit");
            System.out.println("13. Dashboard");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("College: ");
                    String college = sc.nextLine();

                    System.out.print("Student ID: ");
                    String id = sc.nextLine();

                    System.out.print("Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Room No: ");
                    int roomNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Fees: ");
                    double fees = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(
                            name,
                            college,
                            id,
                            year,
                            dept,
                            roomNo,
                            fees
                            
                    );

                    sm.addStudent(s);
                    fm.saveStudent(s);

                    break;

                case 2:

                    System.out.print("Enter Student ID: ");
                    String searchId = sc.nextLine();

                    sm.searchStudent(searchId);

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    String updateId = sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    sm.updateStudent(updateId, newName);

                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    String deleteId = sc.nextLine();
                    sm.deleteStudent(deleteId);

                    break;
                case 5:

                   System.out.print("Room No: ");
                   int roomNumber = sc.nextInt();

                   System.out.print("Floor No: ");
                   int floorNo = sc.nextInt();
                   sc.nextLine();

                   System.out.print("Room Type: ");
                   String roomType = sc.nextLine();

                   System.out.print("Capacity: ");
                   int capacity = sc.nextInt();
                   sc.nextLine();

                   Room room = new Room(
                           roomNumber,
                           floorNo,
                           roomType,
                           capacity
    );

                    rm.addRoom(room);
                    fm.saveRoom(room);

                    break;
                case 6:

                    rm.viewRooms();

                    break;
                case 7:

                    System.out.print("Enter Room No: ");
                    int allocateRoomNo = sc.nextInt();
                    sc.nextLine();

                    rm.allocateRoom(allocateRoomNo);

                    break;

                case 8:

                    System.out.print("Enter Student ID: ");
                    String feeId = sc.nextLine();

                    boolean found = false;

                    for (Student st : sm.students) {

                        if (st.studentId.equals(feeId)) {

                            st.feesPaid = true;
                            found = true;

                            System.out.println("Fees Paid Successfully");
                            break;
                        }
                    }           

                   if (!found) {
                       System.out.println("Student Not Found");
                    }

                    break;
        
    

                 case 9:

                    rm.showVacantRooms();

                    break;
                case 10:

                    sm.viewAllStudents();

                    break;

                case 11:

                    sm.viewPendingFees();

                    break;

                case 12:

                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);

                   break;    
                case 13:

                   System.out.println("\n===== DASHBOARD =====");

                   System.out.println(
                           "Total Students : "
                            + sm.getStudentCount());

                    System.out.println(
                           "Total Rooms : "
                            + rm.getRoomCount());

    System.out.println(
            "Pending Fees : "
            + sm.getPendingFeesCount());

    break;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}