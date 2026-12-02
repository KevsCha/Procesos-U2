package primer_ejercicio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        ProcessHandle procesoPadre = ProcessHandle.current();
        mostrarInfo(procesoPadre);

        String classpath = System.getProperty("java.class.path");


        System.out.println("Aqui info del: " + classpath);
        System.out.println("Aqui la clase: " + Main.class.getPackageName());
        System.out.println("Aqui la clase: " + Pid.class.getName());

        ProcessBuilder pb  = new ProcessBuilder("java", "-cp", classpath, Pid.class.getName());//Prepara el comando

        try {
            Process hijo = pb.start(); // Ejecuta un proceso y te da la referencia del proceso para controlarlo
            ProcessHandle handleHijo = hijo.toHandle(); //para ver metadatos
            mostrarInfo(handleHijo);

            try(BufferedReader br = new BufferedReader(new InputStreamReader(hijo.getInputStream()))){
                String linea;
                while((linea = br.readLine()) != null){
                    System.out.println(linea);
                }
            }

            int codigoSalida = hijo.waitFor();
            System.out.println("\n[PADRE] Proceso hijo terminado con código: " + codigoSalida);
        }catch (IOException e){
            System.err.println("Error al lanzar proceso hijo: " + e.getMessage());
        }catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Espera interrumpida en el padre.");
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
