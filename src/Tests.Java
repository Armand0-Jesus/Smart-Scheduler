import java.io.IOException;
import java.util.*;

public class Tests {
    public static void main(String[] args) throws IOException {
        test("Datos base", "smart_scheduler_ejemplo.csv", 52, 177, 67);
        test("Sin solucion", "smart_scheduler_sin_solucion.csv", 0, 2, 1);
        test("Intervalos consecutivos", "intervalos_consecutivos.csv", 1, 2, 0);
        test("Dias distintos", "dias_distintos.csv", 1, 2, 0);
        test("Solapamiento parcial", "solapamiento_parcial.csv", 0, 2, 1);
        System.out.println("5 de 5 pruebas aprobadas.");
    }

    private static void test(String name, String file, long expected, long attempts, long prunes) throws IOException {
        Map<String, List<Section>> courses = CSVReader.read("data/" + file);
        Scheduler scheduler = new Scheduler(courses);
        scheduler.solve();

        check(scheduler.getSolutions() == expected, name + ": total de soluciones");
        check(scheduler.getAttempts() == attempts, name + ": intentos");
        check(scheduler.getPrunes() == prunes, name + ": podas");
        check(scheduler.getResults().size() == Math.min(5, expected), name + ": cantidad mostrada");
        Set<List<Section>> unique = new HashSet<>();

        for (List<Section> schedule : scheduler.getResults()) {
            check(unique.add(schedule), name + ": horario repetido");
            check(schedule.size() == courses.size(), name + ": cantidad de cursos");
            Set<String> selected = new HashSet<>();
            boolean[][] occupied = new boolean[5][1440];

            for (Section section : schedule) {
                check(selected.add(section.course), name + ": curso repetido");
                check(courses.get(section.course).contains(section), name + ": seccion desconocida");

                for (char day : section.days.toCharArray()) {
                    int d = "LMWJV".indexOf(day);

                    for (int minute = minutes(section.start); minute < minutes(section.end); minute++) {
                        check(!occupied[d][minute], name + ": conflicto de horario");
                        occupied[d][minute] = true;
                    }
                }
            }
        }

        System.out.printf("[OK] %s: %d soluciones, %d intentos, %d podas%n", name, scheduler.getSolutions(), scheduler.getAttempts(), scheduler.getPrunes());
    }

    private static int minutes(String time) {
        return Integer.parseInt(time.substring(0, 2)) * 60 + Integer.parseInt(time.substring(3));
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
