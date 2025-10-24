/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import gfutria.SearchStateSpaces;
import interfaz.*;
import java.util.ArrayList;
import modelo.Modelo;

/**
 *
 * @author User
 */
public class Controlador {

    private PanelGrilla pnlGrilla;
    private PanelBotones pnlBotones;
    private Modelo modelo;
    private int x, y;

    // Constructor  
    public Controlador() {
        modelo = new Modelo();
    }

    public void conectar(PanelGrilla pnlGrilla, PanelBotones pnlBotones) {
        this.pnlGrilla = pnlGrilla;
        this.pnlBotones = pnlBotones;
        modelo.Contr(this);
    }

    public void putBE(int x, int y, String be) {
        modelo.putBE(x, y, be);
    }

    public void fin(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String estadoFinal() {
        return "( " + x + " , " + y + " )";
    }

    public void start() {
        SearchStateSpaces sss;
        ArrayList<String> lst;

        sss = new SearchStateSpaces(estadoFinal(), modelo, 4);
        lst = sss.solve();
        
        pnlGrilla.actualizar(lst);
        pnlBotones.actualizar(lst);
    }

    public void restart() {
        pnlGrilla.restart();
    }
}
