import java.util.ArrayList;
import java.util.List;

public class DesignPatternsDemo {
    // 1. Singleton
    static final class AppConfig {
        private static final AppConfig INSTANCE = new AppConfig();
        private AppConfig() {}
        public static AppConfig getInstance() { return INSTANCE; }
        public String env() { return "production"; }
    }

    // 2. Builder
    static final class User {
        private final String name;
        private final String role;
        private final int level;

        private User(Builder b) {
            this.name = b.name;
            this.role = b.role;
            this.level = b.level;
        }

        static class Builder {
            private String name = "Guest";
            private String role = "Viewer";
            private int level = 1;

            Builder name(String name) { this.name = name; return this; }
            Builder role(String role) { this.role = role; return this; }
            Builder level(int level) { this.level = level; return this; }
            User build() { return new User(this); }
        }

        @Override
        public String toString() {
            return name + " (" + role + ", lvl " + level + ")";
        }
    }

    // 3. Observer
    interface Listener { void onEvent(String event); }

    static class EventBus {
        private final List<Listener> listeners = new ArrayList<>();
        void subscribe(Listener l) { listeners.add(l); }
        void publish(String event) {
            for (Listener l : listeners) l.onEvent(event);
        }
    }

    public static void main(String[] args) {
        System.out.println("Singleton env: " + AppConfig.getInstance().env());
        User user = new User.Builder().name("Alex").role("Developer").level(5).build();
        System.out.println("Builder user: " + user);

        EventBus bus = new EventBus();
        bus.subscribe(msg -> System.out.println("Listener 1 received: " + msg));
        bus.subscribe(msg -> System.out.println("Listener 2 received: " + msg));
        bus.publish("Build completed");
    }
}
