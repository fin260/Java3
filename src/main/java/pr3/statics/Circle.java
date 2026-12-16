package pr3.statics;

/** Круг: собственный радиус каждого экземпляра и общий счётчик экземпляров. */
public class Circle {
    public static final double PI = Math.PI;

    private static int numberOfObjects;
    private double radius;

    public Circle() {
        this(1.0);
    }

    public Circle(double radius) {
        setRadius(radius);
        numberOfObjects++;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (!Double.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException(
                    "Радиус должен быть конечным и неотрицательным"
            );
        }

        this.radius = radius;
    }

    public double getArea() {
        return PI * radius * radius;
    }

    public static int getNumberOfObjects() {
        return numberOfObjects;
    }
}
