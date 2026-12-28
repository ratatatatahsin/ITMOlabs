package pokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import moves.*;

public final class Kyogre extends Pokemon {
    public Kyogre(String name, int level) {
        super(name, level);
        setType(Type.WATER);
        setStats(100, 100, 90, 150, 140, 90);
        setMove(new FakeOut(), new Swagger(), new IceBeam(), new QuickAttack());
    }
}