/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiket;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Tiket {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<abstrak> dataTiket = new ArrayList<>();

        boolean jalan = true;

        while (jalan) {

            try {

                System.out.print("Masukkan Kode Tiket : ");
                String kodeTiket = sc.nextLine();

                System.out.print("Masukkan Tanggal : ");
                String tanggal = sc.nextLine();

                System.out.print("Masukkan Waktu : ");
                String waktu = sc.nextLine();

                System.out.print("Masukkan Tujuan : ");
                String tujuan = sc.nextLine();

                System.out.print("Masukkan Harga Dasar : ");
                double hargaDasar = sc.nextDouble();
                sc.nextLine();

                System.out.print("Pilih Jenis Tiket (1.Ekonomi 2.Eksekutif 3.Luxury) : ");
                int pilihan = sc.nextInt();
                sc.nextLine();

                jadwal j = new jadwal(tanggal, waktu, tujuan);
                abstrak t = null;

                if (pilihan == 1) {
                    t = new tiketekonomi(kodeTiket, j, hargaDasar);
                } else if (pilihan == 2) {
                    t = new tiketeksekutif(kodeTiket, j, hargaDasar);
                } else if (pilihan == 3) {
                    t = new tiketluxury(kodeTiket, j, hargaDasar);
                } else {
                    System.out.println("Jenis tiket tidak tersedia!");
                }

                if (t != null) {
                    dataTiket.add(t);
                }

            } catch (tiketdatainvalidexception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }

            System.out.print("Input tiket lagi? (y/n): ");
            String jawab = sc.nextLine();

            if (jawab.equalsIgnoreCase("n")) {
                jalan = false;
            }
        }

        System.out.println("\n===== TIKET =====");

        for (abstrak tiket : dataTiket) {
            System.out.println("Kode Tiket : " + tiket.getKodeTiket());
            System.out.println("Jadwal     : " + tiket.getJadwal());
            System.out.println("Total Harga: " + tiket.hitungHarga());
            System.out.println("----------------------");
        }
    }
}