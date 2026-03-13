/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kopikita;

import java.util.Scanner;

public class KopiKita {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        PesananKopi[] daftarPesanan = new PesananKopi[100];
        int jumlahPesanan = 0;

        while (true) {

            System.out.println("\n=== SISTEM KASIR KOPIKITA ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");

            int menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {

                try {

                    System.out.print("Nama Pelanggan: ");
                    String nama = input.nextLine();

                    System.out.print("Nomor Meja: ");
                    String meja = input.nextLine();

                    if (!meja.matches("\\d+")) {
                        System.out.println("Error: Nomor meja harus berupa angka!");
                        continue;
                    }

                    Pelanggan pelanggan = new Pelanggan(nama, meja);

                    System.out.print("Harga Dasar Kopi: ");
                    int harga = input.nextInt();

                    System.out.print("Jenis Kopi (1. Regular / 2. Spesial): ");
                    int jenis = input.nextInt();

                    PesananKopi kopi;

                    if (jenis == 1) {
                        kopi = new KopiRegular(harga, pelanggan);
                    } 
                    else if (jenis == 2) {
                        kopi = new KopiSpesial(harga, pelanggan);
                    } 
                    else {
                        System.out.println("Error: Jenis kopi hanya boleh 1 (Regular) atau 2 (Spesial)!");
                        continue;
                    }

                    daftarPesanan[jumlahPesanan] = kopi;
                    jumlahPesanan++;

                    System.out.println("Pesanan berhasil ditambahkan!");

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                    input.nextLine();
                }

            } 

            else if (menu == 2) {

                System.out.println("\n=== REKAP PESANAN ===");

                if (jumlahPesanan == 0) {
                    System.out.println("Belum ada pesanan.");
                }

                for (int i = 0; i < jumlahPesanan; i++) {

                    PesananKopi k = daftarPesanan[i];

                    System.out.println("Nama Pelanggan: " + k.getPelanggan().getNama());
                    System.out.println("Nomor Meja: " + k.getPelanggan().getNomorMeja());
                    System.out.println("Nama Kopi: " + k.getNamaKopi());
                    System.out.println("Total Harga: " + k.hitungTotalHarga());

                    if (k instanceof Refill) {
                        ((Refill) k).cetakInfoRefill();
                    }

                    System.out.println("--------------------");
                }

                System.out.println("Program selesai. Terima kasih!");
                break;
            }

            else {
                System.out.println("Error: Menu hanya tersedia 1 atau 2!");
            }

        }

    }

}
