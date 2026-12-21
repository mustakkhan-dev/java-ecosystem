import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamsLambdaDemo {
    record Student(String name, String track, int score) {}

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("Aarav", "DSA", 92),
                new Student("Diya", "Java", 88),
                new Student("Kabir", "DSA", 79),
                new Student("Meera", "Java", 95),
                new Student("Rohan", "DAA", 85)
        );

        List<String> topNames = students.stream()
                .filter(s -> s.score() >= 85)
                .sorted(Comparator.comparingInt(Student::score).reversed())
                .map(Student::name)
                .toList();
        System.out.println("Top scorers (>=85): " + topNames);

        int total = students.stream().mapToInt(Student::score).sum();
        System.out.printf("Average score: %.2f%n", (double) total / students.size());

        Map<String, List<String>> byTrack = students.stream()
                .collect(Collectors.groupingBy(Student::track,
                        Collectors.mapping(Student::name, Collectors.toList())));
        System.out.println("Grouped by track: " + byTrack);
    }
}
