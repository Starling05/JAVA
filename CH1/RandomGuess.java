import javax.swing.*;

public class RandomGuess {
    public static void main(String[] args) {
        String number;
        do {
        number = JOptionPane.showInputDialog("Guess a number between 1 and 10 ");
        int guess = 1 + (int)(Math.random() * 10);
        JOptionPane.showMessageDialog(null, "The number is " + guess);

        if (number != null) {
            int input = Integer.parseInt(number);
           if (input == guess) {
            JOptionPane.showMessageDialog(null, "You guessed right!");
        } else {
            JOptionPane.showMessageDialog(null, "Aww you guessed wrong :(");
        } 
        }
        } while (number != null);
       
        
    }
}
