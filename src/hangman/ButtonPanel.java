package hangman;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;

import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class ButtonPanel extends JPanel {
	private JButton[] letterButtons = new JButton[26];
	private char[] alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
	GameOverListener listener;
	
	public ButtonPanel(WordPanel word, HealthPanel healthPanel, GameOverListener listeners) {
		this.listener = listeners;
		
		for(int i = 0; i <26; ++i) {
			letterButtons[i]= new JButton(String.valueOf(alphabet[i]));
			
			// Creates a new Action Listener if a letter button is clicked
			letterButtons[i].addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					// Gets the Button Source
					JButton sourceButton = (JButton) e.getSource();
					// Gets the Buttons text
					String character = sourceButton.getText();
					
					boolean isHPAvailable = true;
					
					// Checks if the letter is in the word
					if(!word.guess(character)) {
						// Removes an HP if the guessed letter is not in the word
						isHPAvailable = healthPanel.removeHP();
					}
					
					// Checks if player is out lives or guessed the Word
					if(!isHPAvailable || word.wordGuessed()) {
						listener.gameOver(true);
					}
					
					// Disables the button to indicate it is already pressed
					sourceButton.setEnabled(false);
				}
			});
			// Adds the buttons into the Panel
			add(letterButtons[i]);
		}
	}
}
