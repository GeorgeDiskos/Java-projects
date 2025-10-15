import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame {
    private final HabitManager habitManager;
    private final DefaultListModel<Habit> listModel;
    private final JList<Habit> habitList;
    private final JButton newButton;

    public MainFrame(HabitManager manager) {
        super("Habit Tracker");
        this.habitManager = manager;
        this.listModel = new DefaultListModel<>();
        this.habitList = new JList<>(listModel);
        this.newButton = new JButton("Νέα συνήθεια");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(600, 400));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.add(newButton);
        root.add(topBar, BorderLayout.NORTH);

        habitList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        habitList.setCellRenderer(new DefaultListCellRenderer());

        JScrollPane scrollPane = new JScrollPane(habitList);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(scrollPane);
        root.add(centerPanel, BorderLayout.CENTER);

        setContentPane(root);

        newButton.addActionListener(e -> onNewHabit());

        habitList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = habitList.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        onViewHabit(index);
                    }
                }
            }
        });

        refreshList();
    }

    private void refreshList() {
        listModel.clear();
        if (habitManager.getHabits().isEmpty()) {
            // show empty state using a placeholder cell
            // We'll keep list empty and show a label overlay
            habitList.setVisible(false);
            JLabel empty = new JLabel("Δεν υπάρχουν ακόμα καταχωρήσεις", SwingConstants.CENTER);
            getContentPane().add(empty, BorderLayout.CENTER);
            revalidate();
            repaint();
        } else {
            // remove potential empty label by resetting content pane
            getContentPane().removeAll();
            JPanel root = new JPanel(new BorderLayout());
            JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            topBar.add(newButton);
            root.add(topBar, BorderLayout.NORTH);
            habitList.setVisible(true);
            for (Habit h : habitManager.getHabits()) listModel.addElement(h);
            JScrollPane scroll = new JScrollPane(habitList);
            JPanel centerPanel = new JPanel(new GridBagLayout());
            centerPanel.add(scroll);
            root.add(centerPanel, BorderLayout.CENTER);
            setContentPane(root);
            revalidate();
            repaint();
        }
    }

    private void onNewHabit() {
        HabitFormDialog dialog = new HabitFormDialog(this, null);
        Habit result = dialog.showDialog();
        if (result != null) {
            boolean ok = habitManager.addHabit(result);
            if (!ok) {
                JOptionPane.showMessageDialog(this, "Υπάρχει ήδη ίδια συνήθεια (τίτλος/μέρα/ώρα)", "Διπλότυπο", JOptionPane.WARNING_MESSAGE);
            }
            refreshList();
        }
    }

    private void onViewHabit(int index) {
        Habit h = habitManager.getHabits().get(index);
        HabitDetailDialog dialog = new HabitDetailDialog(this, h);
        HabitDetailDialog.Result action = dialog.showDialog();
        if (action == HabitDetailDialog.Result.EDIT) {
            onEditHabit(index);
        } else if (action == HabitDetailDialog.Result.DELETE) {
            onDeleteHabit(index);
        }
    }

    private void onEditHabit(int index) {
        Habit existing = habitManager.getHabits().get(index);
        HabitFormDialog dialog = new HabitFormDialog(this, existing);
        Habit updated = dialog.showDialog();
        if (updated != null) {
            boolean ok = habitManager.updateHabit(index, updated);
            if (!ok) {
                JOptionPane.showMessageDialog(this, "Δεν επιτρέπεται διπλότυπο.", "Σφάλμα", JOptionPane.WARNING_MESSAGE);
            }
            refreshList();
        }
    }

    private void onDeleteHabit(int index) {
        int confirm = JOptionPane.showConfirmDialog(this, "Διαγραφή συνήθειας;", "Επιβεβαίωση", JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.OK_OPTION) {
            habitManager.removeHabit(index);
            refreshList();
        }
    }
}

