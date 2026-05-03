package praktikumpl;

import java.util.Scanner;

interface Colorable {
    public void howToColor();
}

interface Comparable{
    public void compareTo(Object obj);
}

interface Measurable{
    public void getArea(Object obj);
}

class Rectangle implements Colorable, Comparable, Measurable{
    private String warna;
    private int kategori;

    public Rectangle(){

    }
    public Rectangle(String warna){
        this.warna = warna;
    }

    @Override
    public void howToColor(){
        if (this.warna == null) {
            System.out.println("tidak ada warna, warna bangun kotak masih polos");
        } else {
            System.out.println("bangun kotak sudah diwarnai dengan warna " + this.warna);
        }
    }

    @Override
    public void compareTo(Object obj){
        this.kategori = (int) obj;
        if (this.kategori == 0){
            System.out.println("ukuran cat yang cocok untuk bangun kotak dengan ukuran kategori " + this.kategori + " yaitu 2.5L");
        } else {
            System.out.println("ukuran cat yang cocok untuk bangun kotak dengan ukuran kategori " + this.kategori + " yaitu 6.5L");
        }
    }

    @Override
    public void getArea(Object obj){
        int sisi = (int) obj;
        System.out.println("Luas bangun kotak dengan sisi " + sisi + " adalah " + (sisi * sisi));
    }
}

class Circle implements Colorable, Measurable{
    private String warna;

    public Circle(){}

    public Circle(String warna){
        this.warna = warna;
    }

    @Override
    public void howToColor(){
        if (this.warna == null) {
            System.out.println("tidak ada warna, warna bangun lingkaran masih polos");
        } else {
            System.out.println("bangun lingkaran sudah diwarnai dengan warna " + this.warna);
        }
    }

    @Override
    public void getArea(Object obj){
        int jariJari = (int) obj;
        System.out.println("Luas bangun lingkaran dengan jari-jari " + jariJari + " adalah " + (Math.PI * jariJari * jariJari));
    }
}

public class TugasPraktikumInterface {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan warna untuk kotak 1: ");
        String warna1 = input.nextLine();
        Rectangle kotak1 = new Rectangle(warna1);

        System.out.println("Masukkan warna untuk kotak 2 (Kosongkan jika tidak ada warnanya): ");
        String warna2 = input.nextLine();
        Rectangle kotak2 = new Rectangle(warna2.isEmpty() ? null : warna2);

        System.out.println("Masukkan kategori ukuran untuk kotak 3: ");
        int kategori = input.nextInt();
        Rectangle kotak3 = new Rectangle();

        System.out.println("masukkan sisi untuk menghitung luas kotak: ");
        int sisi = input.nextInt();
        input.nextLine();

        System.out.println("Masukkan warna untuk lingkaran: ");
        String warnaLingkaran = input.nextLine();
        Circle lingkaran = new Circle(warnaLingkaran);

        System.out.println("Masukkan jari-jari untuk menghitung luas lingkaran: ");
        int jariJari = input.nextInt();

        System.out.println("\n=== Hasil ===");
        kotak1.howToColor();
        kotak2.howToColor();
        kotak3.compareTo(kategori);
        kotak3.getArea(sisi);
        lingkaran.howToColor();
        lingkaran.getArea(jariJari);

        input.close();
    }
}

