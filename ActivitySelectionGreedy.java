import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ActivitySelectionGreedy {
    record Activity(String name, int start, int end) {}

    static List<Activity> selectMaxActivities(Activity[] activities) {
        Arrays.sort(activities, Comparator.comparingInt(Activity::end));
        List<Activity> chosen = new ArrayList<>();
        int lastEnd = Integer.MIN_VALUE;
        for (Activity a : activities) {
            if (a.start() >= lastEnd) {
                chosen.add(a);
                lastEnd = a.end();
            }
        }
        return chosen;
    }

    public static void main(String[] args) {
        Activity[] activities = {
                new Activity("A1", 1, 2),
                new Activity("A2", 3, 4),
                new Activity("A3", 0, 6),
                new Activity("A4", 5, 7),
                new Activity("A5", 8, 9),
                new Activity("A6", 5, 9)
        };
        System.out.println("Selected activities: " + selectMaxActivities(activities));
    }
}
