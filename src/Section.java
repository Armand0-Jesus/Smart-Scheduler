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
        for (char day : days.toCharArray()) {
            if (other.days.indexOf(day) >= 0) {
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
