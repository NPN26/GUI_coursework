package hangman;

import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class WordPanel extends JPanel{
	FileIO fileIO = new FileIO();
	private char[] wordChar;
	private JLabel[] letterLabels;
	
	
	public WordPanel() {
		// Load the word into Program
		fileIO.loadWords();
		
		// Get a random word
		String word = fileIO.getWord();
		
		// Store it into an array
		wordChar = word.toCharArray();
		
		// Assigns the size of the array
		letterLabels = new JLabel[wordChar.length];
		
		// Create the underScores
		for (int i = 0; i < wordChar.length; i++) {
			letterLabels[i] = new JLabel("_");
			letterLabels[i].setFont(new Font("SansSerif", Font.PLAIN, 48));
			add(letterLabels[i]);
		}
		System.out.println(word);
		
	}
	
	public boolean guess(char letter) {
		boolean containsLetter = false;
		for (int i = 0; i < wordChar.length; i++) {
			if(wordChar[i] == letter) {
				letterLabels[i].setText(String.valueOf(letter));
				containsLetter = true;
			}
		}
		
		return containsLetter;
	}
	
	public boolean wordGuessed() {
		boolean isWordGuessed = false;
		for (JLabel i: letterLabels) {
			if(i.getText().equalsIgnoreCase("_")) {
				isWordGuessed = true;
			}
			else {
				isWordGuessed = false;
				break;
			}
		}
		return isWordGuessed;
	}
}
