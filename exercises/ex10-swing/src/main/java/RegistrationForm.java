import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Run {@code main} to see the two labelled text fields stacked vertically,
 * with the "Submit" and "Cancel" buttons centred beneath them.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  /**
   * Builds the form panel with separate sections for fields and buttons.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel fields = new JPanel(new GridBagLayout());
    GridBagConstraints cell = new GridBagConstraints();
    cell.anchor = GridBagConstraints.LINE_START;
    cell.insets = new Insets(3, 4, 3, 4);
    cell.gridx = 0;
    cell.gridy = 0;
    fields.add(new JLabel("First name:"), cell);
    cell.gridx = 1;
    fields.add(new JTextField(12), cell);
    cell.gridx = 0;
    cell.gridy = 1;
    fields.add(new JLabel("Last name:"), cell);
    cell.gridx = 1;
    fields.add(new JTextField(12), cell);

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));

    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
    panel.add(fields, BorderLayout.CENTER);
    panel.add(buttons, BorderLayout.SOUTH);
    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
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
