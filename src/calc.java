import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class calc extends JFrame implements ActionListener {
    JTextField textField;
    JButton b1, b2, b3, b4, b5, b6, b7, b8, b9, b0;
    JButton bAdd, bSub, bMul, bDiv, bEq, bClr, bDec;
    double num1, num2, result;
    char operator;
    boolean lastWasEquals = false;


    public calc(GridLayout gridLayout){
        setTitle("calculator");
        setSize(200,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        textField = new JTextField();
        textField.setEditable(false);
        textField.setPreferredSize(new Dimension(200, 60));
        add(textField, BorderLayout.NORTH);
        
        GridLayout buttonLayout = new GridLayout(4,4,5,5);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(buttonLayout);
        add(buttonPanel, BorderLayout.CENTER);
        
        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        b7 = new JButton("7");
        b8 = new JButton("8");         
        b9 = new JButton("9");
        b0 = new JButton("0");
        bAdd = new JButton("+");
        bSub = new JButton("-");
        bMul = new JButton("x");
        bDiv = new JButton("/");
        bEq = new JButton("=");
        bClr = new JButton("C");
        bDec = new JButton(".");
        
        bEq.setPreferredSize(new Dimension(200, 60));
        
        buttonPanel.add(b7);
        buttonPanel.add(b8);
        buttonPanel.add(b9);
        buttonPanel.add(bDiv);
        buttonPanel.add(b4);
        buttonPanel.add(b5);
        buttonPanel.add(b6);
        buttonPanel.add(bMul);
        buttonPanel.add(b1);
        buttonPanel.add(b2);
        buttonPanel.add(b3);
        buttonPanel.add(bSub);
        buttonPanel.add(bDec);
        buttonPanel.add(b0);
        buttonPanel.add(bClr);
        buttonPanel.add(bAdd);
        
        add(bEq, BorderLayout.SOUTH);
        
        
        b0.addActionListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        bAdd.addActionListener(this);
        bSub.addActionListener(this);
        bMul.addActionListener(this);
        bDiv.addActionListener(this);
        bEq.addActionListener(this);
        bClr.addActionListener(this);
        bDec.addActionListener(this);
        
        setVisible(true);
       

    }   

       


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1){
            textField.setText(textField.getText().concat("1"));
        }

        else if(e.getSource() == b2){
            textField.setText(textField.getText().concat("2"));
        }

        else if(e.getSource() == b3){
            textField.setText(textField.getText().concat("3"));
        }

        else if(e.getSource() == b4){
            textField.setText(textField.getText().concat("4"));
        }

        else if(e.getSource() == b5){
            textField.setText(textField.getText().concat("5"));
        }

        else if(e.getSource() == b6){
            textField.setText(textField.getText().concat("6"));
        }

        else if(e.getSource() == b7){
            textField.setText(textField.getText().concat("7"));
        }

        else if(e.getSource() == b8){
            textField.setText(textField.getText().concat("8"));
        }

        else if(e.getSource() == b9){
            textField.setText(textField.getText().concat("9"));
        }

        else if(e.getSource() == b0){
            textField.setText(textField.getText().concat("0"));
        }   

        else if(e.getSource() == bDec){
            if(!textField.getText().contains(".")){
                textField.setText(textField.getText().concat("."));
            }
            else{
                textField.setText("invalid : multiple decimals");
                num1 = 0;
                num2 = 0;
                operator = '\0';
            }
        }   

        else if (e.getSource() == bClr){
            textField.setText("");
        }

        else if (e.getSource() == bAdd){
            if(!textField.getText().isEmpty()){
                num1 = Double.parseDouble(textField.getText());
            }
            operator = '+';
            textField.setText("");
            lastWasEquals = false;
        }

        else if (e.getSource() == bSub){
            if(!textField.getText().isEmpty()){
                num1 = Double.parseDouble(textField.getText());
            }
            operator = '-';
            textField.setText("");
            lastWasEquals = false;
        }

        else if (e.getSource() == bMul){
            if(!textField.getText().isEmpty()){
                num1 = Double.parseDouble(textField.getText());
            }
            operator = '*';
            textField.setText("");
            lastWasEquals = false;
        }

        else if (e.getSource() == bDiv){
            if(!textField.getText().isEmpty()){
                num1 = Double.parseDouble(textField.getText());
            }
            operator = '/';
            textField.setText("");
            lastWasEquals = false;
        }

        else if (e.getSource() == bEq){
            if(!textField.getText().isEmpty() && !lastWasEquals){
                num2 = Double.parseDouble(textField.getText());

                switch(operator){
                    case '+':
                        result = num1 + num2;
                        break;
                    case '-':
                        result = num1 - num2;
                        break;
                    case '*':
                        result = num1 * num2;
                        break;
                    case '/':
                        if(num2==0){
                            textField.setText("Error: Div by 0");
                            return;
                        }
                        else{
                        result = num1 / num2;
                        }
                        break;
                }
                textField.setText(String.valueOf(result));
                num1 = result;
                lastWasEquals = true;
            } else if(!lastWasEquals) {
                textField.setText(String.valueOf(num1));
                lastWasEquals = true;
            }
        }   

    }

    public static void main(String[] args) {
        new calc(new GridLayout());
    }

}

