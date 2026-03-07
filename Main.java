import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ElectionRegistry registry = new ElectionRegistry();

        // initial admin
        Admin systemAdmin = new Admin("admin", "1234");

        // initial canditate
        registry.addCandidate("Alice");
        registry.addCandidate("Bob");

        // initial voter
        registry.registerVoter("nk1234", "1234");

        System.out.println("--- WELCOME TO SECURE-VOTE SYSTEM ---");

        // outer loop..
        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n-----[MAIN MENU]-----");
            System.out.println("1. Admin Login");
            System.out.println("2. Voter Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: // admin login
                    handleLogin(systemAdmin, registry, sc);
                    break;

                case 2: // voter login
                    System.out.print("Enter Voter Username: ");
                    String vname = sc.next();
                    Voter vObject = registry.getVoter(vname);

                    if (vObject != null) {
                        handleLogin(vObject, registry, sc);
                    } else {
                        System.out.println("[ERROR] Voter not found in registry.");
                    }
                    break;

                case 3:
                    System.out.println("Exiting System. Thank you...");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void handleLogin(User user, ElectionRegistry registry, Scanner sc) {
        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (user.verifyPassword(pass)) {
            // otp..
            user.generateOTP();
            System.out.print("Enter the 6-digit OTP: ");
            String otp = sc.next();

            if (user.verifyOTP(otp)) {
                System.out.println("[SUCCESS] Identity Verified.");
                sessionLoop(user, registry, sc);
            } else {
                System.out.println("[FAILED] Invalid OTP. Login failed !!.");
            }
        } else {
            System.out.println("[FAILED] Incorrect Password !!.");
        }
    }

    // inner loop..
    private static void sessionLoop(User user, ElectionRegistry registry, Scanner sc) {
        boolean loggedIn = true;
        while (loggedIn) {
            user.showMenu();
            int opt = sc.nextInt();

            if (user instanceof Admin) {
                Admin admin = (Admin) user;
                switch (opt) {
                    case 1 -> admin.handleVoterRegistration(registry, sc);
                    case 2 -> admin.handleAddCandidate(registry, sc);
                    case 3 -> admin.handleViewResults(registry);
                    case 4 -> loggedIn = false;
                }

            } else if (user instanceof Voter) {
                Voter voter = (Voter) user;
                switch (opt) {
                    case 1 -> voter.handleVoting(registry, sc, voter.getUserName());
                    case 2 -> voter.dispVotingStatus();
                    case 3 -> loggedIn = false;
                }
            }
        }
        System.out.println("Logged out successfully..");
    }
}