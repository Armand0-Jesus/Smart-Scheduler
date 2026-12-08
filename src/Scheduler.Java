import java.util.*;

public class Scheduler {
    private final List<List<Section>> courses;
    private final List<Section> schedule = new ArrayList<>();
    private final List<List<Section>> results = new ArrayList<>();
    private long solutions, attempts, prunes;

    public Scheduler(Map<String, List<Section>> courses) {
        this.courses = new ArrayList<>(courses.values());
    }

    public void solve() {
        solutions = attempts = prunes = 0;
        results.clear();
        schedule.clear();
        backtrack(0);
    }

    private boolean promising(Section candidate) {
        for (Section selected : schedule) {
            if (candidate.conflictsWith(selected)) {
                return false;
            }
        }

        return true;
    }

    private void backtrack(int index) {
        if (index == courses.size()) {
            solutions++;

            if (results.size() < 5) {
                results.add(new ArrayList<>(schedule));
            }

            return;
        }

        for (Section section : courses.get(index)) {
            attempts++;
            
            if (!promising(section)) {
                prunes++;
                continue;
            }

            schedule.add(section);
            backtrack(index + 1);
            schedule.remove(schedule.size() - 1); 
        }
    }

    public long getSolutions() { return solutions; }
    public long getAttempts() { return attempts; }
    public long getPrunes() { return prunes; }
    public List<List<Section>> getResults() { return results; }
}
