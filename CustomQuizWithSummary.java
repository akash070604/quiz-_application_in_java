import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CustomQuizWithSummary extends JFrame implements ActionListener {
    String[] questions;
    String[][] options;
    char[] answers;

    int index = 0, score = 0, timerCount = 10;
    char[] userAnswers;

    JLabel questionLabel = new JLabel();
    JRadioButton[] optionButtons = new JRadioButton[4];
    ButtonGroup group = new ButtonGroup();
    JButton nextButton = new JButton("Next");
    JLabel timerLabel = new JLabel("Time Left: 10s");

    Timer timer;

    CustomQuizWithSummary(String[] questions, String[][] options, char[] answers) {
        this.questions = questions;
        this.options = options;
        this.answers = answers;
        this.userAnswers = new char[questions.length];

        setTitle("Custom Quiz with Summary");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 1));

        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(questionLabel);

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            group.add(optionButtons[i]);
            add(optionButtons[i]);
        }

        timerLabel.setFont(new Font("Arial", Font.BOLD, 14));
        timerLabel.setForeground(Color.RED);
        add(timerLabel);

        nextButton.addActionListener(this);
        add(nextButton);

        loadQuestion();

        setVisible(true);
    }

    public void loadQuestion() {
        if (index < questions.length) {
            questionLabel.setText((index + 1) + ". " + questions[index]);
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[index][i]);
                optionButtons[i].setSelected(false);
            }

            timerCount = 10;
            timerLabel.setText("Time Left: " + timerCount + "s");

            if (timer != null) timer.stop();

            timer = new Timer(1000, new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    timerCount--;
                    timerLabel.setText("Time Left: " + timerCount + "s");

                    if (timerCount <= 0) {
                        timer.stop();
                        checkAnswer();  
                        index++;
                        loadQuestion();
                    }
                }
            });
            timer.start();
        } else {
            showSummary();
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (timer != null) timer.stop();
        checkAnswer();
        index++;
        loadQuestion();
    }

    public void checkAnswer() {
        char selected = ' ';
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selected = (char) ('A' + i);
            }
        }

        userAnswers[index] = (selected == ' ') ? '-' : selected;

        if (selected == answers[index]) {
            score++;
        }
    }

    public void showSummary() {
        String[][] data = new String[questions.length][3];
        for (int i = 0; i < questions.length; i++) {
            data[i][0] = questions[i];
            data[i][1] = (userAnswers[i] == '-' ? "No Answer" : String.valueOf(userAnswers[i]));
            data[i][2] = String.valueOf(answers[i]);
        }

        String[] columnNames = {"Question", "Your Answer", "Correct Answer"};
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);


        JOptionPane.showMessageDialog(this, scrollPane, "Quiz Summary", JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(this,
                "Your Final Score: " + score + "/" + questions.length,
                "Quiz Over",
                JOptionPane.INFORMATION_MESSAGE);

        System.exit(0);
    }

    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("How many questions do you want?"));

        String[] questions = new String[n];
        String[][] options = new String[n][4];
        char[] answers = new char[n];

        for (int i = 0; i < n; i++) {
            questions[i] = JOptionPane.showInputDialog("Enter Question " + (i + 1));
            for (int j = 0; j < 4; j++) {
                options[i][j] = JOptionPane.showInputDialog("Enter option " + (char)('A' + j) + " for Q" + (i + 1));
            }
            answers[i] = JOptionPane.showInputDialog("Enter correct answer (A/B/C/D) for Q" + (i + 1))
                    .toUpperCase().charAt(0);
        }

        new CustomQuizWithSummary(questions, options, answers);
    }
}
