package interfaz;

import java.awt.event.*;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.border.*;
import controlador.Controlador;
import java.util.ArrayList;

public class PanelGrilla extends JPanel {
    // Constantes

    private static final String begin = "data/rojo.jpg";
    private static final String end = "data/azuljpg";

    // Atributos de la clase 		
    private JLabel lblMundo[][];

    // Relaciones   
    private Controlador ctrl;

    /**
     * Constructor
     */
    public PanelGrilla(Controlador ctrl) {
        // ..............................................( T, L, B, R ).............................................
        setBorder(new CompoundBorder(new EmptyBorder(0, 0, 0, 0), new TitledBorder("")));
        setLayout(new GridLayout(30, 30));

        // Enlaza el Controlador y el Panle de Simulación
        this.ctrl = ctrl;

        // Instancia atributos de la clase   
        lblMundo = new JLabel[30][30];

        // Agrega los atributos al panel   
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                lblMundo[i][j] = new JLabel("");
                lblMundo[i][j].setBorder(new CompoundBorder(new EmptyBorder(0, 0, 0, 0), new TitledBorder("")));
                lblMundo[i][j].setHorizontalAlignment(JLabel.CENTER);
                lblMundo[i][j].setVerticalAlignment(JLabel.CENTER);
                lblMundo[i][j].setEnabled(true);
                lblMundo[i][j].addMouseListener(new LabelClicMouse(i, j, lblMundo[i][j], ctrl, this));
                add(lblMundo[i][j]);
            }
        }
    }

    public void actualizar(ArrayList<String> lst) {
        if (!lst.isEmpty()) {
            for (int i = 0; i < lst.size(); i++) {
                String split[] = lst.get(i).split(" ");
                switch (split[0]) {
                    case "A1":
                        lblMundo[Integer.parseInt(split[3])][Integer.parseInt(split[5])].setText("U");
                        break;
                    case "A2":
                        lblMundo[Integer.parseInt(split[3])][Integer.parseInt(split[5])].setText("D");
                        break;
                    case "A3":
                        lblMundo[Integer.parseInt(split[3])][Integer.parseInt(split[5])].setText("L");
                        break;
                    case "A4":
                        lblMundo[Integer.parseInt(split[3])][Integer.parseInt(split[5])].setText("R");
                        break;
                }
            }
        }
    }

    public void restart() {
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                lblMundo[i][j].setText("");
                lblMundo[i][j].setIcon(null);
            }
        }
    }

}

/**
 * Controlador de eventos del Mouse
 *
 * @author Giovanni Fajardo Utria
 */
class LabelClicMouse extends MouseAdapter {

    private static final String begin = "data/rojo.jpg";
    private static final String end = "data/azul.jpg";

    private JLabel label;
    private Controlador ctrl;
    private int x, y;
    private ImageIcon imgBegin;
    private ImageIcon imgEnd;

    public LabelClicMouse(int x, int y, JLabel label, Controlador ctrl, PanelGrilla pnlMundo) {
        this.label = label;
        this.ctrl = ctrl;
        this.x = x;
        this.y = y;
        this.imgBegin = new ImageIcon(begin);
        this.imgEnd = new ImageIcon(end);
    }

    public void mouseClicked(MouseEvent evento) {
        if (evento.isMetaDown()) { // boton derecho del raton 
            if ((label.getText()).equals("") && label.getIcon() == null) {
                label.setIcon(imgEnd);
                ctrl.putBE(x, y, "E");
            } else if (label.getIcon() != imgBegin) {
                label.setIcon(null);
                ctrl.putBE(x, y, "-");
            }
        } else {
            if (evento.isAltDown()) { // boton medio del raton
            } else { // boton izquierdo 
                if ((label.getText()).equals("") && label.getIcon() == null) {
                    label.setIcon(imgBegin);
                    ctrl.putBE(x, y, "B");
                } else if (label.getIcon() != imgEnd) {
                    label.setIcon(null);
                    ctrl.putBE(x, y, "-");
                }
            }
        }
    }
}
