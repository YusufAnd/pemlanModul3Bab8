public class Employee implements Payable {
    private int registrationNumber;
    private String name;
    private int salaryPerMonth;
    private Invoice[] invoices;

    public Employee(int registrationNumber, String name, int salaryPerMonth, Invoice[] invoices){
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices; 
    }

    @Override
    public double getPayableAmount(){
        double totalBelanja = 0;
        for (Invoice invoice : invoices){
            totalBelanja += invoice.getPayableAmount();
        }
        return salaryPerMonth - totalBelanja;
    }

    public void tampilkanInfo(){
        System.out.println("===== Informasi Karyawan =====");
        System.out.println("Nomor Registrasi : " + registrationNumber);
        System.out.println("Nama             : " + name);
        System.out.println("Gaji Per Bulan   : Rp" + salaryPerMonth);
        System.out.println("\n===== Detail Belanja =====");
        double totalBelanja = 0;
        for (Invoice invoice : invoices){
            System.out.println("Produk: " + invoice.getProductName() + " | Jumlah: " + invoice.getQuantity() + " | Harga Satuan: Rp" + invoice.getPricePerItem() + " | Total: Rp" + invoice.getPayableAmount());
            totalBelanja += invoice.getPayableAmount();
        }

        System.out.println("\nTotal Belanja     : Rp" + totalBelanja);
        System.out.println("Gaji Bersih         : Rp" + getPayableAmount());
    }
}
