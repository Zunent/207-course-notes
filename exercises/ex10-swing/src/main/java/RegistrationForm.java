import java.awt.FlowLayout;
import javax.swing.*;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window. Right now every component is
 * crammed into a single row. Rearrange the components in {@link #buildForm()} —
 * using nested panels and layout managers (see 4.2) — so the window matches the
 * target screenshot in the notes: the two labelled text fields stacked
 * vertically, with the "Submit" and "Cancel" buttons centred in a row beneath
 * them.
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
   * Builds the form panel. Change the layout here — the components you need are
   * all present, but they are arranged in a single row rather than stacked.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel topPanel = new JPanel(new FlowLayout());
    topPanel.add(new JLabel("First name:"));
    topPanel.add(new JTextField(12));

    JPanel bottomPanel = new JPanel(new FlowLayout());
    bottomPanel.add(new JLabel("Last name:"));
    bottomPanel.add(new JTextField(12));

    JPanel confirmationPanel = new JPanel(new FlowLayout());
    confirmationPanel.add(new JButton("Submit"));
    confirmationPanel.add(new JButton("Cancel"));

    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

    mainPanel.add(topPanel);
    mainPanel.add(bottomPanel);
    mainPanel.add(confirmationPanel);

    return mainPanel;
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
