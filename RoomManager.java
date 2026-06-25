import java.util.ArrayList;

public class RoomManager {

    ArrayList<Room> rooms = new ArrayList<>();

    public void addRoom(Room room) {
        rooms.add(room);
        System.out.println("Room Added Successfully");
    }

    public void setRooms(ArrayList<Room> rooms) {
        this.rooms = rooms;
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public Room getRoomByNumber(int roomNo) {
        for (Room room : rooms) {
            if (room.roomNo == roomNo) {
                return room;
            }
        }
        return null;
    }

    public void viewRooms() {
        if (rooms.isEmpty()) {
            System.out.println("No Rooms Found");
            return;
        }

        for (Room room : rooms) {
            System.out.println("\nRoom No : " + room.roomNo);
            System.out.println("Floor No : " + room.floorNo);
            System.out.println("Room Type : " + room.roomType);
            System.out.println("Capacity : " + room.capacity);
            System.out.println("Occupied : " + room.occupied);
        }
    }

    public boolean allocateRoom(int roomNo) {
        for (Room room : rooms) {
            if (room.roomNo == roomNo) {
                if (room.occupied < room.capacity) {
                    room.occupied++;
                    System.out.println("Room Allocated Successfully");
                    return true;
                }
                System.out.println("Room Full");
                return false;
            }
        }
        System.out.println("Room Not Found");
        return false;
    }

    public void showVacantRooms() {
        boolean found = false;

        for (Room room : rooms) {
            if (room.occupied < room.capacity) {
                System.out.println("\nRoom No : " + room.roomNo);
                System.out.println("Floor No : " + room.floorNo);
                System.out.println("Room Type : " + room.roomType);
                System.out.println("Capacity : " + room.capacity);
                System.out.println("Occupied : " + room.occupied);
                System.out.println("Vacant Beds : " + (room.capacity - room.occupied));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Vacant Rooms Available");
        }
    }

    public int getRoomCount() {
        return rooms.size();
    }
}
