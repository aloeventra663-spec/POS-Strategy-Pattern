package login;

import java.util.Scanner;

public class LoginForm {
    public boolean login(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        return "admin".equals(username) && "admin".equals(password);
    }
}
