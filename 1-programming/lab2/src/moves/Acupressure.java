package moves;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Stat;
import ru.ifmo.se.pokemon.StatusMove;
import ru.ifmo.se.pokemon.Type;

public final class Acupressure extends StatusMove {
    public Acupressure() {
        super(Type.NORMAL, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        Stat[] stats = {
            Stat.ATTACK, Stat.DEFENSE, Stat.SPECIAL_ATTACK,
            Stat.SPECIAL_DEFENSE, Stat.SPEED, Stat.ACCURACY, Stat.EVASION
        };
        int randomIndex = (int) (Math.random() * stats.length);
        p.setMod(stats[randomIndex], 2);
    }

    @Override
    protected String describe() {
        return "uses Acupressure";
    }
}