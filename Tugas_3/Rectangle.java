/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_3;

/**
 *
 * @author Daffa Danendra
 */
class Rectangle extends Shape implements Drawable {
    private double length;    
    private double width;     
    
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    @Override
    public double getArea() {
        return length * width;
    }
    
    @Override
    public void draw() {
        System.out.println("Menggambar Persegi Panjang dengan panjang " + length + " dan lebar " + width);
    }
}