package pokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;
import moves.*;

public class Drowzee extends Pokemon {
    public Drowzee(String name, int level) {
        super(name, level);
        setType(Type.PSYCHIC);
        setStats(60, 48, 45, 43, 90, 42);
        setMove(new FakeOut(), new Overheat(), new DoubleTeam(), new Tackle());
    }
}