/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trainingjava;

/**
 *
 * @author amega
 */
public class MoveTester {
    public static void main(String[] args){
        Rectangle box = new Rectangle(5, 10, 20, 30);
        // déplaçons le rectangle
        
        box.translate(15, 25);
        
        //afficher les informations concernant le rectangle 
        
        System.out.print("x: ");
        System.out.println(box.getX());
        System.out.println("Expected: 20");
        
        System.out.print("y: ");
        System.out.println(box.getY());
        System.out.println("Expected: 35");
    }
    
}
