package pr3.statics;

public class Task3StaticRules {
    private final Circle circle = new Circle(2);

    public void method1() {
        method2();
        System.out.printf("Площадь: %.3f%n", circle.getArea());
    }

    public static void method2() {
        System.out.println("Статический метод доступен из метода объекта");
    }

    public static void main(String[] args) {
        new Task3StaticRules().method1();

        // Из static нельзя вызвать method1() без экземпляра и обратиться к circle напрямую.
    }
}
