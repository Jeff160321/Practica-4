package main;
import controlador.controlador;
import modelo.modelo;
import vista.vista;
public class main {
    public static void main(String[] args) {
        modelo m = new modelo();
        vista v = new vista();
        controlador c = new controlador(m, v);
        v.setVisible(true);
    }
}