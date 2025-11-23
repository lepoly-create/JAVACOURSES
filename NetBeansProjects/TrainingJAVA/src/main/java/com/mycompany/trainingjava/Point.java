/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trainingjava;

/**
 *
 * @author amega
 */
public class Point{
    private int x;
    private int y;
    public void translate(int xp, int yp){
        x=x+xp; y=y+yp;
    }
    public void translate(Point p){
        x+=p.x; y+=p.y;
    }
    
    
}
