import java.util.Map;

public class Room {

    int roomNo;
    int floorNo;
    String roomType;
    int capacity;
    int occupied;

    public Room() {
    }

    public Room(int roomNo, int floorNo, String roomType, int capacity) {
        this.roomNo = roomNo;
        this.floorNo = floorNo;
        this.roomType = roomType;
        this.capacity = capacity;
        this.occupied = 0;
    }

    public static Room fromCsv(String csv) {
        String[] data = csv.split(",");
        if (data.length < 5) {
            return null;
        }

        Room room = new Room(
                Integer.parseInt(data[0]),
                Integer.parseInt(data[1]),
                data[2],
                Integer.parseInt(data[3])
        );

        room.occupied = Integer.parseInt(data[4]);
        return room;
    }

    public String toCsv() {
        return roomNo + "," +
                floorNo + "," +
                roomType + "," +
                capacity + "," +
                occupied;
    }

    public String toJson() {
        return "{" +
                JsonUtil.quote("roomNo") + ":" + roomNo + "," +
                JsonUtil.quote("floorNo") + ":" + floorNo + "," +
                JsonUtil.quote("roomType") + ":" + JsonUtil.quote(roomType) + "," +
                JsonUtil.quote("capacity") + ":" + capacity + "," +
                JsonUtil.quote("occupied") + ":" + occupied +
                "}";
    }

    public static Room fromJson(String json) {
        if (json == null || json.isEmpty()) {
            return null;
        }

        Map<String, String> data = JsonUtil.parseJson(json);
        if (!data.containsKey("roomNo")) {
            return null;
        }

        Room room = new Room(
                Integer.parseInt(data.getOrDefault("roomNo", "0")),
                Integer.parseInt(data.getOrDefault("floorNo", "0")),
                data.getOrDefault("roomType", ""),
                Integer.parseInt(data.getOrDefault("capacity", "0"))
        );

        room.occupied = Integer.parseInt(data.getOrDefault("occupied", "0"));
        return room;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public int getFloorNo() {
        return floorNo;
    }

    public void setFloorNo(int floorNo) {
        this.floorNo = floorNo;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getOccupied() {
        return occupied;
    }

    public void setOccupied(int occupied) {
        this.occupied = occupied;
    }
}

