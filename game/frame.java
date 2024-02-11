import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SimpleShooterGame extends JPanel implements ActionListener {
    private Timer timer;
    private Player player;
    private Enemy enemy;

    public SimpleShooterGame() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        setFocusable(true);

        player = new Player(50, getHeight() / 2);
        enemy = new Enemy(700, getHeight() / 2);

        timer = new Timer(10, this);
        timer.start();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                player.keyPressed(e);
            }

            @Override
            public void keyReleased(KeyEvent e) {
                player.keyReleased(e);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        player.draw(g);
        enemy.draw(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        player.move();
        enemy.move();

        checkCollisions();

        repaint();
    }

    private void checkCollisions() {
        Rectangle playerBounds = player.getBounds();
        Rectangle enemyBounds = enemy.getBounds();

        if (playerBounds.intersects(enemyBounds)) {
            System.out.println("Collision detected!");
            // Handle collision (e.g., decrease player health)
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Shooter Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.getContentPane().add(new SimpleShooterGame());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

class Player {
    private int x, y;
    private int dx, dy;
    private static final int SPEED = 3;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(x, y, 20, 20);
    }

    public void move() {
        x += dx;
        y += dy;
    }

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            dx = -SPEED;
        } else if (key == KeyEvent.VK_RIGHT) {
            dx = SPEED;
        } else if (key == KeyEvent.VK_UP) {
            dy = -SPEED;
        } else if (key == KeyEvent.VK_DOWN) {
            dy = SPEED;
        }
    }

    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
            dx = 0;
        } else if (key == KeyEvent.VK_UP || key == KeyEvent.VK_DOWN) {
            dy = 0;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 20, 20);
    }
}

class Enemy {
    private int x, y;
    private static final int SPEED = 2;

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, 20, 20);
    }

    public void move() {
        x -= SPEED;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 20, 20);
    }
}

