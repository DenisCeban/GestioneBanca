/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionebanca;

import java.util.logging.Level;
import java.util.logging.Logger;

// Gestione file
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

// Gestione eccezioni
import java.io.IOException;

/**
 * @author Denis Ceban
 */

class Conto{
    protected int saldo;
    
    /**
     * apertura conto con saldo iniziale
     * 
     * @param saldo 
     */
    public Conto(int saldo)
        {
            this.saldo=saldo;
        }
    
    /**
     * lettura saldo conto
     * 
     * @return saldo
     */
    synchronized int getSaldo()
        {
            return saldo;
        }
    
    /**
     * deposito di una sommma data
     * 
     * @param somma 
     */
    synchronized void deposito(int somma){
        saldo+=somma;
    }

    /**
     * Salva tutti i movimenti del conto (da finire)
    */
    void stampaMovimenti() {
        File f = new File("Movimenti" + Thread.currentThread());
        BufferedWriter BW;
        try {
            BW = new BufferedWriter(new FileWriter(f));
        }
    }

    /**
     * prelievo di una somma data se disponibile
     * 
     * @param somma 
     */
    synchronized void prelievo(int somma){
        if(saldo>=somma){
            saldo-=somma;
            System.out.println(Thread.currentThread() + " Prelievo: "+somma+" saldo: "+saldo);
     }
    }
    
  }
