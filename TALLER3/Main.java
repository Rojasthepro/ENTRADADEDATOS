package TALLERCOMPLETO.TALLER3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) throws Exception {
        String palabra = JOptionPane.showInputDialog(null, "Escribe una palabra:");

        // Llamar al script de Elixir
        ProcessBuilder pb = new ProcessBuilder(
            "C:\\ProgramData\\chocolatey\\lib\\elixir\\tools\\bin\\elixir.bat",
            "C:\\Users\\Admin\\OneDrive\\Escritorio\\POO3\\TALLER3\\ParaContarLetras.exs"
        );
        Process process = pb.start();

        // Enviar la palabra a Elixir
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()));
        writer.write(palabra + "\n");
        writer.flush();

        // Leer la respuesta de Elixir
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String respuesta = reader.readLine();

        // Mostrar la cantidad de letras
        JOptionPane.showMessageDialog(null, "Cantidad de letras: " + respuesta);

        writer.close();
        reader.close();
    }
    
}
