
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class RockPaperScissors extends JFrame implements ActionListener {

    JButton rockBtn, paperBtn, scissorsBtn, resetBtn;

    JLabel title, userChoice, computerChoice, result, scoreLabel;

    int userScore = 0;
    int computerScore = 0;

    Random random = new Random();

    RockPaperScissors() {

        setTitle("Rock Paper Scissors Game");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Title
        title = new JLabel("ROCK PAPER SCISSORS", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(4, 1, 10, 10));

        userChoice = new JLabel("Your Choice: ", JLabel.CENTER);
        computerChoice = new JLabel("Computer Choice: ", JLabel.CENTER);
        result = new JLabel("Choose Your Move!", JLabel.CENTER);
        scoreLabel = new JLabel("You: 0 | Computer: 0", JLabel.CENTER);

        userChoice.setFont(new Font("Arial", Font.PLAIN, 18));
        computerChoice.setFont(new Font("Arial", Font.PLAIN, 18));
        result.setFont(new Font("Arial", Font.BOLD, 22));
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));

        centerPanel.add(userChoice);
        centerPanel.add(computerChoice);
        centerPanel.add(result);
        centerPanel.add(scoreLabel);

        add(centerPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new java.awt.FlowLayout());

        rockBtn = new JButton("Rock");
        paperBtn = new JButton("Paper");
        scissorsBtn = new JButton("Scissors");
        resetBtn = new JButton("Reset");

        rockBtn.addActionListener(this);
        paperBtn.addActionListener(this);
        scissorsBtn.addActionListener(this);
        resetBtn.addActionListener(this);

        buttonPanel.add(rockBtn);
        buttonPanel.add(paperBtn);
        buttonPanel.add(scissorsBtn);
        buttonPanel.add(resetBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == resetBtn) {

            userScore = 0;
            computerScore = 0;

            userChoice.setText("Your Choice: ");
            computerChoice.setText("Computer Choice: ");
            result.setText("Choose Your Move!");

            scoreLabel.setText("You: 0 | Computer: 0");

            return;
        }

        String user = "";

        if (e.getSource() == rockBtn) {
            user = "Rock";
        }
        else if (e.getSource() == paperBtn) {
            user = "Paper";
        }
        else if (e.getSource() == scissorsBtn) {
            user = "Scissors";
        }

        String[] choices = {"Rock", "Paper", "Scissors"};

        String computer = choices[random.nextInt(3)];

        userChoice.setText("Your Choice: " + user);
        computerChoice.setText("Computer Choice: " + computer);

        if (user.equals(computer)) {

            result.setText("It's a Draw!");

            
        }
        else if (
            (user.equals("Rock") && computer.equals("Scissors")) ||
            (user.equals("Paper") && computer.equals("Rock")) ||
            (user.equals("Scissors") && computer.equals("Paper"))
        ) {

            result.setText("You Win!");
            userScore++;

        }
        else {

            result.setText("Computer Wins!");
            computerScore++;

        }

        scoreLabel.setText(
            "You: " + userScore + " | Computer: " + computerScore
        );
    }

    public static void main(String[] args) {

        new RockPaperScissors();

    }
}
