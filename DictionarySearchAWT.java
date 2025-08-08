import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;

public class DictionarySearchAWT extends Frame implements ActionListener {

    TextField inputField;
    Label resultLabel;
    Button searchButton;
    String[] dictionary;

    public DictionarySearchAWT() {
        // Load dictionary with words from A-Z
        dictionary = generateDictionary();
        Arrays.sort(dictionary); // Ensure it's sorted

        // AWT GUI
        setTitle("Dictionary Search (Binary Search)");
        setSize(600, 200);
        setLayout(new FlowLayout());
        setLocationRelativeTo(null);

        Label instruction = new Label("Enter a word to search:");
        add(instruction);

        inputField = new TextField(40);
        add(inputField);

        searchButton = new Button("Search");
        searchButton.addActionListener(this);
        add(searchButton);

        resultLabel = new Label("");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(resultLabel);

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String word = inputField.getText().toLowerCase().trim();
        if (word.isEmpty()) {
            resultLabel.setText("Please enter a word.");
            return;
        }

        boolean found = binarySearch(dictionary, word);
        if (found) {
            resultLabel.setText("✅ Word '" + word + "' found in dictionary.");
        } else {
            resultLabel.setText("❌ Word '" + word + "' NOT found.");
        }
    }

    public boolean binarySearch(String[] words, String key) {
        int low = 0, high = words.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = words[mid].compareTo(key);
            if (cmp == 0) return true;
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }

    // Generate 500 words, alphabetically distributed A-Z
    private String[] generateDictionary() {
        String[] baseWords = {
            // A
            "apple", "anchor", "angle", "apron", "amazing", "area", "alpine", "adventure", "analyze", "abandon",
            // B
            "banana", "base", "ball", "bake", "bank", "bar", "beam", "bliss", "bored", "bottle",
            // C
            "cat", "cake", "call", "cab", "card", "care", "calm", "clash", "crash", "climb",
            // D
            "dog", "dance", "desk", "dark", "deal", "dawn", "dare", "duck", "draft", "deep",
            // E
            "eagle", "earth", "edge", "enough", "equal", "escape", "elbow", "emerge", "enter", "enemy",
            // F
            "fish", "face", "farm", "fast", "fault", "fall", "fame", "freight", "flame", "family",
            // G
            "goat", "game", "gear", "gift", "grape", "grow", "glow", "grip", "gloom", "glist",
            // H
            "hat", "hail", "hand", "hope", "heat", "harm", "hurt", "hatch", "high", "hug",
            // I
            "ice", "icon", "idea", "impact", "inch", "index", "iron", "income", "inquire", "interest",
            // J
            "jacket", "jam", "jewel", "join", "job", "joke", "jog", "jail", "jazz", "joy",
            // K
            "kite", "keen", "kick", "king", "kind", "key", "knight", "kettle", "kick", "knot",
            // L
            "lion", "lake", "lamp", "land", "lunch", "love", "leave", "luck", "lore", "long",
            // M
            "man", "mountain", "map", "music", "mail", "mat", "mood", "maple", "mop", "meet",
            // N
            "no", "neck", "news", "nest", "navy", "never", "nature", "normal", "nail", "name",
            // O
            "oak", "object", "ocean", "open", "octopus", "order", "olive", "obstacle", "offer", "office",
            // P
            "parrot", "pack", "paper", "past", "pair", "palm", "path", "plate", "pants", "present",
            // Q
            "queen", "quake", "qualify", "quality", "quarter", "question", "quick", "quiet", "quit", "quote",
            // R
            "rabbit", "reach", "raise", "race", "real", "run", "ramp", "rider", "roof", "route",
            // S
            "snake", "safe", "salt", "same", "sand", "save", "seat", "sail", "sun", "sport",
            // T
            "tiger", "take", "tail", "tall", "task", "tab", "tap", "tower", "turn", "tide",
            // U
            "unite", "urge", "use", "under", "ultimate", "unit", "unfold", "unknown", "unique", "urgent",
            // V
            "vase", "vocal", "vulture", "volcano", "venture", "vow", "vocal", "valid", "vote", "view",
            // W
            "water", "wolf", "wish", "walk", "wall", "work", "week", "wonder", "win", "weary",
            // X
            "xenon", "x-ray", "xylophone", "xerox", "xenophobia", "xenial", "xylitis", "xenopus", "xyloids", "xenon",
            // Y
            "yellow", "yarn", "year", "yes", "yoga", "yolk", "yesterday", "yacht", "young", "yarn",
            // Z
            "zebra", "zoom", "zero", "zeal", "zombie", "zinc", "zone", "zenith", "zipper", "zephyr"
        };

        // Repeat baseWords to reach 500
        String[] allWords = new String[500];
        for (int i = 0; i < 500; i++) {
            allWords[i] = baseWords[i % baseWords.length];
        }

        return allWords;
    }

    public static void main(String[] args) {
        new DictionarySearchAWT();
    }
}
