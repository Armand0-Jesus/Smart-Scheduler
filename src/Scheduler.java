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

    // El índice indica el próximo curso. El horario parcial tiene una sección por cada curso anterior
    private void backtrack(int index) {
        if (index == courses.size()) {
            // El horario está completo y se cuenta aunque ya se hayan guardado cinco
            solutions++;

            if (results.size() < 5) {
                // Guarda una copia porque el horario parcial cambia al retroceder
                results.add(new ArrayList<>(schedule));
            }

            return;
        }

        for (Section section : courses.get(index)) {
            // Cada sección candidata cuenta como intento, aunque luego se descarte
            attempts++;
            
            // Si hay conflicto, se poda la rama antes de explorar el siguiente curso
            if (!promising(section)) {
                prunes++;
                continue;
            }

            schedule.add(section);
            backtrack(index + 1);
            // Deshace la última elección para probar otra sección del mismo curso
            schedule.remove(schedule.size() - 1); 
        }
    }

    public long getSolutions() { return solutions; }
    public long getAttempts() { return attempts; }
    public long getPrunes() { return prunes; }
    public List<List<Section>> getResults() { return results; }
}
