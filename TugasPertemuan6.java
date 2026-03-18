/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugaspertemuan6;

/**
 *
 * @author asus
 */
public class TugasPertemuan6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // INPUT
        // Membuat objek dengan nilai default (alas=1, tinggi=1, sisi=1)
        Segitiga segitiga1 = new Segitiga();

        // PROSES
        // Menghitung luas dan keliling menggunakan method

        // OUTPUT
        // Menampilkan hasil perhitungan
        System.out.println("Luas segitiga dengan alas = " + segitiga1.alas +
                " dan tinggi = " + segitiga1.tinggi +
                " adalah " + segitiga1.getLuas() +
                ", sedangkan kelilingnya adalah " + segitiga1.getKeliling());


        // INPUT
        // Membuat objek baru
        Segitiga segitiga2 = new Segitiga();

        // Memberikan nilai input menggunakan setter
        segitiga2.setAlas(30);
        segitiga2.setTinggi(10);
        segitiga2.setSisi(90);

        // PROSES + OUTPUT 
        System.out.println("Luas segitiga dengan alas = " + segitiga2.alas +
                " dan tinggi = " + segitiga2.tinggi +
                " adalah " + segitiga2.getLuas() +
                ", sedangkan kelilingnya adalah " + segitiga2.getKeliling());


        // INPUT
        // Membuat objek dengan constructor berparameter
        Segitiga segitiga3 = new Segitiga(20, 30, 60);

        // PROSES + OUTPUT
        System.out.println("Luas segitiga dengan alas = " + segitiga3.alas +
                " dan tinggi = " + segitiga3.tinggi +
                " adalah " + segitiga3.getLuas() +
                ", sedangkan kelilingnya adalah " + segitiga3.getKeliling());
    }
    
}
