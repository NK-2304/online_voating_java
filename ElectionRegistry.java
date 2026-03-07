import java.util.HashMap;
import java.util.Map;

public class ElectionRegistry {

    private HashMap<String, Voter> voterDB = new HashMap<>();
    private HashMap<String, Integer> candidateDB = new HashMap<>();

    public void registerVoter(String name, String pass) {
        if (!voterDB.containsKey(name)) {
            voterDB.put(name, new Voter(name, pass));
            System.out.println("[SYSTEM] Voter " + name + " registered successfully.");
        } else {
            System.out.println("[ERROR] Username already exists.");
        }
    }

    public Voter getVoter(String name) {
        return voterDB.get(name);
    }

    public void addCandidate(String candidateName) {
        if (!candidateDB.containsKey(candidateName)) {
            candidateDB.put(candidateName, 0); // Start with 0 votes
            System.out.println("[SYSTEM] Candidate " + candidateName + " added to canditateDB.");
        } else {
            System.out.println("[ERROR] Candidate already exists.");
        }
    }

    public void showCandidates() {
        int i = 0;
        for (String candidate : candidateDB.keySet()) {
            i++;
            System.out.printf("%d) %s\n", i, candidate);
        }
    }

    public boolean processVote(String voterName, String candidateName) {
        Voter voter = voterDB.get(voterName);

        // 1. Check if Voter exists
        if (voter == null) {
            System.out.println("[ERROR] Voter is not registered yet..");
            return false;
        }

        // 2. Check if Voter already voted
        if (voter.getHasVoted()) {
            System.out.println("[DENIED] Voter has already voted.");
            return false;
        }

        // 3. Check if Candidate exists
        if (!candidateDB.containsKey(candidateName)) {
            System.out.println("[DENIED] Candidate not found.");
            return false;
        }

        // 4. else.. increment candidate vote
        candidateDB.put(candidateName, candidateDB.get(candidateName) + 1);

        // set hasVoted to true
        voter.setHasVoted();

        System.out.println("[SUCCESS] Vote recorded successfully for " + candidateName);
        return true;
    }

    // disp current voted result..
    public void displayResults() {
        System.out.println("\n--- LIVE ELECTION RESULTS ---");
        for (Map.Entry<String, Integer> entry : candidateDB.entrySet()) {
            System.out.println("Candidate: " + entry.getKey() + " | Votes: " + entry.getValue());
        }
    }
}