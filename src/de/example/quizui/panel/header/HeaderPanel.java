package de.example.quizui.panel.header;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.SwingConstants;

import de.example.quizui.UIConstants;
import de.example.quizui.element.AppBigLabel;
import de.example.quizui.element.AppPanel;
import de.example.quizui.panel.AnswerPanelListener;
import de.example.quizui.panel.quiz.QuestionNumberUpdater;

/**
 * Panel für den oberen Kopfbereich der Oberfläche.
 * <p>
 * Es zeigt den aktuellen Fragenfortschritt sowie die Anzahl der richtig
 * beantworteten Fragen an.
 * </p>
 */
public class HeaderPanel extends AppPanel implements AnswerPanelListener, QuestionNumberUpdater{

	AppBigLabel questionCounterLabel;
	private AppBigLabel scoreLabel;
	
	private int currentScore = 0; 
    private int totalQuestions;   
	/**
	 * Erstellt das Kopfbereich-Panel.
	 * @param count = Anzahl der Fragen im Quiz
	 */
	public HeaderPanel(int count) {
		this.totalQuestions = count;
		initializePanel();
		buildLayout(count); 
	}

	/**
	 * Initialisiert Layout, Rahmen und Hintergrund des Panels.
	 */
	private void initializePanel() {
		setLayout(new BorderLayout());
		setBorder(UIConstants.HP_COMPOUD_BORDER);
		setBackground(Color.WHITE);
	}

	/**
	 * Baut die enthaltenen Komponenten des Panels auf.
	 */
	private void buildLayout(int count) {
		questionCounterLabel = new AppBigLabel("Frage 1");
		scoreLabel = new AppBigLabel("Richtig: 0 / " + totalQuestions);

		add(questionCounterLabel, BorderLayout.WEST);
		add(scoreLabel, BorderLayout.EAST);
	
		}
	
	@Override
	public void updateQuestionNumber(int number) {
		questionCounterLabel.setText("Frage " + (number +1));
	}
		
		
	@Override
	public void updateScore() {
	//	System.out.println("in updateScore");
		currentScore++;
		
		
		scoreLabel.setText("Richtig: " + currentScore + " / " + totalQuestions);
		
		
	}
	
}
