/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichier.cli;
import gestion.fichier.metier.Fichier;

import java.util.Scanner;

/**
 *
 * @author amega
 */
public class CmQuitter extends Commande {
    

    @Override
    public void executer() {
        Scanner clavier = new Scanner(System.in); 
        System.out.println("Quitter le programme ? [0/N]");
        String reponse = clavier.next().toUpperCase(); // next retir juste le premier mot 
        if(reponse.equals("0")){ //compare si reponse  ==0
            try{
                Fichier.sauvegarder();
            } catch (Exception e){
                e.printStackTrace();
            }
            System.out.println("\n A bientôt");         
            System.exit(0);
        }
        
    }

    @Override
    public void setParametres(String[] parametres) {
    }
    
    
    
    
}
