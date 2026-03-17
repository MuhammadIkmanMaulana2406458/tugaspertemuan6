/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihanobjectclass;

/**
 *
 * @author erlangga
 */
public class PersegiPanjang {

    // Atribut panjang dan lebar
    int panjang;
    int lebar;

    // Konstruktor tanpa parameter (default / no-arg konstruktor)
    PersegiPanjang() {
        panjang = 1;
        lebar = 1;
    }

    // Konstruktor dengan parameter
    PersegiPanjang(int panjangBaru, int lebarBaru) {
        panjang = panjangBaru;
        lebar = lebarBaru;
    }

    // Method fungsi menghitung luas persegi panjang
    int getLuas() {
        return panjang * lebar;
    }

    // Method fungsi menghitung keliling persegi panjang
    int getKeliling() {
        return 2 * (panjang + lebar);
    }

    // Method prosedur untuk mengganti nilai panjang
    void setPanjang(int panjangBaru) {
        panjang = panjangBaru;
    }

    // Method prosedur untuk mengganti nilai lebar
    void setLebar(int lebarBaru) {
        lebar = lebarBaru;
    }

}