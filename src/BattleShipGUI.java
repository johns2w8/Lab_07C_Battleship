import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class BattleShipGUI extends JFrame
{
    private JPanel titlePanel, gamePanel, statusPanel, buttonPanel, bottomPanel;
    private JLabel titleLabel, totalHitLabel, totalMissLabel, strikesLabel, missesLabel;
    private JButton restartButton, quitButton;
    private JButton[][] boardButtons;
    private BattleShipGame game;
    private ImageIcon WaveTile, HitTile, MissTile;
    private static final int BOARD_SIZE = 10;
public BattleShipGUI()
{
    game = new BattleShipGame();
    setTitle("Battle Ship");
    setSize(600,650);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());
    WaveTile = new ImageIcon(getClass().getResource("/WaveTile.png"));
    HitTile = new ImageIcon(getClass().getResource("/HitTile.png"));
    MissTile = new ImageIcon(getClass().getResource("/MissTile.png"));
    WaveTile.setImage(WaveTile.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));
    HitTile.setImage(HitTile.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));
    MissTile.setImage(MissTile.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));

    createTitlePanel();
    add(titlePanel, BorderLayout.NORTH);

    createGamePanel();
    add(gamePanel, BorderLayout.CENTER);

    createBottomPanel();
    add(bottomPanel, BorderLayout.SOUTH);

    setVisible(true);
}

private void createTitlePanel()
{
    titlePanel = new JPanel();
    titleLabel = new JLabel("Battle Ship");
    titleLabel.setFont(new Font("Times New Romans", Font.BOLD, 20));
    titlePanel.add(titleLabel);
}

private void createGamePanel()
{
    gamePanel = new JPanel();
    gamePanel.setLayout(new GridLayout(BOARD_SIZE,BOARD_SIZE));
    boardButtons = new JButton[BOARD_SIZE][BOARD_SIZE];

    for(int row = 0; row < BOARD_SIZE; row++)
    {
        for(int col = 0; col < BOARD_SIZE; col++)
        {
            int r = row;
            int c = col;
            boardButtons[r][c] = new JButton();
            boardButtons[r][c].setIcon(WaveTile);
            boardButtons[row][col].setDisabledIcon(WaveTile);
            boardButtons[r][c].addActionListener(e -> {

                Boolean hit = game.processTurn(r, c);

                if(hit)
                {
                    boardButtons[r][c].setIcon(HitTile);
                    boardButtons[r][c].setDisabledIcon(HitTile);
                }
                else
                {
                    boardButtons[r][c].setIcon(MissTile);
                    boardButtons[r][c].setDisabledIcon(MissTile);
                }

                boardButtons[r][c].setEnabled(false);

                updateStats();

                if(game.getGameOver())
                {
                    disableBoard();
                    handleGameOver();
                }
            });
            gamePanel.add(boardButtons[r][c]);
        }
    }
}

private void createBottomPanel()
{
    bottomPanel = new JPanel();
    bottomPanel.setLayout(new BorderLayout());

    buttonPanel = new JPanel();
    quitButton = new JButton("Quit");
    restartButton = new JButton("Play New Game");
    buttonPanel.add(quitButton);
    buttonPanel.add(restartButton);
    bottomPanel.add(buttonPanel, BorderLayout.WEST);
    quitButton.addActionListener((ActionEvent ae) -> {
        int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    });
    restartButton.addActionListener((ActionEvent ae) -> {
        int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to start a new game?", "Confirm New Game", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, "Board Reset", "New Game", JOptionPane.INFORMATION_MESSAGE);
            restartGame();
        }
    });

    statusPanel = new JPanel();
    statusPanel.setLayout(new GridLayout(2, 2));
    totalHitLabel = new JLabel("Total Hits: 0/17");
    totalMissLabel = new JLabel("Total Misses: 0/83");
    strikesLabel = new JLabel("Strikes: 0" );
    missesLabel = new JLabel("Misses: ");
    statusPanel.add(totalHitLabel);
    statusPanel.add(totalMissLabel);
    statusPanel.add(strikesLabel);
    statusPanel.add(missesLabel);
    bottomPanel.add(statusPanel, BorderLayout.EAST);
}

    private void updateStats()
    {
        totalHitLabel.setText("Total Hits: " + game.getTotalHit() + "/17");
        totalMissLabel.setText("Total Misses: " + game.getTotalMiss() + "/83");
        missesLabel.setText("Misses: " + game.getMisses());
        strikesLabel.setText("Strikes: " + game.getStrikes());
    }

    private void handleGameOver()
    {
        String message = "";

        if(game.getTotalHit() >= 17)
        {
            message = "You win! Play again?";
        }
        else if(game.getStrikes() >= game.getMAX_STRIKES())
        {
            message = "You lose! Play again?";
        }

        int choice = JOptionPane.showConfirmDialog(this, message, "Game Over", JOptionPane.YES_NO_OPTION);

        if(choice == JOptionPane.YES_OPTION)
        {
            restartGame();
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Thanks for playing!", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }

    private void disableBoard()
    {
        for(int row = 0; row < 10; row++)
        {
            for(int col = 0; col < 10; col++)
            {
                boardButtons[row][col].setEnabled(false);
            }
        }
    }

    private void restartGame()
    {
        game = new BattleShipGame();

        for(int row = 0; row < 10; row++)
        {
            for(int col = 0; col < 10; col++)
            {
                boardButtons[row][col].setIcon(WaveTile);
                boardButtons[row][col].setDisabledIcon(WaveTile);
                boardButtons[row][col].setEnabled(true);
            }
        }

        updateStats();
    }

public static void main(String[] args)
{
    new BattleShipGUI();
}

}
