/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author Jovan
 */
public class KlijentskiZahtev implements Serializable {
    private Object parm;
    private int operacija;

    public KlijentskiZahtev() {
    }

    public KlijentskiZahtev(Object parm, int operacija) {
        this.parm = parm;
        this.operacija = operacija;
    }

    public Object getParm() {
        return parm;
    }

    public void setParm(Object parm) {
        this.parm = parm;
    }

    public int getOperacija() {
        return operacija;
    }

    public void setOperacija(int operacija) {
        this.operacija = operacija;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final KlijentskiZahtev other = (KlijentskiZahtev) obj;
        if (this.operacija != other.operacija) {
            return false;
        }
        return Objects.equals(this.parm, other.parm);
    }
    
}
