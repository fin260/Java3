package pr3.gui;
import java.awt.*;
import javax.swing.*;
public class FootballScore {
 private int milan=0, madrid=0;
 private final JLabel score=new JLabel("Result: 0 X 0",SwingConstants.CENTER);
 private final JLabel last=new JLabel("Last Scorer: N/A",SwingConstants.CENTER);
 private final JLabel winner=new JLabel("Winner: DRAW",SwingConstants.CENTER);
 private void run(){
  JFrame f=new JFrame("AC Milan vs Real Madrid"); f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  JPanel buttons=new JPanel(new GridLayout(1,2,12,0));
  JButton a=new JButton("AC Milan"), b=new JButton("Real Madrid"); buttons.add(a);buttons.add(b);
  JPanel results=new JPanel(new GridLayout(3,1,0,8));
  for(JLabel l:new JLabel[]{score,last,winner}){l.setFont(new Font("SansSerif",Font.BOLD,18));results.add(l);}
  a.addActionListener(e->{milan++;update("AC Milan");});
  b.addActionListener(e->{madrid++;update("Real Madrid");});
  f.add(buttons,BorderLayout.NORTH);f.add(results,BorderLayout.CENTER);
  f.setSize(470,250);f.setLocationRelativeTo(null);f.setVisible(true);
 }
 private void update(String scorer){score.setText("Result: "+milan+" X "+madrid);
  last.setText("Last Scorer: "+scorer);
  winner.setText("Winner: "+(milan==madrid?"DRAW":milan>madrid?"AC Milan":"Real Madrid"));}
 public static void main(String[] args){SwingUtilities.invokeLater(()->new FootballScore().run());}
}
