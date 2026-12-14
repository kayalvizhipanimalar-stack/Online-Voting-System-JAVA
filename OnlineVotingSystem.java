import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;

public class OnlineVotingSystem extends JFrame {
    private final String[] candidates = {"Candidate A", "Candidate B", "Candidate C"};
    private final int[] votes = new int[candidates.length];
    private final Set<String> votedIds = new HashSet<>(); // IDs that already voted

    private final JTextField idField = new JTextField(15);
    private final JRadioButton[] options = new JRadioButton[candidates.length];
    private final ButtonGroup group = new ButtonGroup();

    public OnlineVotingSystem() {
        setTitle("Online Voting System");
        setSize(420, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel top = new JPanel();
        top.add(new JLabel("Voter ID:"));
        top.add(idField);

        JPanel middle = new JPanel(new GridLayout(candidates.length, 1));
        middle.setBorder(BorderFactory.createTitledBorder("Choose a candidate"));
        for (int i = 0; i < candidates.length; i++) {
            options[i] = new JRadioButton(candidates[i]);
            group.add(options[i]);
            middle.add(options[i]);
        }

        JPanel bottom = new JPanel();
        JButton vote = new JButton("Vote");
        JButton result = new JButton("Show Results");
        bottom.add(vote);
        bottom.add(result);

        add(top, BorderLayout.NORTH);
        add(middle, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        vote.addActionListener(e -> castVote());
        result.addActionListener(e -> showResults());
    }

    private void castVote() {
        String id = idField.getText().trim().toUpperCase();
        if (id.isEmpty()) {
            show("Please enter your Voter ID");
            return;
        }
        if (votedIds.contains(id)) {
            show("You have already voted!");
            return;
        }
        for (int i = 0; i < options.length; i++) {
            if (options[i].isSelected()) {
                votes[i]++;
                votedIds.add(id);
                idField.setText("");
                group.clearSelection();
                show("Your vote has been recorded");
                return;
            }
        }
        show("Please select a candidate");
    }

    private void showResults() {
        StringBuilder text = new StringBuilder("Results\n\n");
        for (int i = 0; i < candidates.length; i++) {
            text.append(candidates[i]).append(": ").append(votes[i]).append(" votes\n");
        }
        text.append("\nTotal votes: ").append(votedIds.size());
        show(text.toString());
    }

    private void show(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OnlineVotingSystem().setVisible(true));
    }
}