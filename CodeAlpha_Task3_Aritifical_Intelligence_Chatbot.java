#CodeAlpha_Task3_Aritifical_Intelligence_Chatbot.java


  import java.util.*;

public class AIChatbot {
    static Map<String, String> kb = new LinkedHashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // initial knowledge base
        kb.put("what is your name", "I'm CodeAlpha Bot — a simple Java chatbot.");
        kb.put("how are you", "I'm a program, so I don't have feelings, but I'm ready to help!");
        kb.put("what can you do", "I can answer simple questions, and you can teach me new responses using 'teach:question|answer'.");

        System.out.println("Chatbot started. Type 'exit' to quit. Use 'teach:question|answer' to teach me.");
        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) { System.out.println("Goodbye!"); break; }
            if (input.toLowerCase().startsWith("teach:")) {
                handleTeach(input.substring(6));
                continue;
            }
            String reply = respond(input);
            System.out.println("Bot: " + reply);
        }
    }

    static void handleTeach(String payload) {
        String[] parts = payload.split("\\|", 2);
        if (parts.length < 2) { System.out.println("Teach format invalid. Use: teach:question|answer"); return; }
        String q = normalise(parts[0]);
        String a = parts[1].trim();
        kb.put(q, a);
        System.out.println("Learned: '" + parts[0].trim() + "' -> '" + a + "'");
    }

    static String respond(String input) {
        String n = normalise(input);
        // greetings
        if (n.matches(".*\\b(hi|hello|hey|greetings)\\b.*")) return "Hello! How can I help you?";
        // direct match or contains match
        for (String key : kb.keySet()) {
            if (n.contains(key)) return kb.get(key);
        }
        // fallback
        return "Sorry, I don't know the answer. You can teach me: teach:your question|the answer";
    }

    static String normalise(String s) {
        s = s.toLowerCase();
        s = s.replaceAll("[^a-z0-9\\s]", " "); // remove punctuation
        s = s.replaceAll("\\s+", " ").trim();
        return s;
    }
}
