import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Scanner;

public class InteractiveOrbitalSimulator extends JPanel implements ActionListener {

    // orbit variables
    double angle = 0;
    double radius;
    double velocity;

    Timer timer;

    public InteractiveOrbitalSimulator(double radius, double velocity) {
        this.radius = radius;
        this.velocity = velocity;

        timer = new Timer(20, this);  // refresh every 20 ms
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        setBackground(Color.BLACK);

        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.WHITE);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        // draw Earth (center point)
        g2.setColor(Color.CYAN);
        g2.fillOval(centerX - 10, centerY - 10, 20, 20);

        // satellite position
        double satX = centerX + radius * Math.cos(angle);
        double satY = centerY + radius * Math.sin(angle);

        // draw satellite
        g2.setColor(Color.BLUE);
        g2.fillOval((int) satX - 5, (int) satY - 5, 10, 10);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        angle += velocity * 0.002; // control orbit speed
        repaint();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter orbit radius (suggest 100 to 300): ");
        double radius = sc.nextDouble();

        System.out.println("Enter velocity (suggest 1 to 5): ");
        double velocity = sc.nextDouble();

        JFrame frame = new JFrame("Orbital Mechanics Simulator");
        InteractiveOrbitalSimulator sim = new InteractiveOrbitalSimulator(radius, velocity);

        frame.add(sim);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
