import java.awt.*;
import java.awt.event.*;

public class HotelBooking extends Frame implements ActionListener {
    Dialog dis;
    MenuBar mb;
    Menu room;
    MenuItem delux, superDelux, suite;
    Label l1, l2;
    Button b1;

    public HotelBooking() {
        setSize(500, 500);
        setTitle("Hotel Booking");
        setLayout(new FlowLayout());

        // 1. Setup Menu Bar and Menu Items
        mb = new MenuBar();
        room = new Menu("Rooms");

        delux = new MenuItem("Delux");
        superDelux = new MenuItem("Super Delux");
        suite = new MenuItem("Suite");

        // Register listeners for menu items
        delux.addActionListener(this);
        superDelux.addActionListener(this);
        suite.addActionListener(this);

        // Add items to menu, menu to bar, bar to frame
        room.add(delux);
        room.add(superDelux);
        room.add(suite);
        mb.add(room);
        setMenuBar(mb);

        // 2. Setup the Confirmation Dialog
        dis = new Dialog(this, "Booking Confirmed", true);
        dis.setSize(250, 150);
        dis.setLayout(new FlowLayout());

        l1 = new Label("Booking is confirmed for:");
        l2 = new Label("");
        b1 = new Button("OK");
        b1.addActionListener(this);

        // Add labels and OK button inside the Dialog
        dis.add(l1);
        dis.add(l2);
        dis.add(b1);

        // Close button for the main Frame
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        // Call setVisible(true) at the end after adding all components
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            // Hide the dialog when OK is clicked
            dis.setVisible(false);
        } else {
            // A room menu item was clicked: update label and show dialog
            l2.setText(e.getActionCommand());
            dis.setVisible(true);
        }
    }

    public static void main(String[] a) {
        new HotelBooking();
    }
}