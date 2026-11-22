package pr3.events;
import java.awt.*;
import javax.swing.*;
public class OperationsCalculator {
 public static double calculate(double a,double b,String op){return switch(op){
  case "+"->a+b;case "-"->a-b;case "*"->a*b;case "/"->{if(b==0)throw new ArithmeticException("Деление на ноль");yield a/b;}
  default->throw new IllegalArgumentException("Неизвестная операция");};}
 public static void main(String[] args){SwingUtilities.invokeLater(()->{
  JFrame f=new JFrame("Калькулятор двух чисел");f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  JTextField a=new JTextField(12),b=new JTextField(12);JPanel form=new JPanel(new GridLayout(2,2,8,8));
  form.add(new JLabel("Первое число"));form.add(a);form.add(new JLabel("Второе число"));form.add(b);
  JPanel buttons=new JPanel(new GridLayout(1,4,8,8));for(String op:new String[]{"+","-","*","/"}){
   JButton btn=new JButton(op);buttons.add(btn);btn.addActionListener(e->{try{
    double result=calculate(Double.parseDouble(a.getText().trim().replace(',','.')),
      Double.parseDouble(b.getText().trim().replace(',','.')),op);
    JOptionPane.showMessageDialog(f,"Результат = "+result,"Вычисление",JOptionPane.INFORMATION_MESSAGE);
   }catch(NumberFormatException ex){JOptionPane.showMessageDialog(f,"Введите два корректных числа","Ошибка",JOptionPane.ERROR_MESSAGE);
   }catch(ArithmeticException ex){JOptionPane.showMessageDialog(f,ex.getMessage(),"Ошибка",JOptionPane.ERROR_MESSAGE);}});}
  f.add(form,BorderLayout.CENTER);f.add(buttons,BorderLayout.SOUTH);f.setSize(410,190);f.setLocationRelativeTo(null);f.setVisible(true);
 });}
}
