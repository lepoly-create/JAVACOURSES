/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichier.cli;

import gestion.fichier.metier.Repertoire;
import java.io.FileNotFoundException;

/**
 *
 * @author amega
 */
public class Navigateur {
    //attribut de classe qui va permettre d'avoir à chaque instant l'instance
    
    private static Navigateur instance;
    
    private Repertoire repertoireCourant;
    
    static{ // méthode static sans 
        instance = new Navigateur(); // inconvénients : l'objet est crée au besoin et respecte le besoin mais 
        //l'autre aussi est qu'à chque fois il est  créee
    }
    
    
    private Navigateur (){
        
    }

    
    public Repertoire getRepertoireCourant(){
        return this.repertoireCourant;
    }
    public void setRepertoireCourant(Repertoire repertoireCourant){
        this.repertoireCourant = repertoireCourant;
    }
    
    public static Navigateur getInstance(){ //static car c'est une méthode de classe 
        return instance;
    }
    
    public void changeRepertoire(String nom) throws FileNotFoundException {
        if(nom ==null){
            return ;
        }
        String [] nomsRepertoire= nom.split(" /");
        Repertoire rep = this.repertoireCourant;
        try{
            changeRepertoire(nom);
        } catch (FileNotFoundException e){
            this.repertoireCourant = rep;
            throw e;
        }
    }
    public void changeRepertoire(String[] nomsRepertoire)throws FileNotFoundException{
        for(String nomRep : nomsRepertoire){
            if(nomRep.equals("..") && this.repertoireCourant.getRepertoireParent() != null){
                this.repertoireCourant = this.repertoireCourant.getRepertoireParent();
                continue;
            }
            this.repertoireCourant = this.repertoireCourant.getRepertoireParent();
        }
    }
}
