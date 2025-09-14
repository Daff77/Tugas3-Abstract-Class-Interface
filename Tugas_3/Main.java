/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_3;

/**
 *
 * @author Daffa Danendra
 */
public class Main {
    public static void main(String[] args) {
        // Buat objek Circle dan Rectangle
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(3.0, 6.0);

        System.out.println("=== MENAMPILKAN LUAS DAN MENGGAMBAR BENTUK ===");
        System.out.println("Luas Lingkaran (Circle): " + circle.getArea());
        circle.draw();
        
        System.out.println("Luas Persegi Panjang(Rectangle): " + rectangle.getArea());
        rectangle.draw();
        
        System.out.println();
        System.out.println("=== DEMO POLIMORFISME ===");
 
        
        Shape shape1 = new Circle(3.0);
        Shape shape2 = new Rectangle(2.0, 8.0);
        
        System.out.println("Luas Bentuk 1 (Lingkaran): " + shape1.getArea());
        System.out.println("Luas Bentuk 2  (Persegi Panjang): " + shape2.getArea());
        
        System.out.println();
        System.out.println("=== MENGGAMBAR DENGAN INTERFACE ===");
        
        Drawable drawable1 = new Circle(2.0);
        Drawable drawable2 = new Rectangle(5.0, 2.0);
        
        drawable1.draw();
        drawable2.draw();
        
        System.out.println();
        System.out.println("PROGRAM SELESAI");
    }
}