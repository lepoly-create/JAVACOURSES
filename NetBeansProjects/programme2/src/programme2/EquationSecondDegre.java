/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programme2;

/**
 *
 * @author amega
 */
public class EquationSecondDegre {
    
    private double a;
    private double b;
    private double c;

    EquationSecondDegre(double a, double b, double c) {
        this.a = a; 
        this.b = b;
        this.c = c;
        
    }
    
        public String afficher() {
        String signeB = (b >= 0) ? " + " : " - ";
        String signeC = (c >= 0) ? " + " : " - ";
        return a + "x²" + signeB + Math.abs(b) + "x" + signeC + Math.abs(c) + " = 0";
    }
   
    
    //3)
    private  double getDiscriminant(){
        return (b*b)-(4*a*c);
        
    }
    
    //4)Écrivez une méthode privée nommée admetSolution() qui renvoie un booléen true / false permettant de savoir si l’équation est solvable
    
    private boolean admetSolution(){
        return getDiscriminant() >=0;
    }
    //5) Écrivez une méthode nommée resoudre() qui permet de résoudre l’équation et d’afficher le résultat
    
    public void resoudre(){
        afficher();
        double discri = getDiscriminant();
        System.out.println("Discriminant = "+ discri);
        
        if(!admetSolution()){
            System.out.println("Votre équation n'admet pas de solution réelle ");
        } else if(discri ==0){
            double solution = -b/ (2*a);
            System.out.println("Solution double: x= "+ solution);
        } else{
            double x1 = (-b-Math.sqrt(discri)) /(2*a);
            double x2 = (-b+Math.sqrt(discri)) /(2*a);
            
            System.out.println("Solution distinctes ");
            System.out.println("x1: "+x1);
            System.out.println("x2: "+x2);
        }      
    }
    

    //ajout des getters pour les coefficients
        
        public double getA(){
            return this.a;
        }
        public double getB(){
            return this.b;
        }
        public double getC(){
            return this.c;
        }
    
    
//     public  String afficher(){
//        return this.a + "x²" + " + "+ this.b +"x " + "+ "+ this.c+" = 0";
//    }
   
    
}
