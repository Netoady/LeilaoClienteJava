package src;
import java.io.PrintStream;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;


public class MenuCliente {
    private final Scanner escreve;
    private final PrintStream saidaServer;
    private final AtomicBoolean ativo;

    public MenuCliente(Scanner escreve, PrintStream saidaServer, AtomicBoolean ativo){

        this. escreve = escreve;
        this. saidaServer = saidaServer;
        this. ativo = ativo;
    }

    public void Iniciar(){
        while(ativo.get() && escreve.hasNextLine()){
            String entrada = escreve.nextLine().trim();
            if(entrada.isEmpty()){
                continue;
            }
            saidaServer.println(entrada);

            if (entrada.equalsIgnoreCase("SAIR")|| entrada.equals("0")){
                ativo.set(false);
                System.out.println("Saindo do Programa...");
                break;
            }

        }
    }
}
