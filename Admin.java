public class Admin {

    String username = "admin";
    String password = "1234";

    public boolean login(String user, String pass) {

        return username.equals(user) &&
               password.equals(pass);
    }
}
