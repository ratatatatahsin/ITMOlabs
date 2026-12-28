package pokemons;

import ru.ifmo.se.pokemon.Type;
import moves.*;

public final class Hypno extends Drowzee {
    public Hypno(String name, int level) {
        super(name, level);
        setType(Type.PSYCHIC);
        setStats(85, 73, 70, 73, 115, 67);
        setMove(new FakeOut(), new Overheat(), new DoubleTeam());
    }
}