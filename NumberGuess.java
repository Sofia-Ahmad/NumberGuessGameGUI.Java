import javax.swing.*;
import java.awt.*;
import java.util.Random;
public class NumberGuess extends JFrame{
    private final Random random= new Random();
    private final JTextField guessField;
    private final JLabel messageLabel;
    private final JLabel attemptsLabel;
    private int number;
    private int attempts;
    public NumberGuess(){
        setTitle("Number Guessing Game");
        setSize(420,300);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        JPanel panel= new JPanel();
        panel.setLayout(new GridLayout(6,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        JLabel titleLabel= new JLabel("NUMBER GUESSING GAME", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial",Font.BOLD,20));
        JLabel instructionLabel= new JLabel("Guess a number between 1 and 100", JLabel.CENTER);
        guessField= new JTextField();
guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setFont(new Font("Arial",Font.PLAIN,18));
        JButton checkButton= new JButton("Check the guess");
        JButton newGameButton= new JButton("New Game");
        messageLabel= new JLabel("Enter your first Guess",JLabel.CENTER);
        attemptsLabel= new JLabel("Attempts: 0",JLabel.CENTER);
        checkButton.addActionListener(e-> checkGuess());
        guessField.addActionListener(e-> checkGuess());
        newGameButton.addActionListener(e-> startNewGame());
        panel.add(titleLabel);
        panel.add(instructionLabel);
        panel.add(guessField);
        panel.add(checkButton);
        panel.add(messageLabel);
        panel.add(attemptsLabel);
        JPanel bottomPanel= new JPanel();
        bottomPanel.add(newGameButton);
        add(panel,BorderLayout.CENTER);
        add(bottomPanel,BorderLayout.SOUTH);
        startNewGame();
        setVisible(true);
    }
    private void startNewGame(){
        number=random.nextInt(100)+1;
        attempts=0;
        guessField.setText("");
        guessField.setEditable(true);
        messageLabel.setText("Enter your first guess");
        attemptsLabel.setText("Attempts:0");
        guessField.requestFocusInWindow();
    }
    private void checkGuess(){
        String input= guessField.getText().trim();
        if (input.isEmpty()){
            messageLabel.setText("Please enter a number!!");
            return ;
        }
        int guess;
        try{
            guess=Integer.parseInt(input);
        }catch(NumberFormatException ex){
            messageLabel.setText("Enter a valid whole number!!");
            return ;
        }
        if(guess< 1 || guess>100){
            messageLabel.setText("Enter a number between 1 and 100");
            return ;
        }
        attempts++;
        attemptsLabel.setText("Attempts: "+ attempts);
        if(guess<number){
            messageLabel.setText("Too Low!Try Again");
        }else if(guess>number){
            messageLabel.setText("Too High!Try Again");
        }
        else{
            messageLabel.setText("Correct!You won in"+attempts+"attempts!");
            guessField.setEditable(false);
        }
        guessField.selectAll();
        guessField.requestFocusInWindow();
    }
    public static void main(String[] args){
        new NumberGuess();
    }
}
