import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class Main {
    public static void main(String[] args) {
        String[] currencies = {"RUB", "USD", "EUR", "KZT"};
        double[] ratesToRub = {1.0, 95.0, 103.0, 0.19};

        JFrame frame = new JFrame("Конвертер валют");
        frame.setLayout(new FlowLayout());

        final JTextField inputField = new JTextField("1000", 8);
        final JComboBox<String> fromCombo = new JComboBox<String>(currencies);
        final JButton convertButton = new JButton("=");
        final JComboBox<String> toCombo = new JComboBox<String>(currencies);
        toCombo.setSelectedIndex(1);
        final JTextField resultField = new JTextField(10);
        resultField.setEditable(false);

        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(inputField.getText().trim().replace(',', '.'));
                    int from = fromCombo.getSelectedIndex();
                    int to = toCombo.getSelectedIndex();
                    double result = amount * ratesToRub[from] / ratesToRub[to];
                    resultField.setText(String.format("%.2f", result));
                } catch (NumberFormatException ex) {
                    resultField.setText("Ошибка");
                }
            }
        });

        frame.add(inputField);
        frame.add(fromCombo);
        frame.add(convertButton);
        frame.add(toCombo);
        frame.add(resultField);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(480, 100);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
