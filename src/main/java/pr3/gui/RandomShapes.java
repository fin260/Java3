package pr3.gui;
import java.awt.*;
import java.util.*;
import javax.swing.*;
public class RandomShapes extends JPanel {
 private abstract static class Shape {final Color color;final int x,y,size;
  Shape(Color color,int x,int y,int size){this.color=color;this.x=x;this.y=y;this.size=size;}
  abstract void draw(Graphics2D g);
 }
 private static class Circle extends Shape {Circle(Color c,int x,int y,int s){super(c,x,y,s);}
  void draw(Graphics2D g){g.setColor(color);g.fillOval(x,y,size,size);}}
 private static class Square extends Shape {Square(Color c,int x,int y,int s){super(c,x,y,s);}
  void draw(Graphics2D g){g.setColor(color);g.fillRect(x,y,size,size);}}
 private static class Triangle extends Shape {Triangle(Color c,int x,int y,int s){super(c,x,y,s);}
  void draw(Graphics2D g){g.setColor(color);g.fillPolygon(new int[]{x+size/2,x,x+size},new int[]{y,y+size,y+size},3);}}
 private final java.util.List<Shape> shapes=new ArrayList<>();
 RandomShapes(){setPreferredSize(new Dimension(740,480));setBackground(Color.WHITE);
  Random r=new Random(15);for(int i=0;i<20;i++){
   int size=25+r.nextInt(65),x=r.nextInt(740-size),y=r.nextInt(480-size);
   Color c=new Color(r.nextInt(200)+30,r.nextInt(200)+30,r.nextInt(200)+30);
   shapes.add(switch(r.nextInt(3)){case 0->new Circle(c,x,y,size);case 1->new Square(c,x,y,size);default->new Triangle(c,x,y,size);});
  }}
 @Override protected void paintComponent(Graphics g){super.paintComponent(g);Graphics2D g2=(Graphics2D)g.create();
  g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
  for(Shape s:shapes)s.draw(g2);g2.dispose();}
 public static void main(String[] args){SwingUtilities.invokeLater(()->{
  JFrame f=new JFrame("20 случайных фигур");f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  f.add(new RandomShapes());f.pack();f.setLocationRelativeTo(null);f.setVisible(true);});}
}
