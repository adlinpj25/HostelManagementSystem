import java.util.Map;

public class Student {

    String name;
    String college;
    String studentId;
    int year;
    String dept;
    int roomNo;

    double fees;
    boolean feesPaid;

    public Student() {
    }

    public Student(String name,
                   String college,
                   String studentId,
                   int year,
                   String dept,
                   int roomNo,
                   double fees) {

        this.name = name;
        this.college = college;
        this.studentId = studentId;
        this.year = year;
        this.dept = dept;
        this.roomNo = roomNo;
        this.fees = fees;
        this.feesPaid = false;
    }

    public static Student fromCsv(String csv) {
        String[] data = csv.split(",");

        if (data.length < 8) {
            return null;
        }

        Student s = new Student(
                data[0],
                data[1],
                data[2],
                Integer.parseInt(data[3]),
                data[4],
                Integer.parseInt(data[5]),
                Double.parseDouble(data[6])
        );

        s.feesPaid = Boolean.parseBoolean(data[7]);
        return s;
    }

    public String toCsv() {
        return name + "," +
                college + "," +
                studentId + "," +
                year + "," +
                dept + "," +
                roomNo + "," +
                fees + "," +
                feesPaid;
    }

    public String toJson() {
        return "{" +
                JsonUtil.quote("name") + ":" + JsonUtil.quote(name) + "," +
                JsonUtil.quote("college") + ":" + JsonUtil.quote(college) + "," +
                JsonUtil.quote("studentId") + ":" + JsonUtil.quote(studentId) + "," +
                JsonUtil.quote("year") + ":" + year + "," +
                JsonUtil.quote("dept") + ":" + JsonUtil.quote(dept) + "," +
                JsonUtil.quote("roomNo") + ":" + roomNo + "," +
                JsonUtil.quote("fees") + ":" + fees + "," +
                JsonUtil.quote("feesPaid") + ":" + feesPaid +
                "}";
    }

    public static Student fromJson(String json) {
        if (json == null || json.isEmpty()) {
            return null;
        }

        Map<String, String> data = JsonUtil.parseJson(json);
        if (!data.containsKey("studentId")) {
            return null;
        }

        Student s = new Student(
                data.getOrDefault("name", ""),
                data.getOrDefault("college", ""),
                data.getOrDefault("studentId", ""),
                parseInt(data.get("year"), 0),
                data.getOrDefault("dept", ""),
                parseInt(data.get("roomNo"), 0),
                parseDouble(data.get("fees"), 0)
        );

        s.feesPaid = Boolean.parseBoolean(data.getOrDefault("feesPaid", "false"));
        return s;
    }

    private static int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private static double parseDouble(String value, double defaultValue) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public double getFees() {
        return fees;
    }

    public void setFees(double fees) {
        this.fees = fees;
    }

    public boolean getFeesPaid() {
        return feesPaid;
    }

    public void setFeesPaid(boolean feesPaid) {
        this.feesPaid = feesPaid;
    }
}
