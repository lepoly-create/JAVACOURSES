/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programme2;

/**
 *
 * @author amega
 */
public class Complexe {
    private double partieReelle;
    private double partieImaginaire;
    
    //constructeur
     public Complexe(double partieReelle, double partieImaginaire) {
        this.partieReelle = partieReelle;
        this.partieImaginaire = partieImaginaire;
    }
     public String afficher() {
         if(partieImaginaire <0)
             return (partieReelle + "" + partieImaginaire + "i");
         else
             return (partieReelle + "+" + partieImaginaire + "i");
             
        
    }
     

     //2)
     //retourner le conjugé
     public String  conjugue() {
         if(partieImaginaire <0)
             return  (partieReelle + "" + partieImaginaire + "i");
         else
             return (partieReelle + "-" + partieImaginaire + "i");

    }
     
//     public Complexe conjugue() {
//        return new Complexe(partieReelle, - partieImaginaire);
//    }
     //retourné le carré
     public Complexe carre() {
        double rel = (partieReelle * partieReelle) - (partieImaginaire * partieImaginaire);
        double ima = 2 * partieReelle * partieImaginaire;
        return new Complexe(rel, ima);
    }
     
     //calcul du module
     
      public double module() {
        return Math.sqrt(partieReelle * partieReelle + partieImaginaire * partieImaginaire);
    }
      
      //3) 
       // add
    public Complexe plus(Complexe c) {
        return new Complexe(partieReelle + c.partieReelle, partieImaginaire + c.partieImaginaire);
    }

    //fois
    public Complexe fois(Complexe c) {
        double rel = (partieReelle * c.partieReelle) - (partieImaginaire * c.partieImaginaire);
        double ima = (partieReelle * c.partieImaginaire) + (partieImaginaire * c.partieReelle);
        return new Complexe(rel, ima);
    }

    // estEgal
    public boolean estEgal(Complexe c) {
        return (partieReelle == c.partieReelle && partieImaginaire == c.partieImaginaire);
    }
}
