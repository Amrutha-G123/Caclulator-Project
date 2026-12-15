import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculator implements ActionListener
{
    boolean isOperatorClicked = false;
    String oldValue = "";
    String operator = "";
    JFrame jf;
    JLabel displayLabel;
    JButton sevenButton, eightButton, nineButton, fourButton, fiveButton, sixButton, oneButton, twoButton, threeButton, dotButton, equalButton, zeroButton, divButton, mulButton, minusButton, plusButton, clearButton;

    public Calculator()
    {
        jf = new JFrame("Calculator");
        jf.setLayout(null);
        jf.setSize(600, 600);
        jf.setLocation(300, 150);

        displayLabel = new JLabel();
        displayLabel.setBounds(30, 50, 540, 40);
        displayLabel.setBackground(Color.gray);
        displayLabel.setOpaque(true);
        displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayLabel.setForeground(Color.white);
        jf.add(displayLabel);

        sevenButton = new JButton("7");
        sevenButton.setBounds(30, 130, 80, 80);
        sevenButton.addActionListener(this);
        jf.add(sevenButton);

        eightButton = new JButton("8");
        eightButton.setBounds(130, 130, 80, 80);
        eightButton.addActionListener(this);
        jf.add(eightButton);

        nineButton = new JButton("9");
        nineButton.setBounds(230, 130, 80, 80);
        nineButton.addActionListener(this);
        jf.add(nineButton);

        fourButton = new JButton("4");
        fourButton.setBounds(30, 230, 80, 80);
        fourButton.addActionListener(this);
        jf.add(fourButton);

        fiveButton = new JButton("5");
        fiveButton.setBounds(130, 230, 80, 80);
        fiveButton.addActionListener(this);
        jf.add(fiveButton);

        sixButton = new JButton("6");
        sixButton.setBounds(230, 230, 80, 80);
        sixButton.addActionListener(this);
        jf.add(sixButton);

        oneButton = new JButton("1");
        oneButton.setBounds(30, 330, 80, 80);
        oneButton.addActionListener(this);
        jf.add(oneButton);

        twoButton = new JButton("2");
        twoButton.setBounds(130, 330, 80, 80);
        twoButton.addActionListener(this);
        jf.add(twoButton);

        threeButton = new JButton("3");
        threeButton.setBounds(230, 330, 80, 80);
        threeButton.addActionListener(this);
        jf.add(threeButton);

        dotButton = new JButton(".");
        dotButton.setBounds(30, 430, 80, 80);
        dotButton.addActionListener(this);
        jf.add(dotButton);

        zeroButton = new JButton("0");
        zeroButton.setBounds(130, 430, 80, 80);
        zeroButton.addActionListener(this);
        jf.add(zeroButton);

        equalButton = new JButton("=");
        equalButton.setBounds(230, 430, 80, 80);
        equalButton.addActionListener(this);
        jf.add(equalButton);

        divButton = new JButton("/");
        divButton.setBounds(330, 130, 80, 80);
        divButton.addActionListener(this);
        jf.add(divButton);

        mulButton = new JButton("x");
        mulButton.setBounds(330, 230, 80, 80);
        mulButton.addActionListener(this);
        jf.add(mulButton);

        minusButton = new JButton("-");
        minusButton.setBounds(330, 330, 80, 80);
        minusButton.addActionListener(this);
        jf.add(minusButton);

        plusButton = new JButton("+");
        plusButton.setBounds(330, 430, 80, 80);
        plusButton.addActionListener(this);
        jf.add(plusButton);

        clearButton = new JButton("clear");
        clearButton.setBounds(430, 430, 80, 80);
        clearButton.addActionListener(this);
        jf.add(clearButton);

        jf.setVisible(true);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args)
    {
        new Calculator();
    }

    private void appendDigit(String digit)
    {
        if (isOperatorClicked)
        {
            displayLabel.setText(digit);
            isOperatorClicked = false;
        }
        else
        {
            displayLabel.setText(displayLabel.getText() + digit);
        }
    }

    private void setOperator(String op)
    {
        if (displayLabel.getText().isEmpty()) return;
        oldValue = displayLabel.getText();
        operator = op;
        isOperatorClicked = true;
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == zeroButton)       appendDigit("0");
        else if (e.getSource() == oneButton)   appendDigit("1");
        else if (e.getSource() == twoButton)   appendDigit("2");
        else if (e.getSource() == threeButton) appendDigit("3");
        else if (e.getSource() == fourButton)  appendDigit("4");
        else if (e.getSource() == fiveButton)  appendDigit("5");
        else if (e.getSource() == sixButton)   appendDigit("6");
        else if (e.getSource() == sevenButton) appendDigit("7");
        else if (e.getSource() == eightButton) appendDigit("8");
        else if (e.getSource() == nineButton)  appendDigit("9");

        else if (e.getSource() == dotButton)
        {
            if (isOperatorClicked)
            {
                displayLabel.setText("0.");
                isOperatorClicked = false;
            }
            else if (!displayLabel.getText().contains("."))
            {
                displayLabel.setText(displayLabel.getText() + ".");
            }
        }

        else if (e.getSource() == plusButton)  setOperator("+");
        else if (e.getSource() == minusButton) setOperator("-");
        else if (e.getSource() == mulButton)   setOperator("x");
        else if (e.getSource() == divButton)   setOperator("/");

        else if (e.getSource() == equalButton)
        {
            String newValue = displayLabel.getText();

            if (oldValue.isEmpty() || newValue.isEmpty() || operator.isEmpty())
            {
                return;
            }

            float oldValueF = Float.parseFloat(oldValue);
            float newValueF = Float.parseFloat(newValue);
            float result = 0;

            switch (operator)
            {
                case "+": result = oldValueF + newValueF; break;
                case "-": result = oldValueF - newValueF; break;
                case "x": result = oldValueF * newValueF; break;
                case "/":
                    if (newValueF == 0)
                    {
                        displayLabel.setText("Error");
                        oldValue = "";
                        operator = "";
                        isOperatorClicked = true;
                        return;
                    }
                    result = oldValueF / newValueF;
                    break;
            }

            // show 5 instead of 5.0 for whole numbers
            if (result == (int) result)
                displayLabel.setText(String.valueOf((int) result));
            else
                displayLabel.setText(String.valueOf(result));

            oldValue = "";
            operator = "";
            isOperatorClicked = true;   // next digit starts a new number
        }

        else if (e.getSource() == clearButton)
        {
            displayLabel.setText("");
            oldValue = "";
            operator = "";
            isOperatorClicked = false;
        }
    }
}