/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import org.ietf.jgss.Oid;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author Jovan
 */
public class Komunikacija {
    private static Komunikacija instance;
    private Socket s;
    private Komunikacija(){
        try {
            s=new Socket("localhost",9000);
        } catch (IOException ex) {
            System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public static Komunikacija getInstance(){
        if(instance==null){
            instance =new Komunikacija();
        }
        return instance;
    }
    public ServerskiOdgovor primiOdgovor(){
        try {
            ObjectInputStream ois=new ObjectInputStream(s.getInputStream());
            try {
                return (ServerskiOdgovor) ois.readObject();
            } catch (ClassNotFoundException ex) {
                System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } catch (IOException ex) {
            System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }
    public void posaljiZahtev(KlijentskiZahtev kz){
        ObjectOutputStream oos=null;
        try {
            oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(kz);
            oos.flush();
        } catch (IOException ex) {
            System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                oos.close();
            } catch (IOException ex) {
                System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

    public Socket getS() {
        return s;
    }
    
    
}
