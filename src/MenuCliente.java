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

    private void exibirAjuda(){
        System.out.println("COMANDOS DO LEILÃO:");
        System.out.println("CADASTRAR: NOME, VALOR INICIAL, VALOR ALVO");
        System.out.println("LISTAR!!!!");
        System.out.println("LANCE: Id ITEM, VALOR");
        System.out.println("SAIR: OU 0 PARA ENCERRAR!!!!!");
        System.out.println("================================");
    }

    public void Iniciar(){
        exibirAjuda();
        
        while(ativo.get() && escreve.hasNextLine()){
            String entrada = escreve.nextLine().trim();
            if(entrada.isEmpty()){
                continue;
            }
            if (entrada.equals("0")){
                saidaServer.println("SAIR");
                ativo.set(false);
                System.out.println("Saindo do programa...");
                break;
            }
            
            saidaServer.println(entrada);

            if (entrada.equalsIgnoreCase("SAIR")){
                ativo.set(false);
                System.out.println("Saindo do Programa...");
                break;
            }

        }
    }
}
