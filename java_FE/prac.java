import javax.swing.*;
import java.awt.*;

class prac {

    public static void main(String[] args) {

        JFrame jfrm = new JFrame("Color Selector");
        jfrm.setSize(300, 200);
        jfrm.setLayout(new FlowLayout());
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JCheckBox red = new JCheckBox("Red");
        JCheckBox green = new JCheckBox("Green");
        JCheckBox blue = new JCheckBox("Blue");

        JButton btn = new JButton("Apply Color");

        JLabel la = new JLabel("Selected Color");
        la.setPreferredSize(new Dimension(200, 40));
        la.setHorizontalAlignment(JLabel.CENTER);
        la.setOpaque(true);
        la.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        btn.addActionListener(e -> {

            boolean r = red.isSelected();
            boolean g = green.isSelected();
            boolean b = blue.isSelected();

            if (r && g && b) {
                la.setBackground(Color.WHITE);
                la.setText("WHITE");
            } else if (r && g) {
                la.setBackground(Color.YELLOW);
                la.setText("YELLOW");
            } else if (r && b) {
                la.setBackground(Color.MAGENTA);
                la.setText("MAGENTA");
            } else if (g && b) {
                la.setBackground(Color.CYAN);
                la.setText("CYAN");
            } else if (r) {
                la.setBackground(Color.RED);
                la.setText("RED");
            } else if (g) {
                la.setBackground(Color.GREEN);
                la.setText("GREEN");
            } else if (b) {
                la.setBackground(Color.BLUE);
                la.setText("BLUE");
            } else {
                la.setBackground(Color.LIGHT_GRAY);
                la.setText("No color selected");
            }
        });

        jfrm.add(red);
        jfrm.add(green);
        jfrm.add(blue);
        jfrm.add(btn);
        jfrm.add(la);

        jfrm.setVisible(true);
    }
}
