package pr3.gui;
import java.awt.*;
import java.io.File;
import javax.swing.*;
public class ImagePathViewer {
 public static void main(String[] args){SwingUtilities.invokeLater(()->{
  JFrame f=new JFrame("Просмотр изображения");f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  JTextField path=new JTextField(30);JButton open=new JButton("Показать");
  JButton choose=new JButton("Выбрать файл...");JLabel image=new JLabel("Укажите путь к PNG/JPG/GIF",SwingConstants.CENTER);
  image.setVerticalAlignment(SwingConstants.CENTER);JPanel top=new JPanel(new BorderLayout(6,6));
  top.add(path,BorderLayout.CENTER);JPanel actions=new JPanel();actions.add(choose);actions.add(open);top.add(actions,BorderLayout.EAST);
  Runnable load=()->{File file=new File(path.getText().trim());ImageIcon icon=new ImageIcon(file.getAbsolutePath());
   if(!file.isFile() || icon.getIconWidth()<=0){JOptionPane.showMessageDialog(f,"Изображение не найдено или формат не поддерживается", "Ошибка",JOptionPane.ERROR_MESSAGE);return;}
   int w=Math.min(icon.getIconWidth(),780),h=Math.min(icon.getIconHeight(),520);
   double factor=Math.min((double)w/icon.getIconWidth(),(double)h/icon.getIconHeight());
   image.setText(null);image.setIcon(new ImageIcon(icon.getImage().getScaledInstance(
     Math.max(1,(int)(icon.getIconWidth()*factor)),Math.max(1,(int)(icon.getIconHeight()*factor)),Image.SCALE_SMOOTH)));};
  open.addActionListener(e->load.run());path.addActionListener(e->load.run());
  choose.addActionListener(e->{JFileChooser fc=new JFileChooser();if(fc.showOpenDialog(f)==JFileChooser.APPROVE_OPTION){path.setText(fc.getSelectedFile().getAbsolutePath());load.run();}});
  f.add(top,BorderLayout.NORTH);f.add(new JScrollPane(image),BorderLayout.CENTER);
  f.setSize(900,640);f.setLocationRelativeTo(null);f.setVisible(true);
 });}
}
