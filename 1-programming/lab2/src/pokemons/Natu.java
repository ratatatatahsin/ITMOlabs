package pokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import moves.*;

public final class Natu extends Pokemon {
    public Natu(String name, int level) {
        super(name, level);
        setType(Type.PSYCHIC, Type.FLYING);
        setStats(40, 50, 45, 70, 45, 70);
        setMove(new FakeOut(), new BugBuzz(), new Acupressure(), new Telekinesis());
    }
}