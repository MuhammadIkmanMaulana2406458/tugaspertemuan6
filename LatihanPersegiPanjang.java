/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package latihanobjectclass;

/**
 * Ini adalah kelas main untuk memanggil kelas - kelas di java
 * @author erlangga
 */
public class LatihanPersegiPanjang {

    public static void main(String[] args) {

        // Cara memanggil kelas dan menginisialisasikan objek 1 (default: panjang=1, lebar=1)
        PersegiPanjang persegiPanjang1 = new PersegiPanjang();

        // Mencetak panjang, lebar, luas dan keliling persegi panjang
        System.out.println("Luas persegi panjang dengan panjang = " + persegiPanjang1.panjang + " dan lebar = " + persegiPanjang1.lebar + " adalah " + persegiPanjang1.getLuas() + ", sedangkan kelilingnya adalah " + persegiPanjang1.getKeliling());

        // Cara memanggil kelas dan menginisialisasikan objek 2 menggunakan konstruktor berparameter (panjang=30, lebar=40)
        PersegiPanjang persegiPanjang2 = new PersegiPanjang(30, 40);

        // Mencetak panjang, lebar, luas dan keliling persegi panjang
        System.out.println("Luas persegi panjang dengan panjang = " + persegiPanjang2.panjang + " dan lebar = " + persegiPanjang2.lebar + " adalah " + persegiPanjang2.getLuas() + ", sedangkan kelilingnya adalah " + persegiPanjang2.getKeliling());

        // Cara memanggil kelas dan menginisialisasikan objek 3 (default), lalu diubah panjang=25, lebar=35
        PersegiPanjang persegiPanjang3 = new PersegiPanjang();

        // Mengganti nilai panjang dan lebar menggunakan setter
        persegiPanjang3.setPanjang(25);
        persegiPanjang3.setLebar(35);

        // Mencetak panjang, lebar, luas dan keliling persegi panjang
        System.out.println("Luas persegi panjang dengan panjang = " + persegiPanjang3.panjang + " dan lebar = " + persegiPanjang3.lebar + " adalah " + persegiPanjang3.getLuas() + ", sedangkan kelilingnya adalah " + persegiPanjang3.getKeliling());

    }
}