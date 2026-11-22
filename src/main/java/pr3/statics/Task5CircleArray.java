package pr3.statics;
import java.util.Random;
public class Task5CircleArray {
 public static void main(String[] args){Random random=new Random(42);Circle[] circles=new Circle[10];
  for(int i=0;i<circles.length;i++)circles[i]=new Circle(1+random.nextDouble()*99);
  Circle largest=circles[0];double sum=0;
  for(int i=0;i<circles.length;i++){Circle c=circles[i];sum+=c.getArea();
   System.out.printf("Круг %2d: радиус = %7.2f, площадь = %10.2f%n",i+1,c.getRadius(),c.getArea());
   if(c.getArea()>largest.getArea())largest=c;}
  System.out.printf("Наибольшая площадь: %.2f (радиус %.2f)%nСуммарная площадь: %.2f%n",
   largest.getArea(),largest.getRadius(),sum);
  System.out.println("Создано объектов Circle: "+Circle.getNumberOfObjects());
 }
}
