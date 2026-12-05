package src;

import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;

import src.MenuCliente;
import src.OuvirServidor;

public class Cliente {
    public static void main(String[] args){

        String host = "?.?.?.?";
        int porta = 12345;
        AtomicBoolean ativo = new AtomicBoolean(true);


        try(Socket clienteSocket = new Socket(host, porta);
            Scanner escreve = new Scanner(System.in);
            Scanner entradaserver = new Scanner(clienteSocket.getInputStream());
            PrintStream saidaServer = new PrintStream(clienteSocket.getOutputStream(),true)){

            
        
        System.out.println("[CLIENTE] Conectado ao servidor");

         Thread threadOuvir = new Thread(new OuvirServidor(entradaserver,ativo));
         threadOuvir.setDaemon(true);
         threadOuvir.start();

            MenuCliente menu = new MenuCliente(escreve,saidaServer,ativo);
            menu.Iniciar();
            

        }catch (IOException e){
            System.out.println("[CLIENTE] Erro ao conectar ao server:" + e.getMessage());

        }

    }
}
