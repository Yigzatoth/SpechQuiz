package de.example.quizui.panel.quiz;

import javax.swing.JTextArea;

import de.example.quizui.UIConstants;

public class QuestionArea extends JTextArea {
	
	public QuestionArea() {
		super();
	setLineWrap(true);              
	setEditable(false);          
	setOpaque(false);            
	
	setFont(UIConstants.FONT_TEXT);
	setForeground(UIConstants.TEXT_COLOR_STANDARD);
	
	}
	
	public QuestionArea(String text) {
	this();
	setText(text);

	}
}
