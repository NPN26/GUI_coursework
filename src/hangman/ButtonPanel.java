package hangman;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;

import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ButtonPanel extends JPanel {
	private JButton[] letterButtons;
	private char[] alphabet = "QWERTYUIOPASDFGHJKLZXCVBNM".toCharArray();
	
	public ButtonPanel(WordPanel word, HealthPanel healthPanel) {
		letterButtons = new JButton[alphabet.length];
		for(int i = 0; i <26; ++i) {
			letterButtons[i]= new JButton(String.valueOf(alphabet[i]));
			letterButtons[i].addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					JButton sourceButton = (JButton) e.getSource();
					String character = sourceButton.getText();
					
					boolean isCharInWord = word.guess(character);
					if(!isCharInWord) {
						healthPanel.removeHP();
					}
					

					sourceButton.setEnabled(false);
				}
			});
			add(letterButtons[i]);
		}
	}
	
}
