package pokemon;

import pokemon.model.Move;
import pokemon.model.Pokemon;
import pokemon.model.Tipo;

public class Main {
    public static void main(String[] args) {
        Tipo normal = new Tipo("Normal");
        Tipo eletrico = new Tipo("Eletrico");
        Tipo fogo = new Tipo("Fogo");
        Tipo agua = new Tipo("Agua", eletrico);
        Tipo grama = new Tipo("Grama", fogo);
        fogo.setFraqueza(agua);
        
        Move thunderShock = new Move("Thunder Shock", eletrico, 40, 100, 30); // categoria especial
        Move tackle = new Move("Tackle", normal, 35, 95, 35); //categoria físico
        Move ember = new Move("Ember", fogo, 40, 100, 25); //categoria especial
        
        Pokemon pikachu = new Pokemon("Pikachu", 5, eletrico);
        
        pikachu.addMove(thunderShock);
        pikachu.addMove(tackle);
        
        System.out.println(pikachu);
        
        Pokemon charmander = new Pokemon("Charmander", 5, fogo); 
        
        charmander.addMove(ember);
        charmander.addMove(tackle);
        
        System.out.println(charmander);
        
        pikachu.atacar(0, charmander);
        
        System.out.println(charmander);
    }
}
