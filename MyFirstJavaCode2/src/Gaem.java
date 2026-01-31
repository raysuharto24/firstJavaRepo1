import javax.swing.*;

public class Gaem {

    private static void createWindow() {
        // 1. Create the frame (the window itself) and set the title.
        JFrame frame = new JFrame("Game");

        // 2. Set the default close operation (stops the application when the window is closed).
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 3. Set the size of the window.
        frame.setSize(1000, 600); // Set your desired resolution

        // 4. Make the window visible.
        frame.setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createWindow();
            }
        });
    }
}
