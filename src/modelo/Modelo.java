/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.Controlador;
import gfutria.Logic;
import java.util.ArrayList;

/**
 *
 * @author sg701-17
 */
public class Modelo extends Logic {
    
    private String[][] DCV;
    private int x, y;
    private Controlador ctrl;
    private ArrayList<String> pasos;
    
    public void Contr(Controlador ctrl) {
        this.ctrl = ctrl;
    }
    
    public Modelo() {
        pasos = new ArrayList();
        DCV = new String[30][30];
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 30; j++) {
                DCV[i][j] = "-";
            }
        }
    }
    
    public void putBE(int x, int y, String be) {
        DCV[x][y] = be;
        if (be.equals("B")) {
            this.x = x;
            this.y = y;
        }
        if (be.equals("E")) {
            ctrl.fin(x, y);
        }
    }
    
    @Override
    public Logic cloneObject(Logic logic) {
        Modelo clonDCV = new Modelo();
        clonDCV.setDCV(((Modelo) logic).cloneMatriz(((Modelo) logic).getDCV()));
        clonDCV.setX(((Modelo) logic).getX());
        clonDCV.setY(((Modelo) logic).getY());
        clonDCV.setPasos((ArrayList<String>) ((Modelo) logic).getPasos().clone());
        return (Logic) clonDCV;
    }
    
    public String[][] cloneMatriz(String[][] original) {
        String[][] clone = new String[original.length][original.length];
        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[i].length; j++) {
                clone[i][j] = original[i][j];
            }
        }
        return clone;
    }
    
    public void izquierda() {
        if (!pasos.isEmpty()) {
            if (pasos.get(pasos.size() - 1).equals("L")) {
                pasos.add("L");
                return;
            }
        }
        
        if (y - 1 < 0) {
            DCV[x][29] = "L";
            y = 29;
            pasos.add("L");
            return;
        }
        DCV[x][y - 1] = "L";
        y--;
        pasos.add("L");
    }
    
    public void derecha() {
        if (!pasos.isEmpty()) {
            if (pasos.get(pasos.size() - 1).equals("R")) {
                pasos.add("R");
                return;
            }
        }
        
        if (y + 1 > 29) {
            DCV[x][0] = "R";
            y = 0;
            pasos.add("R");
            return;
        }
        DCV[x][y + 1] = "R";
        y++;
        pasos.add("R");
        
    }
    
    public void arriba() {
        if (!pasos.isEmpty()) {
            if (pasos.get(pasos.size() - 1).equals("U")) {
                pasos.add("U");
                return;
            }
        }
        
        if (x - 1 < 0) {
            DCV[29][y] = "U";
            x = 29;
            pasos.add("U");
            return;
        }
        DCV[x - 1][y] = "U";
        x--;
        pasos.add("U");
    }
    
    public void abajo() {
        if (!pasos.isEmpty()) {
            if (pasos.get(pasos.size() - 1).equals("D")) {
                pasos.add("D");
                return;
            }
        }
        
        if (x + 1 > 29) {
            DCV[0][y] = "D";
            x = 0;
            pasos.add("D");
            return;
        }
        DCV[x + 1][y] = "D";
        x++;
        pasos.add("D");
    }
    
    @Override
    public String state() {
        return "( " + x + " , " + y + " )";
    }
    
    @Override
    public void action(int i) {
        switch (i) {
            case 1:
                arriba();
                break;
            case 2:
                abajo();
                break;
            case 3:
                izquierda();
                break;
            case 4:
                derecha();
                break;
        }
    }
    
    public String[][] getDCV() {
        return DCV;
    }
    
    public void setDCV(String[][] DCV) {
        this.DCV = DCV;
    }
    
    public int getX() {
        return x;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public int getY() {
        return y;
    }
    
    public void setY(int y) {
        this.y = y;
    }

    public Controlador getCtrl() {
        return ctrl;
    }

    public void setCtrl(Controlador ctrl) {
        this.ctrl = ctrl;
    }

    public ArrayList<String> getPasos() {
        return pasos;
    }

    public void setPasos(ArrayList<String> pasos) {
        this.pasos = pasos;
    }
    
    
}
