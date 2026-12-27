 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;

/**
 *
 * @author Jovan
 */
public class PokreniServer extends Thread{
    ObradaKlijentskiZahteva nit;
    @Override
    public void run() {
        try {
            ServerSocket soket=new ServerSocket(9000);
            try{
            while(true){
                Socket klijent=soket.accept();
                System.out.println("KLIJENT SE POVEZAO");
                nit=new ObradaKlijentskiZahteva(klijent);
                nit.start();
           
            }
            }catch(SocketException e){
                nit.interrupt();
                System.out.println("KLIJENT SE ODJAVIO");
            }
        } catch (IOException ex) {
            System.getLogger(PokreniServer.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}
