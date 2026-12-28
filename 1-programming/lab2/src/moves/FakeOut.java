package moves;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.PhysicalMove;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public final class FakeOut extends PhysicalMove {
    public FakeOut() {
        super(Type.NORMAL, 40, 100, 3, 1);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        Effect.flinch(p);
    }

    @Override
    protected String describe() {
        return "uses Fake Out";
    }
}