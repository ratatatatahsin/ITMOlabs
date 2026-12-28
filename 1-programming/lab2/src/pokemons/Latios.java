package pokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import moves.*;

public final class Latios extends Pokemon {
    public Latios(String name, int level) {
        super(name, level);
        setType(Type.DRAGON, Type.PSYCHIC);
        setStats(80, 90, 80, 130, 110, 110);
        setMove(new FakeOut(), new Swagger(), new IceBeam());
    }
}