package de.example.quizui.panel.quiz;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JOptionPane;

import de.example.quizdata.objects.Question;
import de.example.quizui.element.AppPanel;
import de.example.quizui.panel.header.HeaderPanel;

public class QuizPanel extends AppPanel{   //////
	List<Question> questions;
	InfoPanel infoPanel;
	private QuestionPanel questionPanel;
	private AnswerPanel answerPanel;
	
	public QuestionNumberUpdater questionNumberUpdater;

	public QuizPanel(List<Question> questions, HeaderPanel header) {  /// aqui recebe o o headerPanel e recolhe o header que passa para a linha 27
		super(new BorderLayout(0, 15));
		this.questions = questions;
		
		//TODO check for question == null or 
		Question question = questions.get(0);
		
		questionPanel = new QuestionPanel(question.getSubject().getTitle(), question.getText());
		add(questionPanel, BorderLayout.NORTH);
		
		answerPanel = new AnswerPanel(question.getAnswers());
		answerPanel.setListener(header); // fica aqui o header
        add(answerPanel, BorderLayout.CENTER);
		 
		infoPanel = new InfoPanel(question.getInfo());
		add(infoPanel, BorderLayout.SOUTH);
		infoPanel.chef = this;
	}  
	
	int questionNumber = 0;
	public void pleaseNextQuestion() {
//		JOptionPane.showMessageDialog(null, "Mach ich gleich");
		
		if(questionNumber == questions.size()-1) {
			JOptionPane.showMessageDialog(null, "Game over\n Keine weiteren Fragen");
			return;
		}
		
		questionNumber++;
		
		//HeaderPanel miss benachrichtigt werden!
		
		questionNumberUpdater.updateQuestionNumber(questionNumber); //***************
		
		Question nextQuestion = questions.get(questionNumber);
		
		//Infotext auf dem InfoPanel austauschen
		infoPanel.showNextQuestion(nextQuestion.getInfo());
		
		// Fragentext auf dem QuestionPanel austauschen
		questionPanel.showNextQuestion(nextQuestion.getText());
		
		//aufgabe: Answers auf dem AnswerPanel austauschen
		answerPanel.showNextQuestion(nextQuestion.getAnswers());
		
	}
	
}
