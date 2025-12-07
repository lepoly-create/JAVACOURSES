/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package magasin;

/**
 *
 * @author amega
 */
public class Article {
    public int référence;
    public String libéllée;
    public float quantité_dispo;
    public float stock_securité;
    
    
    public Article(int référence , String libéllée, float quantité_dispo, float stock_securité){
        this.libéllée = libéllée;
        this.référence = référence;
        this.quantité_dispo= quantité_dispo;
        this.stock_securité= stock_securité;
    }
    
    
    public String toString(){
        return "mon libellé est "+this.libéllée +" "+ "ma référence est: "+this.référence +" "
                + "la quantité disponible est aussi: "+this.quantité_dispo+ " "+ 
                "mais je ne dois pas à aucun cas dépassé cette limite "+this.stock_securité ;
    }
    
    /*public int getReference (){
        return this.référence;
    }
    public void set(int référence){
        this.référence=référence;
    }
    public int getQuantite_dispo (){
        return this.quantité_dispo;
    }
    public void set(int référence){
        this.référence=référence;
    }
    public int getReference (){
        return this.référence;
    }
    public void set(int référence){
        this.référence=référence;
    }
    public int getReference (){
        return this.référence;
    }
    public void set(int référence){
        this.référence=référence;
    }*/
    
    
}
