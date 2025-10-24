package interfaz;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controlador.Controlador;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Insets;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import static javax.swing.SwingConstants.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

public class PanelBotones extends JPanel implements ActionListener {

    // Atributos de la clase 	
    private JButton btnStart;
    private JButton btnRestart;
    private JTextPane textPane;
    private JScrollPane scrollPane;
    // Relaciones   
    private Controlador ctrl;

    /**
     * Constructor
     */
    public PanelBotones(Controlador ctrl, String title) {
        // ..............................................( T, L, B, R ).............................................
        setBorder(new CompoundBorder(new EmptyBorder(0, 0, 0, 0), new TitledBorder(title)));
        setLayout(null);

        // Integra el Controlador   
        this.ctrl = ctrl;

        // Instancia atributos de la clase  
        btnStart = new JButton("Start");
        btnStart.setBounds(80, 15, 75, 25);
        btnStart.setMargin(new Insets(0, 0, 0, 0));
        btnStart.addActionListener(this);
        add(btnStart);
        
        btnStart = new JButton("Restart");
        btnStart.setBounds(80, 50, 75, 25);
        btnStart.setMargin(new Insets(0, 0, 0, 0));
        btnStart.addActionListener(this);
        add(btnStart);
        
        textPane = new JTextPane();
        textPane.setEditable(false);
        textPane.setText("Pasos:");
        
        scrollPane = new JScrollPane(textPane);
        scrollPane.setBounds(10, 85, 210, 325);
        add(scrollPane);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Start")) {
            ctrl.start();
        }
        
        if (e.getActionCommand().equals("Restart")) {
            textPane.setText("Pasos:");
            ctrl.restart();
        }
    }

    public void actualizar(ArrayList<String> lst) {
        for (int i = 0; i < lst.size(); i++) {
            textPane.setText(textPane.getText()+"\n"+lst.get(i));
        }
    }
}
