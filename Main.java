import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nomor Registrasi Karyawan: ");
        int registrationNumber = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan Nama Karyawan: ");
        String name = input.nextLine();

        System.out.print("Masukkan Gaji Per Bulan: ");
        int salaryPerMonth = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan Jumlah Belanja: ");
        int jumlahBelanja = input.nextInt();
        input.nextLine();

        Invoice[] invoices = new Invoice[jumlahBelanja];
        for(int i = 0; i < jumlahBelanja; i++){
            System.out.println("\n----- Belanja Ke-" + (i + 1) + " -----");
            System.out.print("Nama Produk: ");
            String productName = input.nextLine();
            System.out.print("Jumlah: ");
            int quantity = input.nextInt();
            System.out.print("Harga Satuan: ");
            int pricePerItem = input.nextInt();
            input.nextLine();
            invoices[i] = new Invoice(productName, quantity, pricePerItem);
        }

        Employee karyawan = new Employee(registrationNumber, name, salaryPerMonth, invoices);
        System.out.println();
        karyawan.tampilkanInfo();

        input.close();
    }
}
