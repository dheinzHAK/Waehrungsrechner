public class WREURO2Yen extends WR {

    public static final double KURS = 185.57;
    public static final String VARIANTE = "EURO2Yen";


    @Override
    public double getFaktor() {
        return KURS;
    }

    @Override
    public boolean zustaendig(String variante) {
        return VARIANTE.equalsIgnoreCase(variante);
    }
}
