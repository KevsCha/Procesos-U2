package segundo_ejercicio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProcessHandle procesoPadre = ProcessHandle.current();
        mostrarInfo(procesoPadre);
        String classpath = System.getProperty("java.class.path"); // Guarda la ruta del archivo compilado

        List<String> comando = List.of("java", "-cp", classpath, Ping.class.getName()); //Ping.class.getName obtiene el packete y nombre de la clase a ejecutar
        ProcessBuilder pb = new ProcessBuilder(comando);
        try {
            Process hijo = pb.start();
            ProcessHandle procesosHijo = hijo.toHandle();

            try(BufferedReader br = new BufferedReader(new InputStreamReader(hijo.getInputStream()))){
                String linea;
                while((linea = br.readLine()) != null)
                    System.out.println(linea);
            }

        }catch (IOException e){
            System.err.println("Error procesos hijo");
        }

    }
    private static void mostrarInfo(ProcessHandle proceso){
        ProcessHandle.Info info = proceso.info();

        System.out.println("PID: " + proceso.pid());
        System.out.println("  Comando: " + info.command().orElse("No disponible"));
        System.out.println("  Usuario: " + info.user().orElse("No disponible"));
        System.out.println("  Inicio:  " + info.startInstant().map(Object::toString).orElse("No disponible"));
    }
}
