package interfaz;

import controlador.Controlador;
import gfutria.SearchStateSpaces;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.JFrame;
import modelo.Modelo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author sg701-17
 */
public class InterfazApp extends JFrame {

    private PanelGrilla pnlGrilla;
    private PanelBotones pnlBotones;
    private Controlador ctrl;

    public InterfazApp(Controlador ctrl) {
        setTitle("Direction Change Variation");
        getContentPane()
                .setLayout(null);

        // Enlaza el controlador	  
        this.ctrl = ctrl;
        pnlGrilla = new PanelGrilla(ctrl);
        pnlGrilla.setBounds(10, 10, 930, 930);

        pnlBotones = new PanelBotones(ctrl, "");
        pnlBotones.setBounds(950, 10, 230, 425);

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
    public static void main(String[] args) throws FileNotFoundException {
        Controlador ctrl=new Controlador();
        InterfazApp frmMain = new InterfazApp(ctrl);
        frmMain.setVisible(true);
    }
}
