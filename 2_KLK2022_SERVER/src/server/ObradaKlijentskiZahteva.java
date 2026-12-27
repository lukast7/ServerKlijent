/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import model.SkriveniBroj;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author Jovan
 */
public class ObradaKlijentskiZahteva extends Thread{
    private Socket s;

    public ObradaKlijentskiZahteva() {
    }

    public ObradaKlijentskiZahteva(Socket s) {
        this.s = s;
    }

    public Socket getS() {
        return s;
    }

    public void setS(Socket s) {
        this.s = s;
    }
    
    @Override
    public void run() {
        while(s!=null && !s.isClosed()){
            KlijentskiZahtev kz=primiZahtev();
            ServerskiOdgovor so=new ServerskiOdgovor();
            switch (kz.getOperacija()) {
                case operacije.Operacije.POGODI:
                    SkriveniBroj sb=controller.Controller.getInstance().pogodiSkrivenog((SkriveniBroj)kz.getParm());
                    so.setOdgovor(so);
                    break;
                case operacije.Operacije.NOVAIGRA:
                    controller.Controller.getInstance().pokreniigru();
                    break;
            }
            so.setOdgovor("GRESKA");
            posaljiOdgovor(so);
        }
        
    }

    private KlijentskiZahtev primiZahtev() {
        try {
            ObjectInputStream ois=new ObjectInputStream(s.getInputStream());
            try {
                return (KlijentskiZahtev) ois.readObject();
            } catch (ClassNotFoundException ex) {
                System.getLogger(ObradaKlijentskiZahteva.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } catch (IOException ex) {
            System.getLogger(ObradaKlijentskiZahteva.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
        
    }

    private void posaljiOdgovor(ServerskiOdgovor so) {
        try {
            ObjectOutputStream oos=new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(so);
            oos.flush();
        } catch (IOException ex) {
            System.getLogger(ObradaKlijentskiZahteva.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }
    
}
