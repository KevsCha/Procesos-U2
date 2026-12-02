package primer_ejercicio;


import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class Pid {
    public static void main(String[] args) {
        ProcessHandle proceso = ProcessHandle.current();
        long pid = proceso.pid();
        System.out.println("Ejecutando otra clase");
        ejecutarComando(pid);
    }

    private static void ejecutarComando(long id){
        String so = System.getProperty("os.name").toLowerCase();
        List<String> comando = null;

        if (so.contains("win")){
            comando = List.of(
                    "powershell",
                    "-NoProfile",
                    "-Command",
                    "Get-Process -Id " + id +
                    " | Select-Object Id,ProcessName, StartTime,Path | Format-Table -AutoSize"
            );
        } else {
            comando = List.of(
                    "ps",
                    "-p"+
                    id+
                    "-o",
                    "pid,ppid,uid,stat,etime,comm,args"
            );
        }

        ProcessBuilder pb = new ProcessBuilder(comando);
        pb.redirectErrorStream(true);

        try{
            Process p = pb.start();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))){
                String linea;
                while((linea = br.readLine()) != null){
                    System.out.println(linea);
                }
            }
            int codigo = p.waitFor();
            System.out.println("comando del SO finalizado  con codigo: " + codigo);
        } catch (IOException e) {
            System.err.println("Error al ejecutar el comando del SO" + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Espera interrumpida");
        }
    }
}
