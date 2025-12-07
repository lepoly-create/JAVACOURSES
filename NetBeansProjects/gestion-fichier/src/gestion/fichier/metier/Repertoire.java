/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichier.metier;

import java.io.FileNotFoundException;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author amega
 */
public class Repertoire extends Fichier {
@Serial
static final long serialVersionUID = -3387516993124229948L;
private List<Fichier> listeFichiers  = new ArrayList<>();

//constructeur qui prend en para le nom et le repertoire parent

public Repertoire(){
    
}
public Repertoire(String nom, Repertoire repertoireParent){
    super(nom, repertoireParent);// car 
}

//methode qui permet d'ajouter fichier

public void ajouterRepertoire(String nom){
    // créons un nouveau repertoire
     new Repertoire(nom, this);
}
    
public void ajouterFichierSimple(String nom){
    // créons un nouveau repertoire
     new FichierSimple(nom, this);
}




//methode afffichercontenu

public void afficherContenu(){
    for (Fichier listeFichier : listeFichiers) {
        System.out.print(listeFichier.getNom() + "/"+ "\t");
    }
}
    
    @Override
    public int getTaille(){
        int taille = 0;
        for (Fichier fichier : listeFichiers) {
            taille += fichier.getTaille();
        }
        return taille;
    }
    @Override
     public boolean estRepertoire() {
        return true;
    }
    
         public boolean existeFichierSimple(String nom){
        if(nom == null){
            return false;
        }
        for(Fichier f : listeFichiers){
            if(f.getNom().equals(nom)&&!f.estRepertoire()){
                return true;
            }
        }
        return false;
    }
    
    public boolean existeRepertoire(String nom){
        if(nom == null){
            return false;
        }
        for(Fichier f : listeFichiers){
            if(f.getNom().equals(nom)&&f.estRepertoire()){
                return true;
            }
        }
        return false;
    }
    
    public Repertoire getRepertoire(String nom)throws FileNotFoundException{
        for(Fichier f : listeFichiers){
            if(f.getNom().equals(nom)&&f.estRepertoire()){
                return (Repertoire)f ;
            }
        }
        throw new FileNotFoundException("Repertoire '" + nom + "' non trouve");
    }
    
    public List<Fichier> getListeFichiers(){
        return this.listeFichiers;
    }
    public void setListeFichiers(List<Fichier> listeFichiers){
        this.listeFichiers = listeFichiers;
    }
}
