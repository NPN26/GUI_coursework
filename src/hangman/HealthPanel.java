package hangman;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
    	JLabel difficultyLabel = new JLabel("Game Difficulty: ");
    	add(difficultyLabel);
    	
    	// Option to Select the Difficulty
    	String difficulty[] = {"Easy","Medium","Hard"};
    	JComboBox<String> difficultyComboBox = new JComboBox<String>(difficulty);    
    	add(difficultyComboBox);
    	
    	JButton b1 = new JButton("Submit");
    	add(b1);
    	b1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// Makes them disappear
				difficultyLabel.setVisible(false);
				difficultyComboBox.setVisible(false);
				b1.setVisible(false);
				
				// Gets the selected Difficulty from Combobox
				String difficultySelected = difficultyComboBox.getItemAt(difficultyComboBox.getSelectedIndex());
				
				// Sets the max number of guesses based on difficulty chosen
				if(difficultySelected.equalsIgnoreCase("Easy")) {
					maxIncorrectGuesses = 10;
				}
				else if(difficultySelected.equalsIgnoreCase("Medium")) {
					maxIncorrectGuesses = 7;
				}
				else if(difficultySelected.equalsIgnoreCase("Hard")) {
					maxIncorrectGuesses = 5;
				}
				
				// Create the HP bar
				startHP(maxIncorrectGuesses);
			}
		});
    	
    	
	}
    
    // Method to create the HP bar
    private void startHP(int maxIncorrectGuesses) {
    	// Assigns the size of the array
    	lifeLabels = new JLabel[maxIncorrectGuesses];
    	
    	// Create the HP based on count
        for (int i = 0; i < maxIncorrectGuesses; i++) {
            lifeLabels[i] = new JLabel("❤"); 
            lifeLabels[i].setFont(new Font("SansSerif", Font.PLAIN, 48));
            
            // Green color to indicate 
            lifeLabels[i].setForeground(Color.GREEN);
            add(lifeLabels[i]);
        }
    }
    
    // Method to remove 1 HP
    public boolean removeHP() {
    	// To check if player doesn't have HP
    	if(incorrectGuesses < maxIncorrectGuesses) {
    		// Sets the color red
    		lifeLabels[incorrectGuesses].setForeground(Color.RED);
            incorrectGuesses++;
            return incorrectGuesses == maxIncorrectGuesses;
    	}
    	return true;
    }
}
