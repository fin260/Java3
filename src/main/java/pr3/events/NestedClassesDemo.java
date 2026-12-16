package pr3.events;

public class NestedClassesDemo {
    private final String message = "Поле внешнего объекта";

    public static class StaticNested {
        public String show() {
            return "Статический вложенный класс";
        }
    }

    public class Inner {
        public String show() {
            return message;
        }
    }

    public void localExample() {
        final int value = 15;

        class Local {
            int doubleValue() {
                return value * 2;
            }
        }

        System.out.println("Локальный класс: " + new Local().doubleValue());
    }

    public static void main(String[] args) {
        NestedClassesDemo outer = new NestedClassesDemo();
        System.out.println(new StaticNested().show());
        System.out.println(outer.new Inner().show());
        outer.localExample();

        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("Анонимный класс Runnable");
            }
        };

        r.run();
    }
}
