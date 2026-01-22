public class Main {
    public static void main(String[] args) {


        WR wr = new WREURO2Dollar();
       double d = wr.umrechnen("EURO2Dollar", 100);
        System.out.println("100 EUR in DOLLAR: "  + d);
        System.out.println(WREURO2Dollar.KURS);

        WR wr2 = new WREURO2Yen();
        double d2 = wr2.umrechnen("EURO2Yen", 100);
        System.out.printf("100 EUR in YEN: "  + d2);
    }
}
