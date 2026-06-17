package drag_and_drop;

import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import javax.swing.JPanel;



public class DragPanel extends JPanel {

    ImageIcon image= new ImageIcon();
    final int WIDTH = image.getIconWidth();
    final int HEIGHT = image.getIconHeight();
    Point imageCorner;
    Point prevPoint;

    DragPanel(){
        imageCorner = new Point(0,0);
        ClickListener clicklistener = new ClickListener();
        DragListener dragListener = new DragListener();
        this.addMouseListener(clicklistener);
        this.addMouseListener(dragListener);


    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        image.paintIcon(this, g, (int)imageCorner.getX(),(int) imageCorner.getY());

    }
    
}
