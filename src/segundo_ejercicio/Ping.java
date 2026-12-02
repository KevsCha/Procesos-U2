package segundo_ejercicio;

import java.util.Objects;
import java.util.Optional;
import java.util.Scanner;

public class Ping {
    public static void main(String[] args) {
        String os = System.getProperty("os.name");
        Scanner sc = new Scanner(System.in);

        long pid;
        System.out.println("Introduce el PID de un proceso: ");
        pid = sc.nextLong();

        Optional<ProcessHandle> op = ProcessHandle.of(pid);
        if (op.isPresent()){
            ProcessHandle ph = op.get();
            mostrarInfo(ph);
            System.out.println("Quieres finalizar este proceso?? \ny or n");
            String respuesta = sc.next();
            if ("y".equals(respuesta)){
                if(ph.destroy()){
                    System.out.println("se detuvo el proceso");
                    System.exit(0);
                }
            }
        }else{
            System.err.println("No existe el proceso");
            System.exit(1);
        }
    }

    private static void mostrarInfo(ProcessHandle ph){
        ProcessHandle.Info info = ph.info();

        System.out.println("Proceso esta vivo: " + ph.isAlive());
        System.out.println("PID proceso: " + ph.pid());
        System.out.println(" Comando: " + info.command().orElse("No disponible"));
        System.out.println(" Usuario " + info.user().orElse("No disponible"));
        System.out.println(" Cuando arranco: " + info.startInstant().map(Objects::toString).orElse("No disponible"));
    }
}
