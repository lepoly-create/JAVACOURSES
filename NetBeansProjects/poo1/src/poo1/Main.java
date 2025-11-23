/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo1;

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
        //Etudiant etudiant1 = new Etudiant("AMAH", "Kwatcha", 18);
        //etudiant1.sePresenter();
        Etudiant etudiant1 = new Etudiant("AMAH", "Kwatcha", 22);
        etudiant1.sePresenter();
        Etudiant etudiant2 = new Etudiant("ABALO", "Afi", 21);
        etudiant2.sePresenter();
        Etudiant etudiant3 = new Etudiant("AKAKPO", "Tcha-Esso", 21);
        etudiant3.sePresenter();
        Etudiant etudiant4 = new Etudiant("AMEGADJIN" , "Komlan josue", 19);
        etudiant4.sePresenter();
        
        Enseignant enseignant1 = new Enseignant("BOSSRO", "Koffi", "36");
        enseignant1.sePresenter();
        Enseignant enseignant2 = new Enseignant("DJANDA", "Koffi", "36");
        enseignant2.sePresenter();
        Enseignant enseignant3 = new Enseignant("ABALO", "Koffi", "36");
        enseignant3.sePresenter();
        
        
        
        
        
    }   
    
    
}
