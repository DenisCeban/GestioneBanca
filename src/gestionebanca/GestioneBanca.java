/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionebanca;

/**
 * @author Denis Ceban
 */

public class GestioneBanca{
    public static void main(String args[]){
        System.out.println(" [0] Apertura banca");

        // Primo conto
        Conto conto1 = new Conto(50);
        // Correntisti del primo conto
        Cliente c1_1 = new Cliente(conto1, "Nome 1");
        Cliente c1_2 = new Cliente(conto1, "Nome 2");
        Cliente c1_3 = new Cliente(conto1, "Nome 3");

        // Secondo conto
        Conto conto2 = new Conto(100);
        // Correntisti del secondo conto
        Cliente c2_1 = new Cliente(conto2, "Nome 4");
        Cliente c2_2 = new Cliente(conto2, "Nome 5");

        c1_1.start();
        c1_2.start();

        try{
            Thread.sleep(1500);
        }
        catch(InterruptedException e){
            System.err.println("[0] Errore nello sleep!");
        }
        System.out.println("Saldo: " + conto1.getSaldo());

        System.out.println("[0] Chiusura banca");
    }
}

