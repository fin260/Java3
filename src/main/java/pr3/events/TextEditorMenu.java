package pr3.events;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.*;
public class TextEditorMenu {
 public static void main(String[] args){SwingUtilities.invokeLater(()->{
  JFrame f=new JFrame("Hello Swing — текстовый редактор");f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  JTextArea area=new JTextArea("Здесь можно написать текст...",12,45);
  JMenuBar bar=new JMenuBar();JMenu file=new JMenu("Файл"),edit=new JMenu("Правка"),help=new JMenu("Справка");
  JMenuItem save=new JMenuItem("Сохранить"),exit=new JMenuItem("Выйти");
  JMenuItem copy=new JMenuItem("Копировать"),cut=new JMenuItem("Вырезать"),paste=new JMenuItem("Вставить");
  JMenuItem about=new JMenuItem("О программе");
  file.add(save);file.addSeparator();file.add(exit);edit.add(copy);edit.add(cut);edit.add(paste);help.add(about);
  bar.add(file);bar.add(edit);bar.add(help);f.setJMenuBar(bar);
  save.addActionListener(e->{JFileChooser chooser=new JFileChooser();
   if(chooser.showSaveDialog(f)==JFileChooser.APPROVE_OPTION){try{
    Files.writeString(chooser.getSelectedFile().toPath(),area.getText(),StandardCharsets.UTF_8);
   }catch(IOException ex){JOptionPane.showMessageDialog(f,ex.getMessage(),"Ошибка сохранения",JOptionPane.ERROR_MESSAGE);}}});
  exit.addActionListener(e->f.dispose());copy.addActionListener(e->area.copy());
  cut.addActionListener(e->area.cut());paste.addActionListener(e->area.paste());
  about.addActionListener(e->JOptionPane.showMessageDialog(f,"Практическая работа 3. Swing: меню и события"));
  JButton b1=new JButton("Button 1"),b2=new JButton("Button 2");
  b1.addActionListener(e->area.append("\nКнопка 1 нажата"));b2.addActionListener(e->area.setText(""));
  JPanel actions=new JPanel(new GridLayout(1,2,12,0));actions.add(b1);actions.add(b2);
  f.add(actions,BorderLayout.NORTH);f.add(new JScrollPane(area),BorderLayout.CENTER);
  f.pack();f.setLocationRelativeTo(null);f.setVisible(true);
 });}
}
