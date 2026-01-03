import java.awt.*;
import java.awt.event.*;
class Calculator extends Frame implements TextListener,ActionListener{
    double val1=0,val2=0,res=0;
    String operator="";
    boolean flag=true;
    Button one,two,three,four,five,six,seven,eight,nine,zero,sqr,factorial,mod,AC,div,mul,sub,add,sum,deci;
    Button[] numbtns=new Button[10];
    TextField tf;
    
    public void textfield(){
         tf=new TextField();
        tf.setBounds(25,60,445,50);
        tf.setBackground(Color.white);
        tf.setForeground(Color.black);
          Font textf = new Font("Serif", Font.PLAIN, 38);
          tf.setFont(textf);
        add(tf);
    }
    
    public void btns(){
        Font btnfont=new Font("Roboto",Font.BOLD,30);

        nine=new Button("9");
        eight=new Button("8");
        seven=new Button("7");
        six=new Button("6");
        five=new Button("5");
        four=new Button("4");
        three=new Button("3");
        two=new Button("2");
        one=new Button("1");
        sqr=new Button("x²");
        factorial=new Button("x!");
        mod=new Button("%");
        AC=new Button("AC");
        div=new Button("÷");
        mul=new Button("x");
        sub=new Button("-");
        add=new Button("+");
        sum=new Button("=");
        deci=new Button(".");
        zero=new Button("0");
        
        sqr.setBounds(50,150,80,70);
        factorial.setBounds(150,150,80,70);
        mod.setBounds(250,150,80,70);
        AC.setBounds(350,150,80,70);
        seven.setBounds(50,240,80,70);
        eight.setBounds(150,240,80,70);
        nine.setBounds(250,240,80,70);
        div.setBounds(350,240,80,70);
        four.setBounds(50,330,80,70);
        five.setBounds(150,330,80,70);
        six.setBounds(250,330,80,70);
        mul.setBounds(350,330,80,70);
        one.setBounds(50,420,80,70);
        two.setBounds(150,420,80,70);
        three.setBounds(250,420,80,70);
        sub.setBounds(350,420,80,70);
        deci.setBounds(50,510,80,70);
        zero.setBounds(150,510,80,70);
        sum.setBounds(250,510,80,70);
        add.setBounds(350,510,80,70);
        
        Button[] ops = {
            sqr,factorial, mod,AC,div,deci,mul,add,sub,sum
        };
        
        numbtns[0]=zero;
        numbtns[1]=one;
        numbtns[2]=two;
        numbtns[3]=three;
        numbtns[4]=four;
        numbtns[5]=five;
        numbtns[6]=six;
        numbtns[7]=seven;
        numbtns[8]=eight;
        numbtns[9]=nine;

        for (Button b : ops) {
            b.setForeground(Color. WHITE);
            b.setFont(btnfont);
            b.addActionListener(this);
            add(b);
        }
        for (Button b : numbtns) {
            b.setBackground(Color.lightGray);
            b.setForeground(new Color(255, 100, 50));
            b.setFont(btnfont);
            b.addActionListener(this);
            add(b);
        }
    }
   
    Calculator(){
        setLayout(null);
        setVisible(true);
        setBounds(0,0,500,650);
        this.setTitle("Calculator");
        this.setBackground(new Color(255, 100, 50));
        textfield();
        btns();
        this.addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }

    public void textValueChanged(TextEvent e){

    }
    
    public void actionPerformed(ActionEvent ae){
        for(int i=0;i<10;i++){
            if(ae.getSource()==numbtns[i]){
                tf.setText(tf.getText().concat(String.valueOf(i)));
            }
        }
        if(ae.getSource()==deci && !tf.getText().contains(".")){
            tf.setText(tf.getText().concat(String.valueOf(".")));
        }
        if(ae.getSource()==add){
            val1=Double.parseDouble(tf.getText());
            operator="+";
            tf.setText("");
        }
        if(ae.getSource()==sub){
            String text = tf.getText();

            if (text.isEmpty()) {
            tf.setText("-");
            return;
            }

            val1=Double.parseDouble(tf. getText());
            operator="-";
            tf.setText("");
        }
        if(ae.getSource()==mul){
            val1=Double.parseDouble(tf.getText());
            operator="*";
            tf.setText("");
        }
        if(ae. getSource()==div){
            val1=Double.parseDouble(tf.getText());
            operator="/";
            tf.setText("");
        }
        if(ae. getSource()==mod){
            val1=Double.parseDouble(tf.getText());
            operator="%";
            tf.setText("");
        }
        if(ae. getSource()==sqr){
            double num=Double.parseDouble(tf.getText());
            double result=num*num;
            tf.setText(String.valueOf(result));
            val1=result;
        }
        if(ae. getSource()==factorial){
            int num=Integer.parseInt(tf.getText());
            if(num<0){
                tf.setText("Math Error");
                return;
            }
            int fact=1;
            for(int i=1;i<=num;i++){
                fact*=i;
            }
            tf.setText(String.valueOf(fact));
            val1=fact;
        }
        if(ae.getSource()==AC){
            tf.setText("");
            val1=0;
            val2=0;
            res=0;
            operator="";
        }
        if(ae.getSource()==sum){
            val2=Double. parseDouble(tf.getText());
            switch (operator) {
                case "+" :
                    res=val1+val2;
                    break;
                case "-" :
                    res=val1-val2;
                    break;
                case "/" : 
                    if(val2==0){
                        tf.setText("Error: Division by Zero");
                        return;
                    }
                    res=val1/val2;
                    break;
                case "*" : 
                    res=val1*val2;
                    break;
                case "%" :
                    if(val2==0){
                        tf.setText("Error: Division by Zero");
                        return;
                    }
                    res=val1%val2;
                    break;
           
                default :
                    break;
            }
            tf.setText(String.valueOf(res));
            val1=res;
        }
    }
    
    public static void main(String[] args) {
        new Calculator();
    }
}