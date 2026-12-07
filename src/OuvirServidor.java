package src;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;

public class OuvirServidor implements Runnable{

    private final Scanner entradaserver;
    private final AtomicBoolean ativo;

    public OuvirServidor(Scanner entradaserver,AtomicBoolean ativo){
        
        this.entradaserver = entradaserver;
        this.ativo = ativo;

    }
    @Override 
    public void run() {
        try{
        while(ativo.get() && entradaserver.hasNextLine()){
            String linha = entradaserver.nextLine();
            System.out.println(linha);
        }
        }catch(IllegalStateException e){

        }finally{

        ativo.set(false);
    }
}
}
