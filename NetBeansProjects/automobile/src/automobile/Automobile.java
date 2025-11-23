/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package automobile;

/**
 *
 * @author amega
 */
public class Automobile {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //voiture crée avec  le constructeur par default
        Voiture voiture1 = new Voiture();
        voiture1.afficher();
        
        //celui si initialiser
        
        Voiture voiture2 = new Voiture("Toyota", "Corrolla", "Rouge", "T12345", 5);
        voiture2.afficher();
        
        //voiture crée avec leconstructeur par copie
        
        Voiture voiture3 = new Voiture( voiture2);
        voiture3.afficher();
        
        Voiture voiture4 = new Voiture(voiture3);
        
        
        //comparaison avec ==
        
        System.out.println("voiture3 == voiture4: "+(voiture3 == voiture4) );
        
        System.out.println("voiture3 est egal à voiture4: "+ voiture3.estEgal(voiture4));
        
        
        //conclusion
//        if(voiture3 == voiture4)
//            System.out.println("== les addresses sont comparées ");
//        else
//            System.out.println("== renvoie faux ");
//        if(voiture3.estEgal(voiture4))
//            System.out.println("estEgal() renvoie vrai car même numéro de châssis !");
        
      
        
    
        
    }
    
}
