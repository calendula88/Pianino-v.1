package main;

import java.awt.Dimension;
import java.awt.GridBagLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import main.util.CustomGridBagConstraints;

public class MainFrame extends JFrame {
    private Piano piano;
    
    public MainFrame() {
        super("Virtual Piano v1");
        piano = new Piano();
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.add(piano, new CustomGridBagConstraints(0, 1));
        
        add(panel);
        
        setSize(500, 300);
        setMinimumSize(new Dimension(450, 250));
        setResizable(false);
        setLocationByPlatform(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}