import java.util.Scanner;

public class Main {
    public static void main(String args[]) throws java.io.IOException {
        Scanner  input    = new Scanner(System.in);
        Kategori genre    = new Kategori();
        boolean  keluar   = false;

        System.out.println("Selamat datang di Perpustakaan UB");
        System.out.println();

        while (keluar == false) {
            System.out.println();
            System.out.println("Kategori : ");
            System.out.println("1.  Teknologi");
            System.out.println("2.  Filsafat");
            System.out.println("3.  Sejarah");
            System.out.println("4.  Agama");
            System.out.println("5.  Psikologi");
            System.out.println("6.  Politik");
            System.out.println("7.  Fiksi");
            System.out.println("8.  Tampilkan Semua");
            System.out.println("9.  Kesamaan");
            System.out.println("10. Menyimpan File");
            System.out.println("11. Tampilkan tambahan");
            System.out.println("12. Keluar");
            System.out.println();
            System.out.print("Pilih kategori yang anda inginkan (1-12): ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    genre.displayTeknologi();
                    break;

                case 2:
                    genre.displayFilsafat();
                    break;

                case 3:
                    genre.displaySejarah();
                    break;

                case 4:
                    genre.displayAgama();
                    break;

                case 5:
                    genre.displayPsikologi();
                    break;

                case 6:
                    genre.displayPolitik();
                    break;

                case 7:
                    genre.displayFiksi();
                    break;

                case 8:
                    genre.displayTeknologi();
                    genre.displayFilsafat();
                    genre.displaySejarah();
                    genre.displayAgama();
                    genre.displayPsikologi();
                    genre.displayPolitik();
                    genre.displayFiksi();
                    break;

                case 9:
                    Author penulisA = new Author("Andi Wijaya & Budi Santoso");
                    Buku bukuA = new Buku(
                        "Sistem Operasi Modern", 2019, 420, penulisA,
                        "Buku ini membahas konsep sistem operasi modern secara mendalam dan komprehensif untuk pemula"
                    );

                    Buku bukuB = bukuA.copy();

                    System.out.println("=== BUKU ASLI ===");
                    bukuA.displayJudul();

                    System.out.println("=== HASIL COPY ===");
                    bukuB.displayJudul();

                    System.out.println("Jumlah kata sinopsis buku asli : " + bukuA.hitungJumlahKata() + " kata");
                    System.out.printf("Tingkat kesamaan bukuA vs bukuB : %.2f%%%n%n", bukuA.cekKesamaan(bukuB));

                    Author penulisC = new Author("Clara Hart");
                    Buku bukuC = new Buku(
                        "Rekayasa Perangkat Lunak", 2018, 385, penulisC,
                        "Panduan lengkap rekayasa perangkat lunak mencakup desain arsitektur dan manajemen proyek teknologi"
                    );

                    System.out.println("=== BUKU BERBEDA ===");
                    bukuC.displayJudul();
                    System.out.printf("Tingkat kesamaan bukuA vs bukuC : %.2f%%%n", bukuA.cekKesamaan(bukuC));
                    break;

                case 10:
                    input.nextLine();

                    System.out.print("Masukkan judul : ");
                    String inputJudul = input.nextLine();
                    System.out.print("Masukkan penulis : ");
                    String inputPenulis = input.nextLine();
                    System.out.print("Masukkan tahun penerbitan : ");
                    int inputTahun = input.nextInt();
                    System.out.print("Masukkan halaman : ");
                    int inputHalaman = input.nextInt();
                    input.nextLine();
                    System.out.print("Masukkan sinopsis : ");
                    String inputSinopsis = input.nextLine();
                    genre.simpanFile(inputJudul, inputPenulis, inputTahun, inputTahun, inputHalaman, inputSinopsis);

                    System.out.print("Masukkan judul : ");
                    String inputJudul1 = input.nextLine();
                    System.out.print("Masukkan penulis : ");
                    String inputPenulis1 = input.nextLine();
                    System.out.print("Masukkan tahun penerbitan : ");
                    int inputTahun1 = input.nextInt();
                    System.out.print("Masukkan halaman : ");
                    int inputHalaman1 = input.nextInt();
                    input.nextLine();
                    System.out.print("Masukkan sinopsis : ");
                    String inputSinopsis1 = input.nextLine();
                    System.out.print("Masukkan royalti (dalam persen) : ");
                    double inputRoyalti1 = input.nextDouble()/100;
                    genre.simpanFile(inputJudul1, inputPenulis1, inputTahun1, inputTahun1, inputHalaman1, inputSinopsis1, inputRoyalti1);
                    break;

                case 11:
                    input.nextLine();
                    System.out.print("Masukkan path file yang ingin dibaca : ");
                    String pathFile = input.nextLine();
                    Buku bukuDariFile = new Buku();
                    bukuDariFile.bacaFile(pathFile);
                    System.out.println("\n=== ISI BUKU DARI FILE ===");
                    bukuDariFile.displayJudul();

                    System.out.print("Masukkan harga buku (Rp) : ");
                    double harga = input.nextDouble();
                    System.out.print("Masukkan jumlah terjual bulan ini : ");
                    int terjual = input.nextInt();

                    System.out.println("\n=== ROYALTI DEFAULT ===");
                    System.out.printf("Royalti : Rp %.2f%n", bukuDariFile.hitungRoyalti(harga, terjual));

                    System.out.print("\nMasukkan persentase royalti custom (%%) : ");
                    double persenCustom = input.nextDouble();

                    System.out.println("\n=== ROYALTI CUSTOM ===");
                    System.out.printf("Royalti : Rp %.2f%n", bukuDariFile.hitungRoyalti(harga, terjual, persenCustom));
                    break;

                case 12:
                    keluar = true;
                    System.out.println("Terima kasih! Sampai jumpa.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }
}