import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class ApiServer {

    private final FileManager fileManager;
    private final StudentManager studentManager;
    private final RoomManager roomManager;

    public ApiServer() {
        this.fileManager = new FileManager();
        this.studentManager = new StudentManager();
        this.roomManager = new RoomManager();

        studentManager.setStudents(fileManager.loadStudents());
        roomManager.setRooms(fileManager.loadRooms());
    }

    public void start(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/students", new StudentsHandler());
        server.createContext("/rooms", new RoomsHandler());
        server.createContext("/dashboard", new DashboardHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("API Server started on port " + port);
    }

    private void sendJsonResponse(HttpExchange exchange, int statusCode, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    private String readBody(HttpExchange exchange) throws IOException {
        return new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
    }

    private class StudentsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            String[] segments = path.split("/");

            if (method.equalsIgnoreCase("GET")) {
                if (segments.length == 2 || segments[2].isEmpty()) {
                    handleGetAllStudents(exchange);
                    return;
                }
                handleGetStudent(exchange, segments[2]);
                return;
            }

            if (method.equalsIgnoreCase("POST")) {
                handleCreateStudent(exchange);
                return;
            }

            if (method.equalsIgnoreCase("PUT") && segments.length == 3) {
                handleUpdateStudent(exchange, segments[2]);
                return;
            }

            if (method.equalsIgnoreCase("DELETE") && segments.length == 3) {
                handleDeleteStudent(exchange, segments[2]);
                return;
            }

            exchange.sendResponseHeaders(405, -1);
            exchange.close();
        }

        private void handleGetAllStudents(HttpExchange exchange) throws IOException {
            ArrayList<Student> students = studentManager.students;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (int i = 0; i < students.size(); i++) {
                sb.append(students.get(i).toJson());
                if (i < students.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("]");
            sendJsonResponse(exchange, 200, sb.toString());
        }

        private void handleGetStudent(HttpExchange exchange, String id) throws IOException {
            Student student = studentManager.getStudentById(id);
            if (student == null) {
                sendJsonResponse(exchange, 404, "{\"error\":\"Student not found\"}");
                return;
            }
            sendJsonResponse(exchange, 200, student.toJson());
        }

        private void handleCreateStudent(HttpExchange exchange) throws IOException {
            String body = readBody(exchange);
            Student student = Student.fromJson(body);
            if (student == null || student.getStudentId() == null || student.getStudentId().isEmpty()) {
                sendJsonResponse(exchange, 400, "{\"error\":\"Invalid student payload\"}");
                return;
            }
            studentManager.addStudent(student);
            fileManager.saveStudent(student);
            sendJsonResponse(exchange, 201, student.toJson());
        }

        private void handleUpdateStudent(HttpExchange exchange, String id) throws IOException {
            String body = readBody(exchange);
            Student updatedStudent = Student.fromJson(body);
            if (updatedStudent == null) {
                sendJsonResponse(exchange, 400, "{\"error\":\"Invalid payload\"}");
                return;
            }
            if (!studentManager.updateStudentById(id, updatedStudent)) {
                sendJsonResponse(exchange, 404, "{\"error\":\"Student not found\"}");
                return;
            }
            fileManager.overwriteStudents(studentManager.students);
            sendJsonResponse(exchange, 200, updatedStudent.toJson());
        }

        private void handleDeleteStudent(HttpExchange exchange, String id) throws IOException {
            if (!studentManager.deleteStudentById(id)) {
                sendJsonResponse(exchange, 404, "{\"error\":\"Student not found\"}");
                return;
            }
            fileManager.overwriteStudents(studentManager.students);
            sendJsonResponse(exchange, 204, "{}");
        }
    }

    private class RoomsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            String[] segments = path.split("/");

            if (method.equalsIgnoreCase("GET")) {
                if (segments.length == 2 || segments[2].isEmpty()) {
                    handleGetAllRooms(exchange);
                    return;
                }
                handleGetRoom(exchange, Integer.parseInt(segments[2]));
                return;
            }

            if (method.equalsIgnoreCase("POST")) {
                handleCreateRoom(exchange);
                return;
            }

            if (method.equalsIgnoreCase("PUT") && segments.length == 3) {
                handleAllocateRoom(exchange, Integer.parseInt(segments[2]));
                return;
            }

            exchange.sendResponseHeaders(405, -1);
            exchange.close();
        }

        private void handleGetAllRooms(HttpExchange exchange) throws IOException {
            ArrayList<Room> rooms = roomManager.getRooms();
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (int i = 0; i < rooms.size(); i++) {
                sb.append(rooms.get(i).toJson());
                if (i < rooms.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append("]");
            sendJsonResponse(exchange, 200, sb.toString());
        }

        private void handleGetRoom(HttpExchange exchange, int roomNo) throws IOException {
            Room room = roomManager.getRoomByNumber(roomNo);
            if (room == null) {
                sendJsonResponse(exchange, 404, "{\"error\":\"Room not found\"}");
                return;
            }
            sendJsonResponse(exchange, 200, room.toJson());
        }

        private void handleCreateRoom(HttpExchange exchange) throws IOException {
            String body = readBody(exchange);
            Room room = Room.fromJson(body);
            if (room == null) {
                sendJsonResponse(exchange, 400, "{\"error\":\"Invalid room payload\"}");
                return;
            }
            roomManager.addRoom(room);
            fileManager.saveRoom(room);
            sendJsonResponse(exchange, 201, room.toJson());
        }

        private void handleAllocateRoom(HttpExchange exchange, int roomNo) throws IOException {
            if (roomManager.allocateRoom(roomNo)) {
                fileManager.overwriteRooms(roomManager.getRooms());
                sendJsonResponse(exchange, 200, "{\"message\":\"Room allocated\"}");
            } else {
                sendJsonResponse(exchange, 404, "{\"error\":\"Room not available\"}");
            }
        }
    }

    private class DashboardHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!exchange.getRequestMethod().equalsIgnoreCase("GET")) {
                exchange.sendResponseHeaders(405, -1);
                exchange.close();
                return;
            }

            int totalStudents = studentManager.getStudentCount();
            int totalRooms = roomManager.getRoomCount();
            int pendingFees = studentManager.getPendingFeesCount();

            String json = "{" +
                    JsonUtil.quote("totalStudents") + ":" + totalStudents + "," +
                    JsonUtil.quote("totalRooms") + ":" + totalRooms + "," +
                    JsonUtil.quote("pendingFees") + ":" + pendingFees +
                    "}";

            sendJsonResponse(exchange, 200, json);
        }
    }
        public static void addCorsHeaders(com.sun.net.httpserver.HttpExchange exchange) {
    exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
    exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
    exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
}
    public static void main(String[] args) {
        try {
            new ApiServer().start(8084);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void addCors(HttpExchange exchange) {
    exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
    exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
    exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
}

}
