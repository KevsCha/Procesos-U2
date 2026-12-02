package tercer_ejercicio;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Navegador {
    public static void main(String[] args) {
        //pedir al usuario una direccion web
        //abrir navegador  y pasarle la web y que se abra
        //temportizador de 5 seg y se cierra la ventana

        System.out.println("Introduce una direccion web\nEjemplo: 'www.google.com'");
        Scanner sc = new Scanner(System.in);
        String sitio = sc.next();
        String ruta = "C:\\Program Files\\Mozilla Firefox\\firefox.exe";
        List<String> comando = List.of(ruta , sitio);

        ProcessBuilder pb = new ProcessBuilder(comando);

        try {
            Process web = pb.start();
            for (int i = 5; i >= 1; i--) {
                System.out.println(i + (i > 1 ? "... ": "\n"));
                try {
                    Thread.sleep(1000);
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                    System.out.println("\nCuenta atrás interrumpida.");
                    return;
                }
            }
            web.toHandle().descendants().forEach(ProcessHandle::destroyForcibly);
            //descendants() --> Metodo que devuelve descendienctes del process, un Stream de ProcessHandle
            //foreach() --> recorre cada processHandle y le aplica el metodo destroyForcibly
            web.waitFor();
            //waitfor() --> bloquea a mi hilo actual... MAIN para darle tiempo a web que termine su tarea
            boolean terminado = web.isAlive();
            if(!terminado) {
                System.out.println("Se cerro el proceso con exito");
                System.exit(0);
            }else {
                System.err.println("Error al cerra el proceso");
                System.exit(1);
            }

        }catch (IOException e){
            e.getMessage();
            System.err.println("Error al abrir el sitio web");
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            System.err.println("Espera interrumpida al cerrar el proceso");
        }

    }
}
