public abstract class WR implements IUmrechnen{

    public double umrechnen(String variante, double betrag) {
        if (zustaendig(variante)){
            return getFaktor() * betrag;
        } else {
            throw  new IllegalArgumentException("Variante " + variante + " nicht erlaubt");
        }

    }
}