import javax.swing.JFrame;

import frontend.MainPanel;

public class App extends JFrame {
    App(){
        setTitle("Loan EMI Calculator");
        setBounds(350, 100, 800, 635);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);
        new MainPanel().setVisible(true);
        add(new MainPanel());
        setVisible(true);
    }
    public static void main(String[] args) throws Exception {
        new App();
    }
}
