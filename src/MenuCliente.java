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

    private void Menu(){
        System.out.println("COMANDOS DO LEILÃO:");
        System.out.println("1- Cadastra Item: (CADASTRAR|NOME|VALOR INICIAL|VALOR ALVO)");
        System.out.println("2- Listar Item (LISTAR!!!!)");
        System.out.println("3- Dar Lance (LANCE|Id ITEM|VALOR)");
        System.out.println("SAIR: OU 0 PARA ENCERRAR!!!!!");
        System.out.println("================================");
    }

    private String lerLinha(){
        if (!ativo.get() || !escreve.hasNextLine()){
            return null;
        }
        return escreve.nextLine().trim();
    }

    private void Cadastro(){
        System.out.println("Digite o nome do item");
        String nome = lerLinha();
        if (nome == null){
            return;
        }

        System.out.println("Digite o valor inicial do item");
        String valorInicial = lerLinha();
        if (valorInicial == null){
            return;
        }

        System.out.println("Digite o valor alvo do item");
        String valorAlvo = lerLinha();
        if (valorAlvo == null){
            return;
        }

        saidaServer.println("1|" + nome + "|" + valorInicial + "|" + valorAlvo);
    }

    private void dar_Lance(){
        System.out.println("Digite o Id do item");
        String idItem = lerLinha();
        if (idItem == null){
            return;
        }
        System.out.println("Digite o valor do lance");
        String valorLance = lerLinha();
        if (valorLance == null){
            return;
        }
        saidaServer.println("3|" + idItem + "|" + valorLance);

    }
    
    private void encerrarConexao(){
        saidaServer.println("SAIR");
        ativo.set(false);
        System.out.println("Saindo do Leilão...");
    }

    public void Iniciar(){
        Menu();

        while(ativo.get() && escreve.hasNextLine()){
            String entrada = lerLinha();
            if (entrada == null){
                break;
            }
            if (entrada.isEmpty()){
                continue;
            }
            if (entrada.equals ("0") || entrada.equalsIgnoreCase("SAIR")){
                encerrarConexao();
                break;
            }
            switch(entrada){
                case "1":
                    Cadastro();
                    break;
                case "2":
                    saidaServer.println("2");
                    break;
                case "3":
                    dar_Lance();
                    break;
                default:
                    System.out.println("Comando invalido. Digite novamente.");
            }
        }

    }

}
