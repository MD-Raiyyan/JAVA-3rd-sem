import javax.swing.*;
import java.awt.*;
class Constructor{
public static void main(String[] args){
JFrame jfrm = new JFrame("Color selector");
jfrm.setSize(300,200);
jfrm.setLayout(new FlowLayout());
jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JCheckBox red = new JCheckBox("red");
JCheckBox blue = new JCheckBox("Blue");
JCheckBox green = new JCheckBox("Green");

JButton btn = new JButton("Apply color");

JLabel label = new JLabel("Selected color");
label.setPreferredSize(new Dimension(200,300));
label.setHorizontalAlignment(JLabel.CENTER);
label.setOpaque(true);
label.setBorder(BorderFactory.createLineBorder(Color.BLACK));

btn.addActionListener(e->{
boolean r = red.isSelected();
boolean g = green.isSelected();
boolean b = blue.isSelected();

if(r && g && b){
label.setBackground(Color.WHITE);
label.setText("White");
}else if(r && g){
label.setBackground(Color.YELLOW);
label.setText("Yellow");
}else if(r && b){
label.setBackground(Color.MAGENTA);
label.setText("Magneta");
}
else if(r){
label.setBackground(Color.RED);
label.setText("RED");
}
else if(g){
label.setBackground(Color.GREEN);
label.setText("Green");
}
else if(b){
label.setBackground(Color.BLUE);
label.setText("BLUE");
}
else{
label.setBackground(Color.LIGHT_GRAY);
label.setText("No color selected");
}
});
jfrm.add(red);
jfrm.add(blue);
jfrm.add(green);
jfrm.add(btn);
jfrm.add(label);
jfrm.setVisible(true);
}
}
