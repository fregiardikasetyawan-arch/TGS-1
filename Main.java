import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori;

    Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Data menu makanan dan minuman
        Menu[] makanan = {
            new Menu("Nasi Padang", 25000, "Makanan"),
            new Menu("Ayam Bakar", 30000, "Makanan"),
            new Menu("Sate Ayam", 28000, "Makanan"),
            new Menu("Mie Goreng", 20000, "Makanan")
        };

        Menu[] minuman = {
            new Menu("Es Teh", 8000, "Minuman"),
            new Menu("Jus Alpukat", 15000, "Minuman"),
            new Menu("Kopi Hitam", 12000, "Minuman"),
            new Menu("Air Mineral", 6000, "Minuman")
        };

        // Tampilkan menu
        System.out.println("===== MENU MAKANAN =====");
        System.out.println("1. " + makanan[0].nama + " - Rp " + makanan[0].harga);
        System.out.println("2. " + makanan[1].nama + " - Rp " + makanan[1].harga);
        System.out.println("3. " + makanan[2].nama + " - Rp " + makanan[2].harga);
        System.out.println("4. " + makanan[3].nama + " - Rp " + makanan[3].harga);

        System.out.println("\n===== MENU MINUMAN =====");
        System.out.println("1. " + minuman[0].nama + " - Rp " + minuman[0].harga);
        System.out.println("2. " + minuman[1].nama + " - Rp " + minuman[1].harga);
        System.out.println("3. " + minuman[2].nama + " - Rp " + minuman[2].harga);
        System.out.println("4. " + minuman[3].nama + " - Rp " + minuman[3].harga);

        System.out.println("\n=== PEMESANAN ===");
        System.out.print("Masukkan nama menu 1: ");
        String menu1 = input.nextLine();
        System.out.print("Jumlah: ");
        int jml1 = input.nextInt(); input.nextLine();

        System.out.print("Masukkan nama menu 2: ");
        String menu2 = input.nextLine();
        System.out.print("Jumlah: ");
        int jml2 = input.nextInt(); input.nextLine();

        System.out.print("Masukkan nama menu 3: ");
        String menu3 = input.nextLine();
        System.out.print("Jumlah: ");
        int jml3 = input.nextInt(); input.nextLine();

        System.out.print("Masukkan nama menu 4: ");
        String menu4 = input.nextLine();
        System.out.print("Jumlah: ");
        int jml4 = input.nextInt();

        // Proses pemesanan
        double total = 0;
        total += hitungHarga(menu1, jml1, makanan, minuman);
        total += hitungHarga(menu2, jml2, makanan, minuman);
        total += hitungHarga(menu3, jml3, makanan, minuman);
        total += hitungHarga(menu4, jml4, makanan, minuman);

        double pajak = total * 0.1;
        double biayaPelayanan = 20000;
        double totalAkhir = total + pajak + biayaPelayanan;

        // Diskon & penawaran
        double diskon = 0;
        String bonus = "";

        if (total > 100000) {
            diskon = totalAkhir * 0.1;
            totalAkhir -= diskon;
        } else if (total > 50000) {
            bonus = "Penawaran Beli 1 Gratis 1 untuk kategori minuman!";
        }

        // Cetak Struk
        System.out.println("\n===== STRUK PEMESANAN =====");
        System.out.println(menu1 + " x" + jml1 + " = Rp " + hitungHarga(menu1, jml1, makanan, minuman));
        System.out.println(menu2 + " x" + jml2 + " = Rp " + hitungHarga(menu2, jml2, makanan, minuman));
        System.out.println(menu3 + " x" + jml3 + " = Rp " + hitungHarga(menu3, jml3, makanan, minuman));
        System.out.println(menu4 + " x" + jml4 + " = Rp " + hitungHarga(menu4, jml4, makanan, minuman));
        System.out.println("-------------------------------");
        System.out.println("Total Pesanan: Rp " + total);
        System.out.println("Pajak (10%): Rp " + pajak);
        System.out.println("Biaya Pelayanan: Rp " + biayaPelayanan);

        if (diskon > 0) {
            System.out.println("Diskon 10%: Rp " + diskon);
        }
        System.out.println("TOTAL AKHIR: Rp " + totalAkhir);
        if (!bonus.equals("")) {
            System.out.println(bonus);
        }

        System.out.println("===============================");
        System.out.println("Terima kasih telah berkunjung!");
    }

    // Fungsi menghitung harga berdasarkan nama menu
    static double hitungHarga(String nama, int jumlah, Menu[] makanan, Menu[] minuman) {
        double harga = 0;

        if (nama.equalsIgnoreCase(makanan[0].nama)) harga = makanan[0].harga * jumlah;
        else if (nama.equalsIgnoreCase(makanan[1].nama)) harga = makanan[1].harga * jumlah;
        else if (nama.equalsIgnoreCase(makanan[2].nama)) harga = makanan[2].harga * jumlah;
        else if (nama.equalsIgnoreCase(makanan[3].nama)) harga = makanan[3].harga * jumlah;
        else if (nama.equalsIgnoreCase(minuman[0].nama)) harga = minuman[0].harga * jumlah;
        else if (nama.equalsIgnoreCase(minuman[1].nama)) harga = minuman[1].harga * jumlah;
        else if (nama.equalsIgnoreCase(minuman[2].nama)) harga = minuman[2].harga * jumlah;
        else if (nama.equalsIgnoreCase(minuman[3].nama)) harga = minuman[3].harga * jumlah;
        else System.out.println("Menu \"" + nama + "\" tidak ditemukan!");

        return harga;
    }
}
