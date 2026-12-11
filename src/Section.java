public class Section {
    final String course, id, days, start, end;

    public Section(String course, String id, String days, String start, String end) {
        this.course = course;
        this.id = id;
        this.days = days;
        this.start = start;
        this.end = end;
    }

    public boolean conflictsWith(Section other) {
        // Basta comparar las horas en el primer día compartido porque cada sección usa el mismo intervalo todos sus días
        for (char day : days.toCharArray()) {
            if (other.days.indexOf(day) >= 0) {
                // En formato HH:MM, el orden de las cadenas coincide con el orden cronológico
                // Las comparaciones estrictas permiten que una clase empiece cuando termina otra
                return start.compareTo(other.end) < 0 && other.start.compareTo(end) < 0;
            }
        }
        
        return false;
    }

    @Override
    public String toString() {
        return String.format("%-17s %-5s %s-%s", course + "-" + id, days, start, end);
    }
}
