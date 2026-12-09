package Gui;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JFrame;
import Patterns.GuideRepository;
import Patterns.GuideServiceProxy;
import java.awt.BorderLayout;
import javax.swing.SwingConstants;


public class MainGUI extends JFrame {

    private JLabel pageLabel;
    private GuideRepository repository;
    private GuideServiceProxy guideService;


    //Constructor
    public MainGUI(){

        setTitle("Guider - Lobby");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Center the window on the screen
        setLocationRelativeTo(null);

        //Initialize the repository and service proxy
        repository = new GuideRepository();
        guideService = new GuideServiceProxy(repository);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        //Navigation panel at the top
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new FlowLayout());

        //Navigation buttons
        JButton homeButton = new JButton("Home 🏠 ");
        JButton browseButton = new JButton("Browse Guides 🔎 ");
        JButton createButton = new JButton("Create Guide 🔨 ");
        JButton settingsButton = new JButton("Settings ⚙️");

        //Navigation button actions
        navigationPanel.add(homeButton);
        navigationPanel.add(browseButton);
        navigationPanel.add(createButton);
        navigationPanel.add(settingsButton);

        //Add the navigation panel to the main panel
        mainPanel.add(navigationPanel, BorderLayout.NORTH);

        //Create the central page display
        pageLabel = new JLabel("Welcome to Guider!", SwingConstants.CENTER);
        pageLabel.setFont(new Font("Arial", Font.BOLD, 28));
        //Create the central content area
        JPanel contentPanel = new JPanel(new BorderLayout());

        //Add the welcome message
        pageLabel = new JLabel("Welcome to Guider!", SwingConstants.CENTER);
        pageLabel.setFont(new Font("Arial", Font.BOLD, 28));

        contentPanel.add(pageLabel, BorderLayout.CENTER);

        //Add content area to main panel
        mainPanel.add(contentPanel, BorderLayout.CENTER);


        //Action listeners----------------------------------------------
        homeButton.addActionListener(e -> {
        contentPanel.removeAll();

        pageLabel.setText("Welcome to Guider!");
        contentPanel.add(pageLabel, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
        });

        browseButton.addActionListener(e -> {

        //Remove the current screen
        contentPanel.removeAll();

        //Display the guide browser
        GuidesPanel guidesPanel = new GuidesPanel(repository);
        contentPanel.add(guidesPanel, BorderLayout.CENTER);

        //Refresh screen
        contentPanel.revalidate();
        contentPanel.repaint();
        });

        createButton.addActionListener(e -> {
        pageLabel.setText("Create a New Guide");
        });

        settingsButton.addActionListener(e -> {
        pageLabel.setText("Guider Settings");
        });

        //Add the main panel to the frame
        add(mainPanel);
        setVisible(true);
    }


}
