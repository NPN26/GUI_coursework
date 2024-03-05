package hangman;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BoxLayout;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainWindow extends JFrame{
	HealthPanel HP;
	FileIO fileIO;
	WordPanel wordPanel;
	ButtonPanel buttonPanel;
	public MainWindow() {
		setLayout (new GridLayout(4,1));
		// Introduction
		JPanel p1 = new JPanel();
    	JLabel l1 = new JLabel("Welcome to the Game");
    	l1.setFont(new Font("SansSerif", Font.PLAIN, 32));
    	p1.add(l1);
    	add(p1); 
    	
    	// Health Panel
    	HP = new HealthPanel(7);
        add(HP);
        
        // gets a Lists of Words
        fileIO = new FileIO();
        
        // Load the word into Program
     	fileIO.loadWords();
     		
     	// Get a random word
     	String word = fileIO.getWord();
        
        // Word Panel
        wordPanel = new WordPanel(word);
        add(wordPanel);
        
        // Letter buttons Panel
        buttonPanel = new ButtonPanel(wordPanel,HP);
        add(buttonPanel);
		
		// Box layout not working
		//setLayout (new BoxLayout(this, BoxLayout.PAGE_AXIS));
        
        // Frame
		setSize(1000, 750);
		setTitle("HangMan");
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
}
