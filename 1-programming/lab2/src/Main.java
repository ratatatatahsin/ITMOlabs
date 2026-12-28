import ru.ifmo.se.pokemon.Battle;
import pokemons.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        b.addAlly(new Natu("Natu", 1));
        b.addAlly(new Drowzee("Drowzee", 1));
        b.addAlly(new Latias("Latias", 1));

        b.addFoe(new Hypno("Hypno", 1));
        b.addFoe(new Latios("Latios", 1));
        b.addFoe(new Kyogre("Kyogre", 1));

        b.go();
    }
}