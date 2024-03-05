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
	
	public ButtonPanel(WordPanel word, HealthPanel healthPanel) {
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
					
					// Checks if player is out lives
					if(!isHPAvailable) {
						// Displays a message informing the Word
						JOptionPane.showMessageDialog(word, "Oh no, You ran out of lives. The word was : " + word.getWord());
						
						// Sets all the panels invisible
						healthPanel.setVisible(false);
						word.setVisible(false);
						setVisible(false);
					}
					else if(word.wordGuessed()) {
						// Displays a message informing the Word
						JOptionPane.showMessageDialog(word, "Congrats you found the word. The word was : " + word.getWord());
						
						// Sets all the panels invisible
						healthPanel.setVisible(false);
						word.setVisible(false);
						setVisible(false);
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
