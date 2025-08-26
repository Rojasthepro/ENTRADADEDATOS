package TALLERCOMPLETO.TALLER2;

import java.io.*;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) throws IOException {
        // Usa la ruta completa a elixir.bat
        ProcessBuilder pb = new ProcessBuilder(
            "C:\\ProgramData\\chocolatey\\lib\\elixir\\tools\\bin\\elixir.bat",
            "C:\\Users\\Admin\\OneDrive\\Escritorio\\POO3\\TALLER2\\Mayuscula.exs"
        );
        Process process = pb.start();

        // Enviar mensaje a Elixir
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()));
        writer.write("Hola mundo\n");
        writer.flush();

        // Leer respuesta de Elixir
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String respuesta = reader.readLine();

        // Mostrar la respuesta en un JOptionPane
        JOptionPane.showMessageDialog(null, "Respuesta de Elixir: " + respuesta);

        writer.close();
        reader.close();
    }
}
