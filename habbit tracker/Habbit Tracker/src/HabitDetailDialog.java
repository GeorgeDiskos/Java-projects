import javax.swing.*;
import java.awt.*;

public class HabitDetailDialog extends JDialog {
    public enum Result { CLOSE, EDIT, DELETE }

    private Result result = Result.CLOSE;

    public HabitDetailDialog(Window owner, Habit habit) {
        super(owner, "Προβολή συνήθειας", ModalityType.APPLICATION_MODAL);
        setMinimumSize(new Dimension(380, 260));
        setLocationRelativeTo(owner);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0;

        panel.add(new JLabel("Τίτλος:"), c);
        c.gridx = 1;
        panel.add(new JLabel(habit.getTitle()), c);

        c.gridy++; c.gridx = 0;
        panel.add(new JLabel("Μέρα:"), c);
        c.gridx = 1;
        panel.add(new JLabel(habit.getDayText() + " (" + habit.getDayOfWeek() + ")"), c);

        c.gridy++; c.gridx = 0;
        panel.add(new JLabel("Ώρα:"), c);
        c.gridx = 1;
        panel.add(new JLabel(habit.getTimeText()), c);

        c.gridy++; c.gridx = 0;
        panel.add(new JLabel("Σημειώσεις:"), c);
        c.gridx = 1;
        JTextArea notes = new JTextArea(habit.getNotes());
        notes.setEditable(false);
        notes.setLineWrap(true);
        notes.setWrapStyleWord(true);
        JScrollPane notesScroll = new JScrollPane(notes);
        notesScroll.setPreferredSize(new Dimension(220, 100));
        panel.add(notesScroll, c);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton edit = new JButton("Επεξεργασία");
        JButton del = new JButton("Διαγραφή");
        JButton close = new JButton("Κλείσιμο");
        buttons.add(edit);
        buttons.add(del);
        buttons.add(close);

        edit.addActionListener(e -> { result = Result.EDIT; dispose(); });
        del.addActionListener(e -> { result = Result.DELETE; dispose(); });
        close.addActionListener(e -> { result = Result.CLOSE; dispose(); });

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panel, BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);
        pack();
    }

    public Result showDialog() {
        setVisible(true);
        return result;
    }
}

