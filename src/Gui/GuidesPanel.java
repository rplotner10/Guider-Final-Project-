package Gui;
import Models.Guide;
import Patterns.GuideObserver;
import Patterns.GuideRepository;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;


public class GuidesPanel extends JPanel implements GuideObserver {

    private GuideRepository repository;
    private JPanel guidesContainer;

    public GuidesPanel(GuideRepository repository) {

        this.repository = repository;

        // Register this panel as an observer
        repository.addObserver(this);

        // Set up the panel
        setLayout(new BorderLayout());

        // Container for displaying guides
        guidesContainer = new JPanel();
        guidesContainer.setLayout(new GridLayout(0, 1));

        // Add scrolling functionality
        JScrollPane scrollPane = new JScrollPane(guidesContainer);

        add(scrollPane, BorderLayout.CENTER);

        // Display existing guides
        update();
    }

    @Override
    public void update() {

        // Clear the existing guide display
        guidesContainer.removeAll();

        // Check whether any guides exist
        if (repository.getGuides().isEmpty()) {

            guidesContainer.add(new JLabel("No guides available yet."));
            } else {

            // Display every guide
            for (Guide guide : repository.getGuides()) {

                JLabel guideLabel = new JLabel(
                "<html><b>" + guide.getTitle() +
                "</b> - By " + guide.getAuthor() +
                "<br>" + guide.getDescription() +
                "</html>"
                );

                guidesContainer.add(guideLabel);
            }
        }

        // Refresh the display
        guidesContainer.revalidate();
        guidesContainer.repaint();
    }
}


