import java.awt.*;
import java.awt.event.*;
public class KeyPressCounter extends Frame implements KeyListener {
    Label l;
    TextField t;
    int up = 0,right = 0,left = 0,down = 0;
    public KeyPressCounter(){
        setSize(500,500);
        setTitle("Counter");

        setLayout(new FlowLayout());
        l = new Label("UP : 0 ,DOWN : 0 ,LEFT : 0 ,RIGHT : 0");
        add(l);

        addKeyListener(this);
        setVisible(true);
    }
    public void keyPressed(KeyEvent k){
        if(k.getKeyCode() == k.VK_UP){
            up++;
        }
        else if(k.getKeyCode() == k.VK_DOWN){
            down++;
        }
        else if(k.getKeyCode() == k.VK_LEFT){
            left++;
        }
        else if(k.getKeyCode() == k.VK_RIGHT){
            right++;
        }
        l.setText("UP : " + up + "DOWN : " + down + "RIGHT : "+ right + "LEFT : " + left);
    }
    public void keyReleased(KeyEvent k){}
    public void keyTyped(KeyEvent k){}
    public static void main(String[] args) {
        new KeyPressCounter();
    }
}