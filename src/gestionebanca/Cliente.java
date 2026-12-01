/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionebanca;

/**
 * @author Denis Ceban
 */

class Cliente extends Thread{
    Conto conto;
    String nome;
    int saldo;
    int noperazioni;
    
    /**
     * Creazione del Cliente della banca associato ad un Conto
     *
     * @param c conto personale
     * @param nome nome del cliente
     */

    Cliente(Conto c, String nome){
        this.nome = nome;
        conto = c;
        noperazioni = 4;
    }

    public String getNome(){ return nome; }
    
    @Override
    public void run(){
       int i = 0;
       while(i < noperazioni){
            conto.deposito(100);
            conto.prelievo(50);
            i++;
       }
       
    }
}
