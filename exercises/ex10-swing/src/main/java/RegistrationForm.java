import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class RegistrationForm {

    public static JPanel buildForm() {

        JPanel root = new JPanel(new BorderLayout(0, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel fieldsPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        fieldsPanel.add(new JLabel("First name:"));
        fieldsPanel.add(new JTextField(12));
        fieldsPanel.add(new JLabel("Last name:"));
        fieldsPanel.add(new JTextField(12));

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonsPanel.add(new JButton("Submit"));
        buttonsPanel.add(new JButton("Cancel"));

        root.add(fieldsPanel, BorderLayout.CENTER);
        root.add(buttonsPanel, BorderLayout.SOUTH);

        return root;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> {
                    JFrame frame = new JFrame("Registration");
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.setContentPane(buildForm());
                    frame.pack();
                    frame.setVisible(true);
                });
    }
}