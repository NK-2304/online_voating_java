import java.util.Scanner;

public class Voter extends User {

    private boolean hasVoted = false;

    public Voter(String username, String password) {
        super(username, password);
    }

    @Override
    public void showMenu() {
        System.out.println("\n--------------VOTER DASHBOARD --------------");
        System.out.println("1. Cast your Vote");
        System.out.println("2. Check My Voting Status");
        System.out.println("3. Logout");
        System.out.print("Please enter an option: ");
    }

    public void handleVoting(ElectionRegistry registry, Scanner sc, String voterName) {
        if (hasVoted) {
            System.out.println("[ERROR] You have already cast your vote!");
            return;
        }

        registry.showCandidates();

        System.out.print("Enter the name of the candidate you want to vote for: ");
        sc.nextLine();
        String candidate = sc.nextLine();

        boolean success = registry.processVote(voterName, candidate);

        if (success) {
            System.out.println("[CONFIRMED] Your vote has been officially recorded..");
        }
    }

    public void dispVotingStatus() {
        if (!hasVoted) {
            System.out.println("You haven't voted yet..");
        } else {
            System.out.println("You had already voted..");
        }
    }

    public boolean getHasVoted() {
        return hasVoted;
    }

    public void setHasVoted() {
        hasVoted = true;
    }
}
