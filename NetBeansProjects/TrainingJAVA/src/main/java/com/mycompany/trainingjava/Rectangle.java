/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trainingjava;

/**
 *
 * @author amega
 */
public class Rectangle {
    private int x;
    private int y;
    private int width;
    private int height;
    
    public Rectangle (int x, int y, int w, int h){
        this.x = x;
        this.y = y;
        this.width = w;
        this.height = h;
        
    }
    public int getX(){
        return this.x;
    }
    public int getY(){
        return this.y;
    }
    public void translate (int dx, int dy){
        this.x = this.x + dx;
        this.y = this.y + dy;
        
    }
    
}
