/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package principe.poo;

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
        Etudiant etudiant1 = new Etudiant("AMEGADJIN", "Komlan");
        
        //etudiant1.age = 19;
        etudiant1.setAge(-17);
        System.out.println(etudiant1);
        System.out.println(etudiant1.getPresentation());
        
        Enseignant enseignant1 = new Enseignant("BOSSRO", "Koffi");
        enseignant1.setAge(34);
        System.out.println(enseignant1);
        System.out.println(enseignant1.getPresentation());
        
        
        //Personne personne1 = new Personne("Komi", "Aboulem");
        //personne1.setAge(19);
        //System.out.println(personne1);
        
    }
    
}
