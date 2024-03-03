package hangman;

import java.awt.Color;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class HealthPanel extends JPanel{
	private int maxIncorrectGuesses;
    private int incorrectGuesses;
    private JLabel[] lifeLabels;
    
    public HealthPanel() {
    	// Text for Game Difficulty
    	JLabel l1 = new JLabel("Game Difficulty: ");
    	add(l1);
    	
    	// Option to Select the Difficulty
    	String difficulty[] = {"Easy","Medium","Hard"};
    	JComboBox<String> cb1 = new JComboBox<String>(difficulty);    
    	add(cb1);
    	
    	JButton b1 = new JButton("Submit");
    	add(b1);
	}
}
