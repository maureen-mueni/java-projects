import javax.swing.*;
import java.awt.event.*;

public class StudentSwing extends JFrame implements ActionListener {
    JTextField nameField;
    JButton button;
    JLabel label;

    StudentSwing() {
        setTitle("Student App");

        label = new JLabel("Enter your name:");
        nameField = new JTextField();
        button = new JButton("Submit");

        label.setBounds(30, 30, 150, 30);
        nameField.setBounds(180, 30, 150, 30);
        button.setBounds(120, 80, 100, 30);

        button.addActionListener(this);

        add(label);
        add(nameField);
        add(button);

        setSize(350, 200);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        JOptionPane.showMessageDialog(this, "Hello, " + name + "!");
    }

    public static void main(String[] args) {
        new StudentSwing();
    }
}
