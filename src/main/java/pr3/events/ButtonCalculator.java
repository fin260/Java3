package pr3.events;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class ButtonCalculator extends JFrame {
 private final JTextField display=new JTextField("0");
 private double left=0;private String operation=null;private boolean replace=true;
 public ButtonCalculator(){super("Simple Calculator");setDefaultCloseOperation(EXIT_ON_CLOSE);
  display.setEditable(false);display.setHorizontalAlignment(SwingConstants.RIGHT);
  display.setFont(new Font("SansSerif",Font.BOLD,25));add(display,BorderLayout.NORTH);
  JPanel keys=new JPanel(new GridLayout(4,4,5,5));
  for(String key:new String[]{"7","8","9","/","4","5","6","*","1","2","3","-","0",".","=","+"}){
   JButton b=new JButton(key);b.setFont(new Font("SansSerif",Font.PLAIN,19));
   b.addActionListener(e->press(key));keys.add(b);}
  add(keys,BorderLayout.CENTER);JButton clear=new JButton("C — Очистить");clear.addActionListener(e->reset());
  add(clear,BorderLayout.SOUTH);setSize(350,350);setLocationRelativeTo(null);}
 private void reset(){left=0;operation=null;replace=true;display.setText("0");}
 private void press(String key){try{
  if("0123456789.".contains(key)){
   if(".".equals(key) && !replace && display.getText().contains("."))return;
   display.setText(replace?(key.equals(".")?"0.":key):display.getText()+key);replace=false;return;}
  if(key.equals("=")){if(operation==null)return;
   double v=OperationsCalculator.calculate(left,Double.parseDouble(display.getText()),operation);
   display.setText(format(v));operation=null;replace=true;return;}
  if(operation!=null&&!replace){left=OperationsCalculator.calculate(left,Double.parseDouble(display.getText()),operation);
   display.setText(format(left));}else left=Double.parseDouble(display.getText());
  operation=key;replace=true;
 }catch(ArithmeticException|NumberFormatException ex){JOptionPane.showMessageDialog(this,"Ошибка: "+ex.getMessage());reset();}}
 private String format(double v){return v==(long)v?Long.toString((long)v):Double.toString(v);}
 public static void main(String[] args){SwingUtilities.invokeLater(()->new ButtonCalculator().setVisible(true));}
}
