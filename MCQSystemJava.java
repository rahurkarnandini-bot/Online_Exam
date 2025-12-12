import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class MCQSystemJava {
    static Scanner scanner = new Scanner(System.in);
    static String username = "user1";
    static String password = "1111";
    static int timeLeft = 60; // total time in seconds
    static Timer timer = new Timer();

    public static void main(String[] args) {
        showLogin();
    }

    // Login screen
    public static void showLogin() {
        System.out.println("=== MCQ Exam System - Login ===");
        boolean loggedIn = false;

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter username: ");
            String userInput = scanner.next();
            System.out.print("Enter password: ");
            String passInput = scanner.next();

            if (userInput.equals(username) && passInput.equals(password)) {
                loggedIn = true;
                break;
            } else {
                System.out.println("Invalid credentials! Try again.");
            }
        }

        if (loggedIn) {
            System.out.println("Login successful!\n");
            showMenu();
        } else {
            System.out.println("Too many failed attempts! Exiting...");
        }
    }

    // Main menu
    public static void showMenu() {
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Update Profile / Password");
            System.out.println("2. Start Java MCQ Exam");
            System.out.println("3. Logout");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    updateProfile();
                    break;
                case 2:
                    startExam();
                    break;
                case 3:
                    System.out.println("Logged out successfully!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Profile update
    public static void updateProfile() {
        System.out.print("Enter new password: ");
        String newPass = scanner.next();
        if (!newPass.isEmpty()) {
            password = newPass;
            System.out.println("Password updated successfully!");
        } else {
            System.out.println("Password cannot be empty!");
        }
    }

    // Start MCQ exam with Java questions
    public static void startExam() {
        String[] questions = {
            "1. Which of these is a valid Java identifier?",
            "2. What is the size of int in Java?",
            "3. Which keyword is used to inherit a class in Java?",
            "4. Which method is the entry point of a Java program?",
            "5. Which of the following is NOT a Java access modifier?"
        };

        String[][] options = {
            {"1. 123abc", "2. _myVar", "3. #value", "4. $money"},
            {"1. 2 bytes", "2. 4 bytes", "3. 8 bytes", "4. Depends on system"},
            {"1. implements", "2. extends", "3. inherits", "4. super"},
            {"1. main()", "2. start()", "3. init()", "4. run()"},
            {"1. public", "2. private", "3. protected", "4. internal"}
        };

        int[] answers = {2, 2, 2, 1, 4}; // correct option numbers

        int score = 0;
        timeLeft = 60;

        // Timer for auto-submit
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                timeLeft--;
                if (timeLeft <= 0) {
                    System.out.println("\nTime's up! Exam auto-submitted.");
                    timer.cancel();
                }
            }
        }, 1000, 1000);

        for (int i = 0; i < questions.length; i++) {
            if (timeLeft <= 0) break; // auto submit

            System.out.println("\n" + questions[i]);
            for (String opt : options[i]) System.out.println(opt);
            System.out.print("Enter your answer (1-4): ");
            int userAns = scanner.nextInt();
            if (userAns == answers[i]) score++;
        }

        timer.cancel();
        System.out.println("\nYour score: " + score + "/" + questions.length);
    }
}
