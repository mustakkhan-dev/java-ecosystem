public class OopsDemo {
    abstract static class Animal {
        private final String name;

        Animal(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public abstract String speak();
    }

    static class Dog extends Animal {
        Dog(String name) {
            super(name);
        }

        @Override
        public String speak() {
            return "Woof!";
        }
    }

    static class Cat extends Animal {
        Cat(String name) {
            super(name);
        }

        @Override
        public String speak() {
            return "Meow!";
        }
    }

    public static void main(String[] args) {
        Animal[] animals = {new Dog("Buddy"), new Cat("Whiskers")};
        for (Animal animal : animals) {
            System.out.println(animal.getName() + " says " + animal.speak());
        }
    }
}
