package TALLERCOMPLETO.TALLER4;

import java.io.*;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) throws Exception {
        String nombre = JOptionPane.showInputDialog(null, "Nombre del empleado:");
        String horasStr = JOptionPane.showInputDialog(null, "Horas trabajadas:");
        String valorStr = JOptionPane.showInputDialog(null, "Valor por hora:");

        // Validar entrada
        if (nombre == null || nombre.trim().isEmpty() ||
            horasStr == null || horasStr.trim().isEmpty() ||
            valorStr == null || valorStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debes ingresar todos los datos.");
            return;
        }

        // Llamar a Elixir
        ProcessBuilder pb = new ProcessBuilder(
            "C:\\ProgramData\\chocolatey\\lib\\elixir\\tools\\bin\\elixir.bat",
            "C:\\Users\\Admin\\OneDrive\\Escritorio\\POO3\\TALLER4\\CalcularSalario.exs"
        );
        Process process = pb.start();

        // Enviar los datos a Elixir
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()));
        writer.write(nombre + "," + horasStr + "," + valorStr + "\n");
        writer.flush();
        writer.close(); 

        // Leer la respuesta de Elixir
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder respuesta = new StringBuilder();
        String linea;
        while ((linea = reader.readLine()) != null) {
            respuesta.append(linea).append("\n");
        }

        // Mostrar el resultado
        JOptionPane.showMessageDialog(null, respuesta.toString().trim());

        reader.close();
    }
}