package pr3.events;
import java.awt.*;
import javax.swing.*;
public class CountryChooser {
 public static void main(String[] args){SwingUtilities.invokeLater(()->{
  JFrame f=new JFrame("Hello Swing — страны");f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  JComboBox<String> countries=new JComboBox<>(new String[]{"Australia","China","England","Russia"});
  JTextArea details=new JTextArea(5,35);details.setEditable(false);details.setLineWrap(true);details.setWrapStyleWord(true);
  countries.addActionListener(e->{String value=(String)countries.getSelectedItem();
   details.setText(switch(value){case "Australia"->"Австралия — государство и континент в Южном полушарии. Столица: Канберра.";
   case "China"->"Китай — государство в Восточной Азии. Столица: Пекин.";
   case "England"->"Англия — часть Соединённого Королевства. Главный город: Лондон.";
   default->"Россия — государство в Европе и Азии. Столица: Москва.";});});
  f.add(countries,BorderLayout.NORTH);f.add(new JScrollPane(details),BorderLayout.CENTER);
  countries.setSelectedIndex(1);countries.setSelectedIndex(0);
  f.pack();f.setLocationRelativeTo(null);f.setVisible(true);
 });}
}
