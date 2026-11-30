import java.awt.*;
import java.awt.event.*;
public class KeyPressCounter extends Frame implements KeyListener {
    Label l;
    TextField t;
    int count = 0;
    public KeyPressCounter(){
        setSize(500,500);
        setTitle("Counter");

        setLayout(new FlowLayout());
        l = new Label("Counter : ");
        add(l);

        t = new TextField(count+"");
        t.setEditable(false);
        add(t);

        t.addKeyListener(this);
        addKeyListener(this);

        setVisible(true);
    }
    public void keyPressed(KeyEvent k){
        if(k.getKeyCode() == k.VK_UP){
            count++;
            String tt = count+"";
            t.setText(tt);
        }
        else if(k.getKeyCode() == k.VK_DOWN){
            count++;
            String tt = count+"";
            t.setText(tt);
        }
        else if(k.getKeyCode() == k.VK_LEFT){
            count++;
            String tt = count+"";
            t.setText(tt);
        }
        else if(k.getKeyCode() == k.VK_RIGHT){
            count++;
            String tt = count+"";
            t.setText(tt);
        }
    }
    public void keyReleased(KeyEvent k){}
    public void keyTyped(KeyEvent k){}
    public static void main(String[] args) {
        new KeyPressCounter();
    }
}