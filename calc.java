import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculator implements ActionListener
{
    boolean isOperatorClicked=fasle; 
    String oldValue;
    JFrame jf; 
    JLabel displayLabel;
    JButton sevenButton, eightButton, nineButton, fourButton, fiveButton, sixButton, oneButton, twoButton, threeButton, dotButton, equalButton, zeroButton, divButton, mulButton, minusButton, plusButton, clearButton;

    public Calculator()
    {
        jf=new JFrame("Calculator");
        jf.setLayout(null);
        jf.setSize(600, 600);
        jf.setLocation(300,150);

        displayLabel=new JLabel();
        displayLabel.setBounds(30, 50, 540, 40);
        displayLabel.setBackground(Color.gray);
        displayLabel.setOpaque(true);
        displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayLabel.setForeground(Color.white);
        jf.add(displayLabel);

        sevenButton=new JButton("7");
        sevenButton.setBounds(30,130,80,80);
        sevenButton.addActionListener(this);
        jf.add(sevenButton);
        

        eightButton=new JButton("8");
        eightButton.setBounds(130,130,80,80);
        eightButton.addActionListener(this);
        jf.add(eightButton);

        nineButton=new JButton("9");
        nineButton.setBounds(230,130,80,80);
        nineButton.addActionListener(this);
        jf.add(nineButton);

        fourButton=new JButton("4");
        fourButton.setBounds(30,230,80,80);
        fourButton.addActionListener(this);
        jf.add(fourButton);

        fiveButton=new JButton("5");
        fiveButton.setBounds(130,230,80,80);
        fiveButton.addActionListener(this);
        jf.add(fiveButton);

        sixButton=new JButton("6");
        sixButton.setBounds(230,230,80,80);
        sixButton.addActionListener(this);
        jf.add(sixButton);

        oneButton=new JButton("1");
        oneButton.setBounds(30,330,80,80);
        oneButton.addActionListener(this);
        jf.add(oneButton);

        
        twoButton=new JButton("2");
        twoButton.setBounds(130,330,80,80);
        twoButton.addActionListener(this);
        jf.add(twoButton);


       threeButton=new JButton("3");
        threeButton.setBounds(230,330,80,80);
        threeButton.addActionListener(this);
        jf.add(threeButton);

        dotButton=new JButton(".");
        dotButton.setBounds(30,430,80,80);
        dotButton.addActionListener(this);
        jf.add(dotButton);

     zeroButton=new JButton("0");
       zeroButton.setBounds(130,430,80,80);
       zeroButton.addActionListener(this);
        jf.add(zeroButton);

        equalButton=new JButton("=");
        equalButton.setBounds(230,430,80,80);
        equalButton.addActionListener(this);
        jf.add(equalButton);

       divButton=new JButton("/");
        divButton.setBounds(330,130,80,80);
        divButton.addActionListener(this);
        jf.add(divButton);

       mulButton=new JButton("x");
        mulButton.setBounds(330,230,80,80);
        mulButton.addActionListener(this);
        jf.add(mulButton);

      minusButton=new JButton("-");
        minusButton.setBounds(330,330,80,80);
        minusButton.addActionListener(this);
        jf.add(minusButton);

    plusButton=new JButton("+");
       plusButton.setBounds(330,430,80,80);
       plusButton.addActionListener(this);
        jf.add(plusButton);

        clearButton=new JButton("clear");
        clearButton.setBounds(430,430,80,80);
        clearButton.addActionListener(this);
        jf.add(clearButton);


        jf.setVisible(true);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public static void main(String[] args)
    {
        new Calculator();
    }

    public void actionPerformed(ActionEvent e)
    {
       
        if(e.getSource()== sevenButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("7");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"7");
            }     
        }


        if(e.getSource()== eightButtonButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("8");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"8");
            }     
        }

       if(e.getSource()== nineButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("9");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"9");
            }     
        }

        if(e.getSource()== fourButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("4");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"4");
            }     
        }

        if(e.getSource()== sevenButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("5");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"5");
            }     
        }

        if(e.getSource()== sixButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("6");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"6");
            }     
        }

       if(e.getSource()== oneButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("1");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"1");
            }     
        }

        if(e.getSource()== twoButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("2");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"2");
            }     
        }

        if(e.getSource()== threeButton)
        {
            if(isOperatorClicked) 
            {
                displayLabel.setText("3");
                isOperatorClicked=fasle;
            } else
            {
                displayLabel.setText(displayLabel.getText()+"3");
            }     
        }

        else if(e.getSource()== dotButton)
        {
            displayLabel.setText(displayLabel.getText()+".");
        }
        else if(e.getSource()== zeroButton)
        {
            displayLabel.setText(displayLabel.getText()+"0");
        }
        else if(e.getSource()== equalButton)
        {
            String newValue=displayLabel.getText();
            float oldValueF=Float.parseFloat(oldValue);
            float newValueF=Float.parseFloat(newValue);
            float result=oldValueF+newValue;
            displayLabel.setText(result+"");
        }
        else if(e.getSource()== divButton)
        {
           // displayLabel.setText(displayLabel.getText()+"/");
        }
        else if(e.getSource()== mulButton)
        {
            //displayLabel.setText(displayLabel.getText()+"x");
        }
        else if(e.getSource()== minusButton)
        {
            //displayLabel.setText(displayLabel.getText()+"-");
        }
        else if(e.getSource()== plusButton)
        {
            //displayLabel.setText(displayLabel.getText()+"+");
            isOperatorClicked=true;
            oldValue=displayLabel.getText();
        }
        else if(e.getSource()== clearButton)
        {
            displayLabel.setText("");
        }
        
    }

}