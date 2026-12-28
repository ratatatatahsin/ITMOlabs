package pokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import moves.*;

public final class Latias extends Pokemon {
    public Latias(String name, int level) {
        super(name, level);
        setType(Type.DRAGON, Type.PSYCHIC);
        setStats(80, 80, 90, 110, 130, 110);
        setMove(new FakeOut(), new Swagger());
    }
}