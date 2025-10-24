/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interfaz;

import controlador.Controlador;
import java.util.Scanner;
import javax.swing.JFrame;
import modelo.Modelo;

/**
 *
 * @author User
 */
public class Test extends JFrame {

    private PanelGrilla pnlGrilla;
    private PanelBotones pnlBotones;
    private Controlador ctrl;

    public Test(Controlador ctrl) {
        setTitle("Direction Change Variation");
        getContentPane()
                .setLayout(null);

        // Enlaza el controlador	  
        this.ctrl = ctrl;
        pnlGrilla = new PanelGrilla(ctrl);
        pnlGrilla.setBounds(10, 10, 930, 930);

        pnlBotones = new PanelBotones(ctrl, "");
        pnlBotones.setBounds(950, 10, 230, 400);

        getContentPane().add(pnlGrilla);
        getContentPane().add(pnlBotones);

        setSize(1205, 1000);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        ctrl.conectar(pnlGrilla, pnlBotones);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Controlador ctrl = new Controlador();
        InterfazApp frmMain = new InterfazApp(ctrl);
        frmMain.setVisible(true);
        Scanner in = new Scanner(System.in);
        Modelo torres;
        int opc;

        torres = new Modelo();
        

        while (true) {
            System.out.println("ingrese la opcion\n"
                    + "1. arriba\n"
                    + "2. abajo\n"
                    + "3. izquierda\n"
                    + "4. derecha");
            opc = in.nextInt();
            switch (opc) {
                case 1:
                    torres.action(1);
                    System.out.println("U"+torres.state());
                    break;
                case 2:
                    torres.action(2);
                    System.out.println("D"+torres.state());
                    break;
                case 3:
                    torres.action(3);
                    System.out.println("L"+torres.state());
                    break;
                case 4:
                    torres.action(4);
                    System.out.println("R"+torres.state());
                    break;
            }
        }
    }

}
