package hangman;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BoxLayout;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainWindow extends JFrame{
	HealthPanel HP;
	WordPanel word;
	public MainWindow() {
		// Introduction
		JPanel p1 = new JPanel();
    	JLabel l1 = new JLabel("Welcome to the Game");
    	p1.add(l1);
    	add(p1); 
    	
    	// Health Panel
		HP = new HealthPanel();
        add(HP);
        
        // Word Panel
        word = new WordPanel();
        add(word);
        
		
		setLayout (new GridLayout(4,1));
		//setLayout (new BoxLayout(this, BoxLayout.PAGE_AXIS));
		setSize(1000, 750);
		setTitle("HangMan");
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
}
