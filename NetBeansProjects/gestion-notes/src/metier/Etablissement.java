/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metier;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author amega
 */
public class Etablissement {
    
    private String code;
    private String libelle;
 //on peut aussi nommer ça listParcours
    private List<Parcours> parcourss = new ArrayList<>(); //Un établissement compte plusieurs parcours; 
    //certains parcours appartiennent à plusieurs établissements. (est une association plusieurs à plusieurs )
    
    
    
    public Etablissement(){
        
    }
    public Etablissement(String code, String libelle){
        this.code =code;
        this.libelle=libelle;
    }
     public String getCode(){
        return this.code;
        
    }
    public void setNom(String code){
        this.code = code;
    }
     public String getLibelle(){
        return libelle;
        
    }
    public void setLibelle(String libelle){
        this.libelle = libelle;
    }
    
    
    
     public List<Parcours> getParcourss(){
        return this.parcourss;    
    }
    public void setParcourss(List<Parcours> parcourss){
        this.parcourss = parcourss;
    }
    
    public void presenterParcours() {
        //return "\n" + this.libelle + " --> Parcours : "+ this.getParcourss().toString();
        System.out.print(this.libelle + " --> Parcours : ");
        for (Parcours parcours : parcourss) {
            System.out.print(parcours.getLibelle() + "  ");
        }
        System.out.println();
     }
    
    
}
