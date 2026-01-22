package frontend;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import backend.Functionality;

public class MainPanel extends JPanel implements ActionListener {
    private final JLabel titJLabel;
    private final JLabel principalLabel;
    private final JLabel rateLabel;
    private final JLabel monthsLabel;
    private final JLabel resultLabel;
    private final JTextField jTextField1, jTextField2, jTextField3, jTextField4;
    private final JButton jButton;
    private final Functionality functionality;
    public MainPanel(){
        setBackground(Color.LIGHT_GRAY);
        setLayout(null);
        setBounds(0, 0, 800, 600);

        functionality = new Functionality();

        // title 

        titJLabel = new JLabel("Loan EMI Calculator");
        titJLabel.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 23));
        titJLabel.setBounds(275, -59, 300, 200);
        titJLabel.setForeground(Color.DARK_GRAY);
        titJLabel.setVisible(true);

        add(titJLabel);

        // other labels

        principalLabel = new JLabel("Enter you're principal anoumt : ");
        principalLabel.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 15));
        principalLabel.setBounds(125, 35, 600, 200);
        principalLabel.setForeground(Color.DARK_GRAY);
        principalLabel.setVisible(true);

        add(principalLabel);

        rateLabel = new JLabel("Enter rate of intrest amount : ");
        rateLabel.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 15));
        rateLabel.setBounds(125, 155, 600, 200);
        rateLabel.setForeground(Color.DARK_GRAY);
        rateLabel.setVisible(true);

        add(rateLabel);

        monthsLabel = new JLabel("Enter rate of intrest amount : ");
        monthsLabel.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 15));
        monthsLabel.setBounds(125, 285, 600, 200);
        monthsLabel.setForeground(Color.DARK_GRAY);
        monthsLabel.setVisible(true);

        add(monthsLabel);

        resultLabel = new JLabel("Calculated EMI : ");
        resultLabel.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 15));
        resultLabel.setBounds(125, 395, 600, 200);
        resultLabel.setForeground(Color.DARK_GRAY);
        resultLabel.setVisible(true);

        add(resultLabel);

        // text fields

        jTextField1 = new JTextField();
        jTextField1.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 13));
        jTextField1.setBounds(465, 123, 200, 17);
        jTextField1.setForeground(Color.lightGray);
        jTextField1.setBackground(Color.darkGray);
        jTextField1.setVisible(true);

        add(jTextField1);

        jTextField2 = new JTextField();
        jTextField2.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 13));
        jTextField2.setBounds(465, 245, 200, 17);
        jTextField2.setForeground(Color.lightGray);
        jTextField2.setBackground(Color.darkGray);
        jTextField2.setVisible(true);

        add(jTextField2);

        jTextField3 = new JTextField();
        jTextField3.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 13));
        jTextField3.setBounds(465, 375, 200, 17);
        jTextField3.setForeground(Color.lightGray);
        jTextField3.setBackground(Color.darkGray);
        jTextField3.setVisible(true);

        add(jTextField3);

        jTextField4 = new JTextField();
        jTextField4.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 13));
        jTextField4.setBounds(465, 490, 200, 17);
        jTextField4.setForeground(Color.lightGray);
        jTextField4.setBackground(Color.darkGray);
        jTextField4.setVisible(true);

        add(jTextField4);

        // calculate button 

        jButton = new JButton("Calculate EMI");
        jButton.setFont(new Font("Verdana", Font.ROMAN_BASELINE, 15));
        jButton.setBounds(275, 559, 200, 30);
        jButton.setForeground(Color.lightGray);
        jButton.setBackground(Color.darkGray);
        jButton.setVisible(true);
        jButton.addActionListener(this);

        add(jButton);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String principal = jTextField1.getText();
        String rate = jTextField2.getText();
        String month = jTextField3.getText();

        String result = functionality.emiCalculate(principal, rate, month);

        jTextField4.setText(result);
    }
}
