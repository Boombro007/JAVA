import java.awt.*;
import java.awt.event.*;

public class CalculatorInstructor extends Frame
        implements ActionListener {

    MenuBar mb;
    Menu operations, help;

    MenuItem add, sub, mul, div;
    MenuItem about, instructions;

    CalculatorInstructor() {
        setTitle("Calculator");
        setSize(400, 300);
        setLayout(new FlowLayout());

        mb = new MenuBar();

        operations = new Menu("Operations");
        help = new Menu("Help");

        add = new MenuItem("Add");
        sub = new MenuItem("Subtract");
        mul = new MenuItem("Multiply");
        div = new MenuItem("Divide");

        about = new MenuItem("About");
        instructions = new MenuItem("Instructions");

        operations.add(add);
        operations.add(sub);
        operations.add(mul);
        operations.add(div);

        help.add(about);
        help.add(instructions);

        mb.add(operations);
        mb.add(help);

        setMenuBar(mb);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        about.addActionListener(this);
        instructions.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        if(op.equals("About")) {
            showMessage("About",
                "Simple AWT Calculator");
        }
        else if(op.equals("Instructions")) {
            showMessage("Instructions",
                "Select an operation and enter two numbers.");
        }
        else {
            calculate(op);
        }
    }

    void calculate(String op) {

        Dialog d = new Dialog(this, op, true);
        d.setSize(350, 220);
        d.setLayout(new GridLayout(4, 2));

        TextField t1 = new TextField();
        TextField t2 = new TextField();

        Button b = new Button("Calculate");
        Label result = new Label("Result: ");

        d.add(new Label("First Number:"));
        d.add(t1);

        d.add(new Label("Second Number:"));
        d.add(t2);

        d.add(b);
        d.add(result);

        b.addActionListener(e -> {
            try {
                double a = Double.parseDouble(
                    t1.getText());

                double c = Double.parseDouble(
                    t2.getText());

                double ans = 0;

                switch(op) {
                    case "Add":
                        ans = a + c;
                        break;

                    case "Subtract":
                        ans = a - c;
                        break;

                    case "Multiply":
                        ans = a * c;
                        break;

                    case "Divide":
                        if(c == 0) {
                            result.setText(
                                "Cannot divide by zero");
                            return;
                        }

                        ans = a / c;
                        break;
                }

                result.setText("Result: " + ans);
            }
            catch(NumberFormatException ex) {
                result.setText("Invalid input");
            }
        });

        Button close = new Button("Close");
        d.add(close);

        close.addActionListener(e -> d.dispose());

        d.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                d.dispose();
            }
        });

        d.setVisible(true);
    }

    void showMessage(String title, String msg) {

        Dialog d = new Dialog(this, title, true);

        d.setSize(420, 120);
        d.setLayout(new FlowLayout());

        Label l = new Label(msg);
        Button b = new Button("OK");

        d.add(l);
        d.add(b);

        b.addActionListener(e -> d.dispose());

        d.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                d.dispose();
            }
        });

        d.setVisible(true);
    }

    public static void main(String[] args) {
        new CalculatorInstructor();
    }
}