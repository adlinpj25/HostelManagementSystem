import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student Added Successfully");
    }

    public Student getStudentById(String id) {
        for (Student s : students) {
            if (s.studentId.equals(id)) {
                return s;
            }
        }
        return null;
    }

    public void searchStudent(String id) {
        Student s = getStudentById(id);
        if (s == null) {
            System.out.println("Student Not Found");
            return;
        }

        System.out.println("Student Found");
        System.out.println("Name : " + s.name);
        System.out.println("College : " + s.college);
        System.out.println("ID : " + s.studentId);
        System.out.println("Year : " + s.year);
        System.out.println("Dept : " + s.dept);
        System.out.println("Room No : " + s.roomNo);
        System.out.println("Fees : " + s.fees);
        System.out.println("Fees Paid : " + s.feesPaid);
    }

    public boolean updateStudentById(String id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).studentId.equals(id)) {
                updatedStudent.studentId = id;
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }

    public void updateStudent(String id, String newName) {
        for (Student s : students) {
            if (s.studentId.equals(id)) {
                s.name = newName;
                System.out.println("Updated Successfully");
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    public boolean deleteStudentById(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).studentId.equals(id)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public void deleteStudent(String id) {
        if (deleteStudentById(id)) {
            System.out.println("Deleted Successfully");
        } else {
            System.out.println("Student Not Found");
        }
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        for (Student s : students) {
            System.out.println("\n----------------");
            System.out.println("Name : " + s.name);
            System.out.println("College : " + s.college);
            System.out.println("ID : " + s.studentId);
            System.out.println("Year : " + s.year);
            System.out.println("Dept : " + s.dept);
            System.out.println("Room No : " + s.roomNo);
            System.out.println("Fees : " + s.fees);
            System.out.println("Fees Paid : " + s.feesPaid);
        }
    }

    public void viewPendingFees() {
        boolean found = false;

        for (Student s : students) {
            if (!s.feesPaid) {
                System.out.println("\nID : " + s.studentId);
                System.out.println("Name : " + s.name);
                System.out.println("Fees : " + s.fees);
                found = true;
            }
        }

        if (!found) {
            System.out.println("All Students Paid Fees");
        }
    }

    public int getStudentCount() {
        return students.size();
    }

    public int getPendingFeesCount() {
        int count = 0;
        for (Student s : students) {
            if (!s.feesPaid) {
                count++;
            }
        }
        return count;
    }

    public boolean payFeesByAmount(String studentId, double amount) {
        for (Student st : students) {
            if (st.studentId.equals(studentId)) {
                if (amount >= st.fees) {
                    st.feesPaid = true;
                }
                return true;
            }
        }
        return false;
    }
}
