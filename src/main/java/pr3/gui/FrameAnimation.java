package pr3.gui;
import java.awt.*;
import javax.swing.*;
public class FrameAnimation extends JPanel {
 private int frame=0;
 FrameAnimation(){setPreferredSize(new Dimension(650,420));setBackground(new Color(240,247,255));
  new Timer(65,e->{frame=(frame+1)%240;repaint();}).start();}
 @Override protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D g2=(Graphics2D)g.create();
  g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
  g2.setColor(new Color(90,170,90));g2.fillRect(0,350,getWidth(),70);
  int x=(frame*3)%(getWidth()+100)-50;
  int bounce=(int)(22*Math.abs(Math.sin(frame*.14)));
  g2.setColor(new Color(230,65,60));g2.fillOval(x,275-bounce,75,75);
  g2.setColor(Color.WHITE);g2.fillOval(x+16,290-bounce,14,14);g2.fillOval(x+46,290-bounce,14,14);
  g2.setColor(Color.BLACK);g2.fillOval(x+21,296-bounce,5,5);g2.fillOval(x+51,296-bounce,5,5);
  g2.drawArc(x+25,308-bounce,25,19,190,160);g2.dispose();}
 public static void main(String[] args){SwingUtilities.invokeLater(()->{JFrame f=new JFrame("Покадровая анимация");
  f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.add(new FrameAnimation());f.pack();f.setLocationRelativeTo(null);f.setVisible(true);});}
}
