package hangman;

import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class WordPanel extends JPanel{
	HealthPanel HP;
	private char[] wordChar;
	private JLabel[] letterLabels;
	
	
	public WordPanel(String word) {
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
	
	public WordPanel() {
		// TODO Auto-generated constructor stub
	}

	public boolean guess(String letter) {
		boolean containsLetter = false;
		for (int i = 0; i < wordChar.length; i++) {
			if(String.valueOf(wordChar[i]).equalsIgnoreCase(letter)) {
				letterLabels[i].setText(String.valueOf(letter));
				containsLetter = true;
			}
		}
		System.out.println("guess?" + containsLetter);
		
		return containsLetter;
	}
	
	public boolean wordGuessed() {
		boolean isWordGuessed = true;
		for (JLabel i: letterLabels) {
			if(i.getText().equalsIgnoreCase("_")) {
				isWordGuessed = false;
				break;
			}
		}
		return isWordGuessed;
	}
}
