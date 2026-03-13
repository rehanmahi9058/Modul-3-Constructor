// FILE: Kategori.java

public class Kategori {

    // ─── Constructor ──────────────────────────────────────────
    public Kategori() {}

    // ─── simpanFile (tanpa royalti) ───────────────────────────
    // FIX: tidak memakai try-catch, pakai throws
    //      delegasi ke Buku.simpanFile agar tidak duplikasi logika
    public void simpanFile(String judul, String penulis, int tahunTerbit, int tahunCetak,
                           int halaman, String sinopsis) throws java.io.IOException {
        Author author = new Author(penulis);
        Buku   buku   = new Buku(judul, tahunTerbit, halaman, author, sinopsis);
        String namaFile = judul.replaceAll("[^a-zA-Z0-9]", "_") + ".txt";
        buku.simpanFile(namaFile);
    }

    // ─── simpanFile (dengan royalti) ──────────────────────────
    // FIX: tidak memakai try-catch, pakai throws
    public void simpanFile(String judul, String penulis, int tahunTerbit, int tahunCetak,
                           int halaman, String sinopsis, double royalti) throws java.io.IOException {
        Author author = new Author(penulis);
        // FIX: constructor Buku menerima royalti dalam persen, konversi dilakukan di dalam Buku
        Buku   buku   = new Buku(judul, tahunTerbit, halaman, author, sinopsis, royalti);
        String namaFile = judul.replaceAll("[^a-zA-Z0-9]", "_") + ".txt";
        buku.simpanFile(namaFile);
    }

    // ─── displayTeknologi ─────────────────────────────────────
    public void displayTeknologi() {
        String[] judul   = {"Sistem Operasi Modern", "Rekayasa Perangkat Lunak", "Deep Learning Concepts", "Cyber Security Defense", "Jaringan Komputer Global"};
        String[] author  = {"Andi Wijaya & Budi Santoso", "Clara Hart", "David Lee & Kevin Miles", "Elsa Putri", "Michael Chen & Andi Wijaya"};
        int[]    tahun   = {2019, 2018, 2021, 2020, 2017};
        int[]    halaman = {420, 385, 510, 295, 460};
        String[] sinopsis = {
            "Buku ini membahas konsep sistem operasi modern secara mendalam dan komprehensif untuk pemula",
            "Panduan lengkap rekayasa perangkat lunak mencakup desain arsitektur dan manajemen proyek teknologi",
            "Pengantar mendalam tentang machine learning dan deep neural network untuk aplikasi kecerdasan buatan",
            "Strategi pertahanan siber terkini untuk melindungi sistem dari ancaman digital yang terus berkembang",
            "Konsep dasar dan lanjutan jaringan komputer global mencakup protokol komunikasi dan infrastruktur internet"
        };

        System.out.println("Teknologi: ");
        for (int i = 0; i < judul.length; i++) {
            Author penulis = new Author(author[i]);
            Buku buku = new Buku(judul[i], tahun[i], halaman[i], penulis, sinopsis[i]);
            buku.displayJudul();
        }
    }

    // ─── displayFilsafat ──────────────────────────────────────
    public void displayFilsafat() {
        String[] judul   = {"Eksistensialisme Modern", "Etika dan Moralitas Global", "Logika Kritis & Analisis", "Filsafat Ilmu Pengetahuan", "Pemikiran Tokoh Dunia"};
        String[] author  = {"Dr. Samuel R", "Prof. Helena Wiratama & Dr. Gustaf Y", "Nico Pramana", "Dr. Karen Widjaya", "Prof. Albert S & Dr. Hannah Cole"};
        int[]    tahun   = {2014, 2019, 2017, 2016, 2021};
        int[]    halaman = {320, 402, 298, 355, 440};
        String[] sinopsis = {
            "Eksplorasi mendalam tentang eksistensialisme sebagai aliran filsafat yang mempengaruhi pemikiran manusia modern",
            "Kajian etika dan moralitas dalam konteks global yang terus berubah di era modern ini",
            "Panduan praktis berpikir kritis dan analitis untuk memecahkan masalah kompleks kehidupan sehari-hari",
            "Telaah filsafat ilmu pengetahuan tentang bagaimana manusia membangun dan memvalidasi pengetahuan ilmiah",
            "Kumpulan pemikiran tokoh filsafat dunia yang membentuk peradaban dan cara pandang manusia modern"
        };

        System.out.println("Filsafat: ");
        for (int i = 0; i < judul.length; i++) {
            Author penulis = new Author(author[i]);
            Buku buku = new Buku(judul[i], tahun[i], halaman[i], penulis, sinopsis[i]);
            buku.displayJudul();
        }
    }

    // ─── displaySejarah ───────────────────────────────────────
    public void displaySejarah() {
        String[] judul   = {"Peradaban Dunia", "Sejarah Nusantara", "Revolusi Industri Eropa", "Perang Dunia & Dampaknya", "Jejak Kolonialisme Asia"};
        String[] author  = {"Dr. Yusuf Hakim", "Prof. Made Santika", "Dr. Colin Rogers & Dr. Peter Smith", "Dr. Hanura Wijaya", "Dr. Michael Tan & Dr. Louis Chen"};
        int[]    tahun   = {2015, 2021, 2018, 2017, 2022};
        int[]    halaman = {510, 440, 389, 425, 470};
        String[] sinopsis = {
            "Perjalanan panjang peradaban manusia dari zaman kuno hingga era modern yang penuh dinamika sejarah",
            "Kisah sejarah nusantara yang kaya dari masa kerajaan kuno hingga terbentuknya bangsa Indonesia merdeka",
            "Analisis mendalam revolusi industri Eropa dan dampaknya terhadap perubahan sosial ekonomi masyarakat dunia",
            "Dokumentasi lengkap perang dunia beserta dampak jangka panjang terhadap tatanan politik internasional",
            "Penelusuran jejak kolonialisme di Asia dan perjuangan rakyat dalam merebut kemerdekaan dari penjajah"
        };

        System.out.println("Sejarah: ");
        for (int i = 0; i < judul.length; i++) {
            Author penulis = new Author(author[i]);
            Buku buku = new Buku(judul[i], tahun[i], halaman[i], penulis, sinopsis[i]);
            buku.displayJudul();
        }
    }

    // ─── displayAgama ─────────────────────────────────────────
    public void displayAgama() {
        String[] judul   = {"Makna Pengabdian", "Sejarah Peradaban Islam", "Spiritualitas Modern", "Filsafat Ketuhanan", "Kearifan Lintas Iman"};
        String[] author  = {"Ust. Rahman Idris", "Prof. Hamzah Al-Jabbar", "Pastor Daniel & Bhante Surya", "Dr. Alvino Hadi", "Imam Faisal & Pastor Michael"};
        int[]    tahun   = {2013, 2020, 2019, 2016, 2022};
        int[]    halaman = {275, 520, 360, 410, 395};
        String[] sinopsis = {
            "Refleksi mendalam tentang makna pengabdian sejati kepada Tuhan dalam kehidupan sehari-hari yang penuh tantangan",
            "Perjalanan agung peradaban Islam dari masa Rasulullah hingga kejayaan kekhalifahan di berbagai penjuru dunia",
            "Panduan menemukan kedamaian spiritual di tengah hiruk pikuk kehidupan modern yang penuh tekanan dan distraksi",
            "Kajian filosofis tentang konsep ketuhanan dalam berbagai tradisi keagamaan dan pemikiran manusia sepanjang zaman",
            "Eksplorasi nilai-nilai kearifan yang melampaui batas agama demi membangun harmoni kehidupan antar umat beragama"
        };

        System.out.println("Agama: ");
        for (int i = 0; i < judul.length; i++) {
            Author penulis = new Author(author[i]);
            Buku buku = new Buku(judul[i], tahun[i], halaman[i], penulis, sinopsis[i]);
            buku.displayJudul();
        }
    }

    // ─── displayPsikologi ─────────────────────────────────────
    public void displayPsikologi() {
        String[] judul   = {"Mental Health Awareness", "Psikologi Perkembangan Anak", "Behavior & Cognitive Study", "Terapi Emosional Modern", "Personality & Social Behavior"};
        String[] author  = {"Dr. Karina S", "Dr. Felicia Amara", "Dr. Michael Stanford & Dr. Reina Lee", "Dr. Fathur Rahman", "Prof. Livia Tan & Dr. Andrew Park"};
        int[]    tahun   = {2021, 2017, 2018, 2019, 2022};
        int[]    halaman = {412, 350, 478, 390, 508};
        String[] sinopsis = {
            "Panduan komprehensif mengenali dan mengatasi masalah kesehatan mental untuk hidup yang lebih sehat dan bahagia",
            "Telaah ilmiah tumbuh kembang psikologi anak dari masa bayi hingga remaja beserta faktor yang mempengaruhinya",
            "Studi mendalam tentang perilaku manusia dan proses kognitif yang membentuk keputusan dan interaksi sosial",
            "Teknik-teknik terapi emosional modern yang terbukti efektif membantu individu mengelola trauma dan tekanan batin",
            "Analisis kepribadian dan dinamika perilaku sosial manusia dalam berbagai konteks kehidupan bermasyarakat modern"
        };

        System.out.println("Psikologi: ");
        for (int i = 0; i < judul.length; i++) {
            Author penulis = new Author(author[i]);
            Buku buku = new Buku(judul[i], tahun[i], halaman[i], penulis, sinopsis[i]);
            buku.displayJudul();
        }
    }

    // ─── displayPolitik ───────────────────────────────────────
    public void displayPolitik() {
        String[] judul   = {"Geopolitik Asia", "Diplomasi Global", "Ideologi Dunia Modern", "Kekuasaan & Kebijakan Publik", "Strategi Pertahanan Negara"};
        String[] author  = {"Dr. Adrian Yusuf", "Dr. Diana Kusuma & Dr. Lionel Park", "Prof. Harun Jatmiko", "Dr. Fabian Utama", "Dr. Hong Lee & Prof. Andrei Sergei"};
        int[]    tahun   = {2016, 2022, 2018, 2017, 2021};
        int[]    halaman = {399, 450, 380, 470, 520};
        String[] sinopsis = {
            "Analisis dinamika geopolitik kawasan Asia yang terus bergeser akibat rivalitas kekuatan besar dunia modern",
            "Seni dan ilmu diplomasi global dalam menjaga perdamaian dan kepentingan nasional di forum internasional",
            "Peta ideologi-ideologi besar dunia modern dan pengaruhnya terhadap sistem pemerintahan berbagai negara",
            "Kajian mendalam tentang mekanisme kekuasaan dan proses perumusan kebijakan publik dalam negara demokratis",
            "Strategi dan doktrin pertahanan negara modern menghadapi ancaman konvensional dan non-konvensional masa kini"
        };

        System.out.println("Politik: ");
        for (int i = 0; i < judul.length; i++) {
            Author penulis = new Author(author[i]);
            Buku buku = new Buku(judul[i], tahun[i], halaman[i], penulis, sinopsis[i]);
            buku.displayJudul();
        }
    }

    // ─── displayFiksi ─────────────────────────────────────────
    public void displayFiksi() {
        String[] judul   = {"Langit Tanpa Bintang", "Petualangan Dunia Ajaib", "Misteri Rumah Kabut", "Legenda Negeri Akar", "Cyber City Chronicles"};
        String[] author  = {"Raka Pradana", "Liona Grace", "K. Mahendra & S. Alvaro", "Vera Kencana", "Dr. Kevin Sparks & Ayla Moon"};
        int[]    tahun   = {2015, 2019, 2021, 2017, 2023};
        int[]    halaman = {320, 388, 450, 410, 530};
        String[] sinopsis = {
            "Kisah seorang pemuda yang berjuang menemukan cahaya harapan di tengah kegelapan dunia yang kehilangan bintangnya",
            "Petualangan seru seorang anak pemberani yang terjebak di dunia ajaib penuh makhluk magis dan teka-teki misterius",
            "Misteri mendebarkan di sebuah rumah tua berkabut yang menyimpan rahasia gelap keluarga selama puluhan tahun",
            "Legenda epik negeri akar tempat pohon-pohon raksasa menyimpan kekuatan gaib dan takdir pahlawan terakhir",
            "Petualangan seorang hacker muda di kota masa depan yang dikuasai korporasi dan kecerdasan buatan yang jahat"
        };

        System.out.println("Fiksi: ");
        for (int i = 0; i < judul.length; i++) {
            Author penulis = new Author(author[i]);
            Buku buku = new Buku(judul[i], tahun[i], halaman[i], penulis, sinopsis[i]);
            buku.displayJudul();
        }
    }
}