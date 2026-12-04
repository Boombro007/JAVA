import java.awt.*;
import java.awt.event.*;
public class StringCHecker extends Frame implements ActionListener {
    TextField t1,t2;
    Button b1;
    public StringCHecker(){
        setSize(500,500);
        setTitle("String compare");
        setVisible(true);

        setLayout(null);

        Label l1 = new Label("Enter a string : ");
        l1.setBounds(120,140,100,30);
        add(l1);

        t1 = new TextField("");
        t1.setBounds(240,140,100,30);
        add(t1);

        Label l2 = new Label("Result : ");
        l2.setBounds(120,240,100,30);
        add(l2);

        t2 = new TextField("");
        t2.setBounds(240,240,100,30);
        t2.setEditable(false);
        add(t2);

        b1 = new Button("Compare");
        b1.setBounds(200,340,100,30);
        b1.addActionListener(this);
        add(b1);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }   
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == b1){
            String s = t1.getText();
            String eq = new StringBuilder(s).reverse().toString();
            if(s.equals(eq)){
                t2.setText("Equals");
            }
            else{
                t2.setText("Not Equal");
            }
        }
    }
    public static void main(String [] a){
        new StringCHecker();
    }
}