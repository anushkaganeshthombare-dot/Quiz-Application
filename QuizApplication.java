import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApplication extends JFrame implements ActionListener {

    JLabel questionLabel, scoreLabel;
    JRadioButton option1, option2, option3, option4;
    ButtonGroup group;
    JButton nextButton;

    int questionNumber = 0;
    int score = 0;

    String questions[] = {
        "1. Which language is used for Android development?",
        "2. Which company developed Java?",
        "3. What is the extension of Java files?",
        "4. Which method is the starting point of Java?"
    };

    String options[][] = {
        {"Python", "Java", "HTML", "C"},
        {"Microsoft", "Google", "Sun Microsystems", "Apple"},
        {".html", ".java", ".class", ".txt"},
        {"start()", "run()", "main()", "print()"}
    };

    int answers[] = {1, 2, 1, 2};

    QuizApplication() {

        setTitle("Java Quiz Application");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setLayout(new BorderLayout(15, 15));

        JLabel title = new JLabel("JAVA QUIZ APPLICATION",
                JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.BLUE);

        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(5, 1, 5, 5));

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));

        option1 = new JRadioButton();
        option2 = new JRadioButton();
        option3 = new JRadioButton();
        option4 = new JRadioButton();

        group = new ButtonGroup();

        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        centerPanel.add(questionLabel);
        centerPanel.add(option1);
        centerPanel.add(option2);
        centerPanel.add(option3);
        centerPanel.add(option4);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        scoreLabel = new JLabel("Score: 0");
        nextButton = new JButton("Next");

        nextButton.addActionListener(this);

        bottomPanel.add(scoreLabel);
        bottomPanel.add(nextButton);

        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestion();

        setVisible(true);
    }

    void loadQuestion() {

        questionLabel.setText(questions[questionNumber]);

        option1.setText(options[questionNumber][0]);
        option2.setText(options[questionNumber][1]);
        option3.setText(options[questionNumber][2]);
        option4.setText(options[questionNumber][3]);

        group.clearSelection();
    }

    public void actionPerformed(ActionEvent e) {

        int selected = -1;

        if (option1.isSelected()) selected = 0;
        else if (option2.isSelected()) selected = 1;
        else if (option3.isSelected()) selected = 2;
        else if (option4.isSelected()) selected = 3;

        if (selected == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an answer!");
            return;
        }

        if (selected == answers[questionNumber]) {
            score++;
        }

        questionNumber++;

        if (questionNumber < questions.length) {
            loadQuestion();
            scoreLabel.setText("Score: " + score);
        }
        else {
            JOptionPane.showMessageDialog(this,
                    "Quiz Completed!\\nYour Score: "
                    + score + "/" + questions.length);

            nextButton.setEnabled(false);
        }
    }

    public static void main(String[] args) {
        new QuizApplication();
    }
}
