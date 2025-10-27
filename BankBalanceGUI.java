
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankBalanceGUI extends JFrame {
    private final BankAccount account = new BankAccount();
    private final JLabel balanceLabel = new JLabel("$0.00");
    private final JTextField inputField = new JTextField(10);

    public BankBalanceGUI() {
        setTitle("Bank Balance");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                JOptionPane.showMessageDialog(
                        BankBalanceGUI.this,
                        "Remaining balance: $" + String.format("%.2f", account.getBalance()),
                        "Exit",
                        JOptionPane.INFORMATION_MESSAGE
                );
                dispose();
                System.exit(0);
            }
        });

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Current Balance");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));

        balanceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        balanceLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));

        JPanel amountPanel = new JPanel(new FlowLayout());
        amountPanel.add(new JLabel("Amount:"));
        amountPanel.add(inputField);

        JButton setStart = new JButton("Set Starting Balance");
        JButton show = new JButton("Show Balance");
        JButton deposit = new JButton("Deposit");
        JButton withdraw = new JButton("Withdraw");

        setStart.addActionListener(e -> {
            try {
                double v = Double.parseDouble(inputField.getText());
                if (v < 0) {
                    JOptionPane.showMessageDialog(this, "Enter a non-negative amount");
                    return;
                }
                account.setBalance(v);
                balanceLabel.setText("$" + String.format("%.2f", account.getBalance()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number");
            }
        });

        show.addActionListener(e ->
                balanceLabel.setText("$" + String.format("%.2f", account.getBalance()))
        );

        deposit.addActionListener(e -> {
            try {
                double v = Double.parseDouble(inputField.getText());
                if (v < 0) {
                    JOptionPane.showMessageDialog(this, "Enter a non-negative amount");
                    return;
                }
                account.deposit(v);
                balanceLabel.setText("$" + String.format("%.2f", account.getBalance()));
                inputField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number");
            }
        });

        withdraw.addActionListener(e -> {
            try {
                double v = Double.parseDouble(inputField.getText());
                if (v < 0) {
                    JOptionPane.showMessageDialog(this, "Enter a non-negative amount");
                    return;
                }
                if (!account.withdraw(v)) {
                    JOptionPane.showMessageDialog(this, "Insufficient funds");
                    return;
                }
                balanceLabel.setText("$" + String.format("%.2f", account.getBalance()));
                inputField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number");
            }
        });

        panel.add(title);
        panel.add(balanceLabel);
        panel.add(amountPanel);
        panel.add(deposit);
        panel.add(withdraw);

        JPanel bottom = new JPanel(new FlowLayout());
        bottom.add(setStart);
        bottom.add(show);

        add(panel, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankBalanceGUI().setVisible(true));
    }
}
