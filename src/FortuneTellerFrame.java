import javax.swing.*;
import java.util.Random;
import java.awt.*;


public class FortuneTellerFrame extends JFrame
{

    private JTextArea fortuneArea;
    private JButton readFortuneButton;

    private JButton quitButton;

    private String [] fortunes =
            {"A mysterious surprise is coming your way, probably in a group project.",
                    "You will soon find money in a pocket you forgot existed.",
                    "Your future is bright, but maybe still submit the assignment early.",
                    "A snack attack is in your near future.",
                    "Someone will compliment you when you least expect it.",
                    "You will survive the week, mostly through caffeine and determination.",
                    "Good luck follows you, but so does laundry.",
                    "A nap would solve at least three of your current problems.",
                    "You are closer to success than your unread emails suggest.",
                    "A lucky break is coming, but do not ignore your alarm clock.",
                    "Your next good idea will happen at an inconvenient time.",
                    "You will laugh very soon, probably at something stupid.",
                    "Fortune says yes. Bank account says maybe.",
                    "The stars support your dreams, but they recommend better sleep too."
            };
    private Random random = new Random();
    private int lastFortuneIndex = -1;

    public FortuneTellerFrame()
    {
        setTitle("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout( new BorderLayout());

        createTopPanel();
        createMiddlePanel();
        createBottomPanel();

        setFrameSizeAndLocation();
        setVisible(true);
    }
    private void createTopPanel()
    {
        JPanel topPanel = new JPanel();
        ImageIcon icon = new ImageIcon("fortune.png");
        JLabel titleLabel = new JLabel("Fortune Teller", icon, JLabel.CENTER);


        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);

        titleLabel.setFont(new Font("Serif", Font.BOLD, 40));

        topPanel.add(titleLabel);
        add(topPanel, BorderLayout.NORTH);
    }

    private void createMiddlePanel()
    {
        JPanel middlePanel = new JPanel(new BorderLayout());

        fortuneArea = new JTextArea(12,40);
        fortuneArea.setEditable(false);
        fortuneArea.setLineWrap(true);
        fortuneArea.setWrapStyleWord(true);
        fortuneArea.setFont(new Font("Serif", Font.PLAIN, 20));

        JScrollPane scrollPane = new JScrollPane(fortuneArea);
        middlePanel.add(scrollPane, BorderLayout.CENTER);
        add(middlePanel, BorderLayout.CENTER);
    }

    private void createBottomPanel()
    {
        JPanel bottomPanel = new JPanel();
        readFortuneButton = new JButton("Read My Fortune!");
        quitButton = new JButton("Quit");

        readFortuneButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        quitButton.setFont(new Font("SansSerif", Font.BOLD, 20));

        readFortuneButton.addActionListener(e -> showFortune());
        quitButton.addActionListener(e -> System.exit(0));

        bottomPanel.add(readFortuneButton);
        bottomPanel.add(quitButton);
        add(bottomPanel, BorderLayout.SOUTH);

    }
    private void showFortune()
    {
        int newIndex;

        do
        {
            newIndex = random.nextInt(fortunes.length);
        }while(newIndex == lastFortuneIndex);

        lastFortuneIndex = newIndex;
        fortuneArea.append(fortunes[newIndex] + "\n");
    }
    private void setFrameSizeAndLocation()
    {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int width = (int)(screenSize.width * 0.75);
        int height = (int)(screenSize.height * 0.75);

        setSize(width, height);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new FortuneTellerFrame());
    }
}
