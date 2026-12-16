package pr3.statics;

import java.util.Date;

public class Task4DateArray {
    public static void main(String[] args) {
        Date[] dates = new Date[10];
        System.out.println(
                "Первый элемент после создания массива: " + dates[0]
        );

        // dates[0].toString() вызовет NullPointerException, пока элемент равен null.
        dates[0] = new Date(0L);
        System.out.println("После инициализации: " + dates[0]);
    }
}
