import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Buku {
    private String judul;
    private int    tahun;
    private int    halaman;
    private Author author;
    private String sinopsis;
    private double royalti = 0.1;

    Buku() {}

    Buku(String judul, int tahun, int halaman, Author penulis, String sinopsis) {
        this.judul    = judul;
        this.tahun    = tahun;
        this.halaman  = halaman;
        this.author   = penulis;
        this.sinopsis = sinopsis;
    }

    Buku(String judul,int tahun, int halaman, Author penulis, String sinopsis,double royalti){
        this.judul    = judul;
        this.tahun    = tahun;
        this.halaman  = halaman;
        this.author   = penulis;
        this.sinopsis = sinopsis;
        this.royalti  = royalti;
    }

    public void bacaFile(String pathFile) {
        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";", 2);
                if (parts.length < 2) continue;
                String key   = parts[0].trim().toLowerCase();
                String value = parts[1].trim();
                switch (key) {
                    case "judul":    this.judul    = value; break;
                    case "penulis":  this.author   = new Author(value); break;
                    case "tahun":    this.tahun    = Integer.parseInt(value); break;
                    case "halaman":  this.halaman  = Integer.parseInt(value); break;
                    case "sinopsis": this.sinopsis = value; break;
                    case "royalti":  this.royalti  = Double.parseDouble(value); break;
                }
            }
            System.out.println("File berhasil dibaca: " + pathFile);
        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan: " + pathFile);
        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Format angka tidak valid di file: " + e.getMessage());
        }
    }

    public void simpanFile(String namaFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile))) {
            bw.write("judul; "    + (judul    != null ? judul    : "")); bw.newLine();
            bw.write("penulis; "  + (author   != null ? author.getNama() : "")); bw.newLine();
            bw.write("tahun; "    + tahun);    bw.newLine();
            bw.write("halaman; "  + halaman);  bw.newLine();
            bw.write("sinopsis; " + (sinopsis != null ? sinopsis : "")); bw.newLine();
            bw.write("royalti; "  + royalti);  bw.newLine();
            System.out.println("File berhasil disimpan: " + namaFile);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }

    public double hitungRoyalti(double harga, int penjualanBulan){
        double totalPenjualan = harga * penjualanBulan;
        return totalPenjualan * royalti;
    }

    public double hitungRoyalti(double harga, int penjualanBulan, double royalti){
        double totalPenjualan = harga * penjualanBulan;
        return totalPenjualan * royalti/100;
    }

    public int hitungJumlahKata() {
        String[] kata = sinopsis.trim().split("\\s+");
        return kata.length;
    }

    public double cekKesamaan(Buku lain) {
        int totalAtribut = 5;
        double skor = 0;

        if (this.judul != null && this.judul.equalsIgnoreCase(lain.judul))
            skor += 1;

        if (this.tahun == lain.tahun)
            skor += 1;

        if (this.halaman == lain.halaman)
            skor += 1;

        if (this.author != null && lain.author != null)
            skor += this.author.cekKesamaan(lain.author) / 100.0;

        if (this.sinopsis != null && lain.sinopsis != null) {
            String[] kataA = this.sinopsis.toLowerCase().trim().split("\\s+");
            String[] kataB = lain.sinopsis.toLowerCase().trim().split("\\s+");
            int cocok = 0;
            for (String ka : kataA)
                for (String kb : kataB)
                    if (ka.equals(kb)) { cocok++; break; }
            int maxKata = Math.max(kataA.length, kataB.length);
            skor += maxKata == 0 ? 1 : (double) cocok / maxKata;
        }

        return (skor / totalAtribut) * 100.0;
    }

    public Buku copy() {
        Author authorCopy = (this.author != null) ? this.author.copy() : null;
        return new Buku(this.judul, this.tahun, this.halaman, authorCopy, this.sinopsis);
    }

    public void displayJudul() {
        System.out.println("Buku              : " + judul);
        author.displayAuthor();
        System.out.println("Halaman           : " + halaman);
        System.out.println("Tahun Penerbitan  : " + tahun);
        System.out.println("Sinopsis          : " + sinopsis);
        System.out.println("Jumlah Kata       : " + hitungJumlahKata() + " kata");
        System.out.println("------------------");
    }
}