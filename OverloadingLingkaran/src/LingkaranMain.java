public class LingkaranMain {
    public static void main(String[] args){
        Lingkaran l = new Lingkaran(3);
        l.setTinggi(10);
        l.displayMessage();
        Lingkaran l2 = new Lingkaran(4, 10);
        l2.displayMessage();
        Lingkaran lString = new Lingkaran("50","10");
        lString.displayMessage();
    }
}
