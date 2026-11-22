package pr3.statics;
import java.util.Random;
public class Task6StopWatch {
 public static void main(String[] args){int[] a=new int[100_000];Random random=new Random(2026);
  for(int i=0;i<a.length;i++)a[i]=random.nextInt(1_000_000);
  StopWatch sw=new StopWatch();sw.start();selectionSort(a);sw.stop();
  System.out.printf("Сортировка выбором 100000 элементов: %d мс%n",sw.getElapsedTime());
  System.out.println("Первые пять значений: "+java.util.Arrays.toString(java.util.Arrays.copyOf(a,5)));
 }
 public static void selectionSort(int[] a){for(int i=0;i<a.length-1;i++){
  int min=i;for(int j=i+1;j<a.length;j++)if(a[j]<a[min])min=j;
  int t=a[i];a[i]=a[min];a[min]=t;}}
}
