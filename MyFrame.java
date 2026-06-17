package drag_and_drop;

import javax.swing.JFrame;

public class MyFrame extends JFrame {

    DragPanel dragpanel = new DragPanel();

    MyFrame(){
        this.add(dragpanel);
        this.setTitle("Drag & Drop");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500,500);



        this.setLayout(null);
        this.setVisible(true);


    }
    
}
