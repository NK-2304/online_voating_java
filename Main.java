import java.util.*;

/* ===================== USER ===================== */
class User {
    protected int userId;
    protected String username;
    protected String password;
    protected String role; // USER or ADMIN
    protected boolean hasVoted;

    public User(int userId, String username, String password, String role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
        this.hasVoted = false;
    }

    public String getUsername() {
        return username;
    }

    public boolean hasVoted() {
        return hasVoted;
    }

    public void setHasVoted(boolean hasVoted) {
        this.hasVoted = hasVoted;
    }
}

/* ===================== VOTER ===================== */
class Voter extends User {

    public Voter(int userId, String username, String password) {
        super(userId, username, password, "USER");
    }
}

/* ===================== ADMIN ===================== */
class Admin extends User {

    public Admin(int userId, String username, String password) {
        super(userId, username, password, "ADMIN");
    }
}

/* ===================== CANDIDATE ===================== */
class Candidate {
    private int candidateId;
    private String name;
    private String party;
    private int voteCount;

    public Candidate(int candidateId, String name, String party) {
        this.candidateId = candidateId;
        this.name = name;
        this.party = party;
        this.voteCount = 0;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public String getName() {
        return name;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void addVote() {
        voteCount++;
    }

    @Override
    public String toString() {
        return candidateId + ". " + name + " (" + party + ")";
    }
}

/* ===================== VOTING SYSTEM ===================== */
class VotingSystem {

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Candidate> candidates = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public VotingSystem() {
        // default admin
        users.add(new Admin(1, "admin", "admin123"));

        // default candidates
        candidates.add(new Candidate(1, "Alice", "Party A"));
        candidates.add(new Candidate(2, "Bob", "Party B"));
    }

    /* -------- Register -------- */
    public void registerUser() {
        System.out.print("Enter username: ");
        String username = sc.next();

        System.out.print("Enter password: ");
        String password = sc.next();

        int id = users.size() + 1;
        users.add(new Voter(id, username, password));

        System.out.println("User registered successfully!\n");
    }

    /* -------- Login -------- */
    public User loginUser() {
        System.out.print("Username: ");
        String username = sc.next();

        System.out.print("Password: ");
        String password = sc.next();

        for (User user : users) {
            if (user.username.equals(username) && user.password.equals(password)) {
                System.out.println("Login successful!\n");
                return user;
            }
        }
        System.out.println("Invalid credentials!\n");
        return null;
    }

    /* -------- Voting -------- */
    public void vote(Voter voter) {
        if (voter.hasVoted()) {
            System.out.println("You have already voted!\n");
            return;
        }

        showCandidates();
        System.out.print("Enter candidate ID to vote: ");
        int choice = sc.nextInt();

        for (Candidate c : candidates) {
            if (c.getCandidateId() == choice) {
                c.addVote();
                voter.setHasVoted(true);
                System.out.println("Vote cast successfully!\n");
                return;
            }
        }
        System.out.println("Invalid candidate!\n");
    }

    /* -------- Show Candidates -------- */
    public void showCandidates() {
        for (Candidate c : candidates) {
            System.out.println(c);
        }
    }

    /* -------- Admin: Results -------- */
    public void showResults() {
        System.out.println("\n--- Voting Results ---");
        for (Candidate c : candidates) {
            System.out.println(c.getName() + " : " + c.getVoteCount() + " votes");
        }
        System.out.println();
    }
}

/* ===================== MAIN ===================== */
public class Main {

    public static void main(String[] args) {

        VotingSystem system = new VotingSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int option = sc.nextInt();

            if (option == 1) {
                system.registerUser();
            }

            else if (option == 2) {
                User user = system.loginUser();

                if (user instanceof Voter) {
                    system.vote((Voter) user);
                } else if (user instanceof Admin) {
                    system.showResults();
                }
            }

            else if (option == 3) {
                System.out.println("Thank you!");
                break;
            }

            else {
                System.out.println("Invalid option!\n");
            }
        }
    }
}
