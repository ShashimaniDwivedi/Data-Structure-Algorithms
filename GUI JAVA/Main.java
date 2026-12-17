// import java.awt.*;

// public class Main {
//     public static void main(String[] args) {

//         Frame f = new Frame("My First Window");

//         Button b = new Button("Click Me");

//         b.setBounds(100, 100, 100, 40);

//         f.add(b);

//         f.setSize(400, 300);

//         f.setLayout(null);

//         f.setVisible(true);
//     }
// }

// import javax.swing.*;

// public class Main {
//     public static void main(String[] args) {

//         JFrame f = new JFrame("My Application");

//         JButton b = new JButton("Click Me");

//         b.setBounds(100, 100, 120, 40);

//         f.add(b);

//         f.setSize(400, 300);

//         f.setLayout(null);

//         f.setVisible(true);

//         f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     }
// }

import javax.swing.*;
import java.awt.*;

class MyPanel extends JPanel {

    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.setColor(Color.RED);
        g.drawRect(50, 50, 100, 60);

        g.setColor(Color.BLUE);
        g.drawOval(200, 50, 100, 100);

        g.setColor(Color.GREEN);
        g.drawLine(50, 200, 300, 200);

        g.setColor(Color.BLACK);
        g.drawString("Hello Java", 100, 250);
    }
}

public class Main {

    public static void main(String[] args) {

        JFrame f = new JFrame("Graphics Example");

        f.add(new MyPanel());

        f.setSize(400, 350);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        f.setVisible(true);
    }
}