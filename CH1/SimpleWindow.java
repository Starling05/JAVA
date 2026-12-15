// This is the java UI toolkit
import javax.swing.*;
public class SimpleWindow{
    public static void main(String[] args) {
        //Ensure UI updates run on event dispatch thread
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("My first Swing App");
            frame.setSize(400, 200);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JButton button = new JButton("Click me!");
            
            frame.add(button);
            frame.setVisible(true);
        });
    }
}