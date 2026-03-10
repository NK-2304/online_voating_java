import java.util.Scanner;

public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void showMenu() {
        System.out.println("\n-------------- ADMIN DASHBOARD --------------");
        System.out.println("1. Register New Voter");
        System.out.println("2. Add Election Candidate");
        System.out.println("3. View Live Election Results");
        System.out.println("4. Logout");
        System.out.print("Please enter an option: ");
    }

    @Override
    public void execute(ElectionRegistry registry, Scanner sc) {
        int opt = sc.nextInt();
        switch (opt) {
            case 1 -> handleVoterRegistration(registry, sc);
            case 2 -> handleAddCandidate(registry, sc);
            case 3 -> handleViewResults(registry);
            case 4 -> setisLoggedIn(false);
        }
    }

    public void handleVoterRegistration(ElectionRegistry registry, Scanner sc) {
        System.out.print("Enter Username for new Voter: ");
        String name = sc.next();
        System.out.print("Enter Password for new Voter: ");
        String pass = sc.next();
        sc.nextLine(); // buffer

        registry.registerVoter(name, pass);
    }

    public void handleAddCandidate(ElectionRegistry registry, Scanner sc) {
        System.out.print("Enter the name of the new Candidate: ");
        String candidateName = sc.nextLine();

        registry.addCandidate(candidateName);
    }

    public void handleViewResults(ElectionRegistry registry) {
        registry.displayResults();
    }
}