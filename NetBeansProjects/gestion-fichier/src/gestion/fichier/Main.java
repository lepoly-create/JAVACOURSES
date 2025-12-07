/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion.fichier;


import gestion.fichier.cli.Commande;
import gestion.fichier.cli.Navigateur;
import gestion.fichier.cli.ParseurCommande;
import gestion.fichier.metier.Fichier;
import gestion.fichier.metier.Repertoire;

import java.util.Scanner;

/**
 *
 * @author amega
 */
public class Main {
     private static Scanner clavier = new Scanner(System.in); /* va nous permettre de récupérer les flux d'entrer 
     dans le clavier ; 
    static  car c'est un attribut de classe au cas contraire est une methode d'instance attribut d'instance ça propre occurence et propre valeur 
    quand je suis dans unne methode d'instance , l'attribut de classe est disponible */
     private static ParseurCommande parseur = new ParseurCommande();
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Helo world KOSSI");
        System.out.println("\n Tapez votre commande : ");
        try{
            Fichier.restaurer();
        } catch(Exception e){
            e.printStackTrace();
        }
        
        
        Navigateur.getInstance().setRepertoireCourant(Fichier.getRoot());
       
        while(true){
            String chemin = "LePoly-Create@hp: "
                    + Navigateur.getInstance().getRepertoireCourant().getNomComplet()
                    +  "$";
            System.out.print(chemin);
            String strCmde =  clavier.nextLine();
            Commande commande = parseur.parser(strCmde);

            commande.executer();
        }
            
    }

    
}