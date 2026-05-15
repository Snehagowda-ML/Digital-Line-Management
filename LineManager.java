import java.util.ArrayList;
import java.util.List;

public class LineManager {
    private List<Token> tokens = new ArrayList<>();
    private int tokenCounter = 1;
    private int currentServing = 0;

    public Token generateToken(String name, boolean priority) {
        Token t = new Token(tokenCounter++, name, priority);
        tokens.add(t);
        System.out.println("Token generated: " + t);
        return t;
    }

    public void callNext() {
        // Check priority waiters first
        Token next = tokens.stream()
            .filter(t -> t.getStatus().equals("WAITING") && t.isPriority())
            .findFirst()
            .orElse(null);

        // Fall back to regular if no priority waiting
        if (next == null) {
            next = tokens.stream()
                .filter(t -> t.getStatus().equals("WAITING"))
                .findFirst()
                .orElse(null);
        }

        if (next == null) {
            System.out.println("No one waiting.");
            return;
        }

        // Mark previous as DONE
        if (currentServing != 0) {
            final int prev = currentServing;
            tokens.stream()
                .filter(t -> t.getTokenNumber() == prev)
                .findFirst()
                .ifPresent(t -> t.setStatus("DONE"));
        }

        next.setStatus("SERVING");
        currentServing = next.getTokenNumber();
        System.out.println("Now serving: " + next);
    }

    public void showAll() {
        System.out.println("\n--- All Tokens ---");
        if (tokens.isEmpty()) System.out.println("No tokens yet.");
        for (Token t : tokens) System.out.println(t);
        System.out.println("------------------\n");
    }

    public void showWaiting() {
        System.out.println("\n--- Waiting ---");
        tokens.stream()
            .filter(t -> t.getStatus().equals("WAITING"))
            .forEach(System.out::println);
        System.out.println("---------------\n");
    }
}