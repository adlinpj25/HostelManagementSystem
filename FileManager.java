import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    public void saveStudent(Student s) {
        try (FileWriter fw = new FileWriter("students.txt", true)) {
            fw.write(s.toCsv() + "\n");
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }

    public ArrayList<Student> loadStudents() {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                Student s = Student.fromCsv(line);
                if (s != null) {
                    students.add(s);
                }
            }
        } catch (Exception e) {
            System.out.println("No Student File Found");
        }

        return students;
    }

    public void overwriteStudents(ArrayList<Student> students) {
        try (FileWriter fw = new FileWriter("students.txt", false)) {
            for (Student s : students) {
                fw.write(s.toCsv() + "\n");
            }
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }

    public void saveRoom(Room room) {
        try (FileWriter fw = new FileWriter("rooms.txt", true)) {
            fw.write(room.toCsv() + "\n");
        } catch (IOException e) {
            System.out.println("Error Saving Room");
        }
    }

    public ArrayList<Room> loadRooms() {
        ArrayList<Room> rooms = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("rooms.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                Room room = Room.fromCsv(line);
                if (room != null) {
                    rooms.add(room);
                }
            }
        } catch (Exception e) {
            System.out.println("No Room File Found");
        }

        return rooms;
    }

    public void overwriteRooms(ArrayList<Room> rooms) {
        try (FileWriter fw = new FileWriter("rooms.txt", false)) {
            for (Room room : rooms) {
                fw.write(room.toCsv() + "\n");
            }
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
}

