import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {

    private SortedList list = new SortedList();
    private JTextField inputField = new JTextField(15);
    private JTextField searchField = new JTextField(15);
    private JTextArea display = new JTextArea(15, 40);

    public SortedListGUI() {
        super("Sorted List (Binary Search)");
        setLayout(new BorderLayout());

        display.setEditable(false);

        // TOP: ADD ITEMS
        JPanel top = new JPanel();
        top.add(new JLabel("Add:"));
        top.add(inputField);
        JButton addBtn = new JButton("Add");
        top.add(addBtn);

        // MIDDLE: SEARCH
        JPanel mid = new JPanel();
        mid.add(new JLabel("Search:"));
        mid.add(searchField);
        JButton searchBtn = new JButton("Search");
        mid.add(searchBtn);

        // BOTTOM: QUIT BUTTON ONLY
        JPanel bottom = new JPanel();
        JButton quitBtn = new JButton("Quit");
        bottom.add(quitBtn);

        // ADD COMPONENTS IN PROPER ORDER
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(display), BorderLayout.CENTER);

        // Create a container for BOTH mid + bottom
        JPanel lowerPanel = new JPanel();
        lowerPanel.setLayout(new GridLayout(2, 1)); // 2 rows
        lowerPanel.add(mid);
        lowerPanel.add(bottom);

        add(lowerPanel, BorderLayout.SOUTH);

        // LISTENERS
        addBtn.addActionListener(e -> addItem());
        searchBtn.addActionListener(e -> searchItem());
        quitBtn.addActionListener(e -> System.exit(0));

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addItem() {
        String s = inputField.getText().trim();
        if (s.isEmpty()) return;

        list.add(s);
        display.append("Added: " + s + "\n");
        display.append("List: " + list + "\n\n");
        inputField.setText("");
    }

    private void searchItem() {
        String s = searchField.getText().trim();
        if (s.isEmpty()) return;

        int result = list.search(s);

        if (result >= 0) {
            display.append("FOUND '" + s + "' at index: " + result + "\n\n");
        } else {
            int insertPos = -(result + 1);
            display.append("NOT found. '" + s + "' would be at index: " + insertPos + "\n\n");
        }
    }

    public static void main(String[] args) {
        new SortedListGUI();
    }
}
