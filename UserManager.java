import java.util.*;

class UserManager {

    static HashMap<String, User> users = new HashMap<>();

    static void register(Scanner sc) {

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        if(users.containsKey(email)){
            System.out.println("User already exists!");
            return;
        }

        System.out.print("Password: ");
        String pass = sc.nextLine();

        System.out.print("Role (jobseeker/recruiter): ");
        String role = sc.nextLine();

        users.put(email, new User(name,email,pass,role));

        System.out.println("Account created successfully!");
    }

    static User login(Scanner sc){

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if(users.containsKey(email) && users.get(email).password.equals(pass)){
            System.out.println("Login successful!");
            return users.get(email);
        }

        System.out.println("Invalid credentials!");
        return null;
    }
}
