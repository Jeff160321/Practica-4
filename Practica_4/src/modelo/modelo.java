package modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class modelo {
    String texto = ""; 
    public void leerArchivo() {
        texto = "";
        try {
            BufferedReader br = new BufferedReader( new FileReader("practica04/archivo.txt"));
            String linea;
            while ((linea = br.readLine()) != null) {
                texto += linea + "\n";
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
    public void guardarArchivo(String contenido) {
        try {
            FileWriter fw =new FileWriter("practica04/archivo.txt");
            fw.write(contenido);
            fw.close();
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
    public ArrayList<String> buscar(String er) {
        ArrayList<String> lista = new ArrayList<>();
        Pattern p = Pattern.compile(er);
        Matcher m = p.matcher(texto);
        while (m.find()) {
            lista.add(m.group());
        }
        return lista;
    }
}