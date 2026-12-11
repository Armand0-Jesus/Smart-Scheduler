import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CSVReader {
    public static Map<String, List<Section>> read(String file) throws IOException {
        // Agrupa las secciones por curso y conserva el orden de aparición de los cursos en el CSV
        Map<String, List<Section>> courses = new LinkedHashMap<>();

        try (BufferedReader reader = Files.newBufferedReader(Path.of(file))) {
            reader.readLine(); 
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                // Conserva los campos vacíos al final para verificar el número de columnas
                String[] fields = line.split(",", -1);

                if (fields.length != 5) {
                    throw new IOException("Fila invalida: " + line);
                }

                Section section = new Section(fields[0].trim(), fields[1].trim(), fields[2].trim(), fields[3].trim(), fields[4].trim());
                courses.computeIfAbsent(section.course, key -> new ArrayList<>()).add(section);
            }
        }

        return courses;
    }
}
