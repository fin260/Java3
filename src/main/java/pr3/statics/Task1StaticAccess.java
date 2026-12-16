package pr3.statics;

/** Правильные варианты: 1, 2, 3, 4, 6, 8. */
public class Task1StaticAccess {
    static class F {
        int i = 10;
        static String s = "Общая строка";

        void imethod() {
            System.out.println("Метод экземпляра");
        }

        static void smethod() {
            System.out.println("Статический метод");
        }
    }

    public static void main(String[] args) {
        F f = new F();

        System.out.println("1: " + f.i);
        System.out.println("2: " + f.s);
        f.imethod();
        f.smethod();

        // F.i и F.imethod() не компилируются: они нестатические.
        System.out.println("6: " + F.s);
        F.smethod();
    }
}
