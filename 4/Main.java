import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;

class CountryInformation {
    static String[] COUNTRIES = {
        "Россия", "Германия", "Габон", "Украина",
        "Португалия", "Италия", "Испания", "Сенегал"
    };

    static String[] INFORMATION = {
        "Информация о России",
        "А это информация о Германии",
        "Здесь информация об африканской стране Габон",
        "А здесь наши соседи - украинцы",
        "Еще одна европейская страна - Португалия",
        "Наконец, Италия",
        "Информация о чемпионах мира и Европы по футболу - Испании",
        "Еще одна африканская страна - Сенегал"
    };
}

class BoxListener implements ActionListener {
    JComboBox<String> box;
    JTextArea area;

    BoxListener(JComboBox<String> box, JTextArea area) {
        this.box = box;
        this.area = area;
    }

    public void actionPerformed(ActionEvent e) {
        int index = box.getSelectedIndex();
        area.setText(CountryInformation.INFORMATION[index]);
    }
}

class CheckListener implements ActionListener {
    ArrayList<JComponent> components = new ArrayList<JComponent>();

    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < components.size(); i++) {
            JComponent comp = components.get(i);
            comp.setEnabled(!comp.isEnabled());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        JFrame frame1 = new JFrame("Это моё окно 1");
        frame1.setLocation(60, 60);
        frame1.setSize(430, 260);
        frame1.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame1.setLayout(new BorderLayout());

        JComboBox<String> box = new JComboBox<String>(CountryInformation.COUNTRIES);
        JTextArea area = new JTextArea();
        area.setText("Выберите страну");
        area.setEditable(false);

        BoxListener myListener = new BoxListener(box, area);
        box.addActionListener(myListener);

        frame1.add(box, BorderLayout.SOUTH);
        frame1.add(area, BorderLayout.CENTER);
        frame1.setVisible(true);

        JFrame frame2 = new JFrame("Это моё окно 2");
        frame2.setLocation(510, 60);
        frame2.setSize(380, 220);
        frame2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame2.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1));
        frame2.add(panel, BorderLayout.NORTH);

        JCheckBox check = new JCheckBox("Не использовать данные по умолчанию");
        JTextField name = new JTextField("Введите имя:");
        JTextField sname = new JTextField("Введите фамилию:");

        ButtonGroup group = new ButtonGroup();
        JRadioButton mrb = new JRadioButton("Мужской");
        JRadioButton frb = new JRadioButton("Женский");
        group.add(mrb);
        group.add(frb);

        panel.add(check);
        panel.add(name);
        panel.add(sname);
        panel.add(mrb);
        panel.add(frb);

        CheckListener listener = new CheckListener();
        listener.components.add(name);
        listener.components.add(sname);
        listener.components.add(mrb);
        listener.components.add(frb);
        check.addActionListener(listener);
        frame2.setVisible(true);

        JFrame frame3 = new JFrame("Это моё окно 3");
        frame3.setLocation(60, 340);
        frame3.setSize(430, 120);
        frame3.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame3.setLayout(new BorderLayout());

        final JTextField greetInput = new JTextField();
        final JTextField greeting = new JTextField();

        greetInput.addCaretListener(new CaretListener() {
            public void caretUpdate(CaretEvent e) {
                greeting.setText("Привет, " + greetInput.getText() + "!");
            }
        });

        frame3.add(greetInput, BorderLayout.NORTH);
        frame3.add(greeting, BorderLayout.CENTER);
        frame3.setVisible(true);

        JFrame frame4 = new JFrame("Это моё окно 4");
        frame4.setLocation(510, 340);
        frame4.setSize(420, 130);
        frame4.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame4.setLayout(new GridLayout(3, 2, 5, 5));

        final JTextField strInput = new JTextField();
        final JTextField strLen = new JTextField();
        final JTextField strType = new JTextField();
        strLen.setEditable(false);
        strType.setEditable(false);

        strInput.addCaretListener(new CaretListener() {
            public void caretUpdate(CaretEvent e) {
                int len = strInput.getText().length();
                strLen.setText("" + len);
                Color color;
                if (len <= 5) {
                    strType.setText("Короткая");
                    color = Color.GREEN;
                } else if (len <= 10) {
                    strType.setText("Нормальная");
                    color = Color.YELLOW;
                } else {
                    strType.setText("Длинная");
                    color = Color.RED;
                }
                strInput.setBackground(color);
                strLen.setBackground(color);
                strType.setBackground(color);
            }
        });

        frame4.add(new JLabel("Введите строку сюда:"));
        frame4.add(strInput);
        frame4.add(new JLabel("Длина строки:"));
        frame4.add(strLen);
        frame4.add(new JLabel("Характеристика строки:"));
        frame4.add(strType);
        frame4.setVisible(true);
    }
}
