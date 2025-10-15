import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HabitStorage {
    private final File file;

    public HabitStorage(File file) {
        this.file = file;
    }

    public List<Habit> load() {
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = in.readObject();
            if (obj instanceof List) {
                @SuppressWarnings("unchecked")
                List<Habit> list = (List<Habit>) obj;
                return new ArrayList<>(list);
            }
        } catch (Exception ignored) {
        }
        return new ArrayList<>();
    }

    public void save(List<Habit> habits) throws IOException {
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) parent.mkdirs();
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(new ArrayList<>(habits));
        }
    }
}

