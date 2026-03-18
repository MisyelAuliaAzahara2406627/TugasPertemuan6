/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspertemuan6;

/**
 *
 * @author asus
 */
public class Segitiga {
   // INPUT (DATA)
    double alas;    // nilai alas segitiga
    double tinggi;  // nilai tinggi segitiga
    double sisi;    // nilai sisi segitiga

    // Input otomatis
    Segitiga(){
        alas = 1;
        tinggi = 1;
        sisi = 1;
    }

    // Input dari user/program
    Segitiga(double alasBaru, double tinggiBaru, double sisiBaru){
        alas = alasBaru;
        tinggi = tinggiBaru;
        sisi = sisiBaru;
    }

    // PROSES
    // Menghitung luas segitiga
    double getLuas(){
        return 0.5 * alas * tinggi;
    }

    // Menghitung keliling segitiga (diasumsikan sama sisi)
    double getKeliling(){
        return sisi + sisi + sisi;
    }

    // INPUT (SETTER) 
    // Mengubah nilai alas
    void setAlas(double alasBaru){
        alas = alasBaru;
    }

    // Mengubah nilai tinggi
    void setTinggi(double tinggiBaru){
        tinggi = tinggiBaru;
    }

    // Mengubah nilai sisi
    void setSisi(double sisiBaru){
        sisi = sisiBaru;
    }   
}
