import dashboard.Dashboard;
import login.LoginForm;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LoginForm loginForm = new LoginForm();

        System.out.println("=== Aplikasi POS ===");
        System.out.println("Login ke sistem");
        if (!loginForm.login(scanner)) {
            System.out.println("Login gagal");
            return;
        }

        System.out.println("Login berhasil");
        Dashboard dashboard = new Dashboard();
        dashboard.tampilkanMenu();
        scanner.close();
    }
}
