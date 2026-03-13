public class Author {

    String[] nama = new String[3];

    Author() {}

    Author(String nama) {
        String[] temp = nama.split("&");
        for (int i = 0; i < temp.length; i++) {
            this.nama[i] = temp[i].trim();
        }
    }

    public String getNama() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nama.length; i++) {
            if (nama[i] != null) {
                if (sb.length() > 0) sb.append(" & ");
                sb.append(nama[i]);
            }
        }
        return sb.toString();
    }

    public void displayAuthor() {
        System.out.print("Author: ");
        for (int i = 0; i < nama.length - 1; i++) {
            if (nama[i] == null) {
            } else {
                System.out.print(nama[i]);
            }
            if (nama[i + 1] == null || i == nama.length - 2) {
            } else {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public Author copy() {
        Author hasil = new Author();
        for (int i = 0; i < this.nama.length; i++) {
            hasil.nama[i] = this.nama[i];
        }
        return hasil;
    }

    public double cekKesamaan(Author lain) {
        int sama = 0;
        int total = 0;
        for (int i = 0; i < nama.length; i++) {
            String a = this.nama[i];
            String b = lain.nama[i];
            if (a != null || b != null) {
                total++;
                if (a != null && a.equals(b)) sama++;
            }
        }
        return total == 0 ? 100.0 : (sama * 100.0 / total);
    }

}