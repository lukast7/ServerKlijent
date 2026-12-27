/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Singleton.java to edit this template
 */
package controller;

import forma.ServerskaForma;
import java.util.ArrayList;
import java.util.List;
import model.SkriveniBroj;
import model.User;



/**
 *
 * @author Jovan
 */
public class Controller {
    List<User> admini=new ArrayList<>();
    List<SkriveniBroj> skriveniBrojevi=new ArrayList<>();
    User ulogovani=null;
    private Controller() {
       User u1=new User("Pera","Peric","pera@gmail.com","123456");
       User u2=new User("Mara","Maric","mara@gmail.com","654321");
       admini.add(u1);
       admini.add(u2);
    }
    private ServerskaForma sf;
    public static Controller getInstance() {
        return ControllerHolder.INSTANCE;
    }

    public User Login(String email,String sifra) {
        for(User u:admini){
            if(u.getPassword().equals(sifra)&&u.getEmail().equals(email)){
                ulogovani=u;
                return u;
            }
        }
        return null;
    }

    public void dodajSkbroj(SkriveniBroj sk) {
        skriveniBrojevi.add(sk);
        System.out.println(skriveniBrojevi);
    }

    public boolean postojili(SkriveniBroj sk) {
        for(SkriveniBroj skriven:skriveniBrojevi){
            if(skriven.getVrednost()==sk.getVrednost()){
                return true;
            }
        }
        return false;
    }

    public SkriveniBroj pogodiSkrivenog(SkriveniBroj parm) {
        for(SkriveniBroj sb:skriveniBrojevi){
            if(sb.getRed()==parm.getRed()&&sb.getKolona()==parm.getKolona()){
                return sb;
            }
        }
            return null;
    }

    public void pokreniigru() {
        skriveniBrojevi=new ArrayList<>();
        sf.pokreniigru();
    }
    
    private static class ControllerHolder {

        private static final Controller INSTANCE = new Controller();
    }

    public List<User> getAdmini() {
        return admini;
    }

    public void setAdmini(List<User> admini) {
        this.admini = admini;
    }

    public User getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(User ulogovani) {
        this.ulogovani = ulogovani;
    }

    public List<SkriveniBroj> getSkriveniBrojevi() {
        return skriveniBrojevi;
    }

    public void setSkriveniBrojevi(List<SkriveniBroj> skriveniBrojevi) {
        this.skriveniBrojevi = skriveniBrojevi;
    }

    public ServerskaForma getSf() {
        return sf;
    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }
    
    
    
}
