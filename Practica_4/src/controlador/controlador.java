package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import modelo.modelo;
import vista.vista;
public class controlador implements ActionListener {
    modelo m;
    vista v;
    public controlador(modelo m, vista v) {
        this.m = m;
        this.v = v;
        v.btnBuscar.addActionListener(this);
        v.btnGuardar.addActionListener(this);
        m.leerArchivo();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == v.btnGuardar){
            String texto = v.txtArchivo.getText();
            m.guardarArchivo(texto);
        }
        if(e.getSource() == v.btnBuscar){
            m.leerArchivo();
            String er = v.txtER.getText();
            ArrayList<String> datos = m.buscar(er);
            v.modelo.clear();
            for(String x : datos){
                v.modelo.addElement(x);
            }
            v.txtCantidad.setText("" + datos.size());
        }
    }
}