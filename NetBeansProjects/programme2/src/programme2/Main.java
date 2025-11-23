/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programme2;

/**
 *
 * @author amega
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
//        Personne p1 = new Personne();
//        p1.setNom("KOFFI");
//        p1.afficher();
//        Personne p2 = p1;
//        p2.setNom("KODJO");
//        p2.afficher();



//          EquationSecondDegre eq1 = new EquationSecondDegre(1, -3, 2);
//           eq1.resoudre();
//           
//       System.out.println("Voilà votre équation: "+eq1.afficher());
//                eq1.resoudre();
//        
//       EquationSecondDegre eq2 = new EquationSecondDegre(1, -2, 1);
//       System.out.println("Voilà votre équation: "+eq2.afficher());
//        eq2.resoudre();


//        Complexe z1 = new Complexe(3, 4);
//        Complexe z2 = new Complexe(1, -2);
//
//        System.out.println("z1 = "+z1.afficher());
//        System.out.println("z2 = "+z2.afficher());
//        
//        System.out.println("Conjugué de z1 : "+z1.conjugue());
//        System.out.println("Conjugué de z2 : "+z2.conjugue());
//        
//
//        System.out.println("Carré de z1 : "+z1.carre().afficher());
//        
//
//        System.out.println("Module de z1 : " + z1.module());
//
//        System.out.println("z1 + z2 = "+z1.plus(z2).afficher());
//        
//
//        System.out.println("z1 * z2 = "+z1.fois(z2).afficher());
//        
//
//        System.out.println("z1 et z2 sont-ils égaux ? " + z1.estEgal(z2));
        
        

         
        Livre livre1 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", 1943, true);
        Livre livre2 = new Livre(livre1); // Copie

        System.out.println("Informations sur livre1 :");
        livre1.afficher();

        System.out.println("Informations sur livre2 :");
        livre2.afficher();

        
        livre1.emprunter(); 
        livre1.emprunter();
        livre1.retourner();  
        livre2.retourner();
















        
    }
    
}
