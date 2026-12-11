import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n====SMART SCHEDULER====\n1. Correr con datos base y generar horarios\n2. Correr caso sin solucion\n3. Correr las pruebas\n0. Salir");
                System.out.print("Opcion: ");

                if (!scanner.hasNextLine()) {
                    return;
                }

                String option = scanner.nextLine().trim();

                try {
                    switch (option) {
                        case "1" -> run("data/smart_scheduler_ejemplo.csv");
                        case "2" -> run("data/smart_scheduler_sin_solucion.csv");
                        case "3" -> Tests.main(new String[0]);
                        case "0" -> { return; }
                        default -> System.out.println("Opcion invalida.");
                    }
                } catch (IOException e) {
                    System.out.println("Error al leer los datos: " + e.getMessage());
                }
            }
        }
    }

    private static void run(String file) throws IOException {
        Map<String, List<Section>> courses = CSVReader.read(file);
        int sections = 0;

        for (List<Section> group : courses.values()) {
            sections += group.size();
        }

        Scheduler scheduler = new Scheduler(courses);
        scheduler.solve();
        System.out.println("\nDatos: " + courses.size() + " cursos, " + sections + " secciones");
        System.out.println("Horarios validos: " + scheduler.getSolutions());

        if (scheduler.getSolutions() == 0) {
            System.out.println("No existe un horario valido.");
        }

        // El total ya incluye todos los horarios válidos. Aquí se muestran hasta cinco
        int number = 1;

        for (List<Section> schedule : scheduler.getResults()) {
            System.out.println("\nHorario " + number++ + ":");

            for (Section section : schedule) {
                System.out.println("  " + section);
            }
        }

        System.out.println("\nOpciones intentadas: " + scheduler.getAttempts());
        System.out.println("Podas por conflicto: " + scheduler.getPrunes());
    }
}
