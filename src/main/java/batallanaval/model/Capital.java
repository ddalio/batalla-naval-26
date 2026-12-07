package batallanaval.model;

/** Capital de cinco casilleros en linea. */
public class Capital extends Ship {

    public Capital(Player owner, Position origin, Orientation orientation) {
        super(owner, origin, orientation, 5);
    }

    @Override
    public String name() {
        return "Capital";
    }

    @Override
    public String symbol() {
        return "K";
    }

    @Override
    public int length() {
        return 5;
    }
}
