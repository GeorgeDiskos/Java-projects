import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HabitManager {
    private final List<Habit> habits = new ArrayList<>();
    private HabitStorage storage;

    public void attachStorage(HabitStorage storage) {
        this.storage = storage;
        List<Habit> loaded = storage.load();
        habits.clear();
        habits.addAll(loaded);
        sortInternal();
    }

    public List<Habit> getHabits() {
        return Collections.unmodifiableList(habits);
    }

    public boolean addHabit(Habit habit) {
        if (habit == null) return false;
        if (isDuplicate(habit)) return false;
        habits.add(habit);
        sortInternal();
        persist();
        return true;
    }

    public boolean updateHabit(int index, Habit updated) {
        if (index < 0 || index >= habits.size()) return false;
        if (updated == null) return false;
        // Prevent duplicates: allow same index to be replaced even if equals to itself
        for (int i = 0; i < habits.size(); i++) {
            if (i == index) continue;
            if (habits.get(i).equals(updated)) {
                return false;
            }
        }
        habits.set(index, updated);
        sortInternal();
        persist();
        return true;
    }

    public boolean removeHabit(int index) {
        if (index < 0 || index >= habits.size()) return false;
        habits.remove(index);
        persist();
        return true;
    }

    private boolean isDuplicate(Habit candidate) {
        for (Habit h : habits) {
            if (h.equals(candidate)) {
                return true;
            }
        }
        return false;
    }

    private void sortInternal() {
        habits.sort((a, b) -> {
            int cmp = Integer.compare(a.getDayOfWeek(), b.getDayOfWeek());
            if (cmp != 0) return cmp;
            // Fallback: by title
            return a.getTitle().compareToIgnoreCase(b.getTitle());
        });
    }

    private void persist() {
        if (storage == null) return;
        try {
            storage.save(habits);
        } catch (IOException ignored) {
        }
    }
}

