package hangman;

import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class WordPanel extends JPanel{
	HealthPanel HP;
	private String word;
	private char[] wordChar;
	private JLabel[] letterLabels;
	
	
	public WordPanel(String word) {
		this.word = word;
		
		// Store it into an array
		wordChar = word.toCharArray();
		
		// Assigns the size of the array
		letterLabels = new JLabel[wordChar.length];
		
		// Create the underscores
		for (int i = 0; i < wordChar.length; i++) {
			// Sets label as underscore
			letterLabels[i] = new JLabel("_");
			
			// Sets font size and family
			letterLabels[i].setFont(new Font("SansSerif", Font.PLAIN, 48));
			
			
			// Adds the Labels into the Panel
			add(letterLabels[i]);
		}
	}

	// method to check if the the guessed letter exists in the word
	public boolean guess(String letter) {
		// Sets default as false
		boolean containsLetter = false;
		
		// Goes through each letter in the word
		for (int i = 0; i < wordChar.length; i++) {
			
			// Condition to check if the guessed letter exists in the word
			if(String.valueOf(wordChar[i]).equalsIgnoreCase(letter)) {
				
				// Changes the text to the letter if letter exists
				letterLabels[i].setText(String.valueOf(letter));
				
				// Changes to true to indicate that the guess was correct
				containsLetter = true;
			}
		}
		// Returns if the guessed letter is in the word
		return containsLetter;
	}
	
	// Method to check if the whole word is guessed
	public boolean wordGuessed() {
		
		// Sets default as true
		boolean isWordGuessed = true;
		
		// Goes through each label to check if it contains "_"
		for (JLabel i: letterLabels) {
			if(i.getText().equalsIgnoreCase("_")) {
				
				// Sets it as false to indicate that the whole word is not guessed 
				// Since "_" is present
				isWordGuessed = false;
				
				// Exists the loop since if "_" exists the whole word is not guessed
				break;
			}
		}
		
		// Returns the if the whole word is guessed
		return isWordGuessed;
	}

	public String getWord() {
		return word;
	}
}
