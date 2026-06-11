public class Userregs {

    public void registerUser(String username) throws Exception {

        if (username == null || username.trim().isEmpty()) {
            throw new Exception("Username cannot be empty");
        }

        System.out.println("User Registered Successfully");
    }

    public static void main(String[] args) {

        Userregs u = new Userregs();

        try {
            u.registerUser(null); // Valid username
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}