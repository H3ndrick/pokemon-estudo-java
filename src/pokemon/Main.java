package pokemon;

import pokemon.model.Pokemon;
import pokemon.model.Tipo;

public class Main {
    public static void main(String[] args) {
        Tipo Eletrico = new Tipo("Eletrico");
        Tipo Fogo = new Tipo("Fogo");
        Tipo Agua = new Tipo("Fogo", Eletrico);
        Tipo Grama = new Tipo("Fogo", Fogo);
        Fogo.setFraqueza(Agua);
        
        Pokemon pikachu = new Pokemon("Pikachu", 5, Eletrico);
        
        System.out.println(pikachu);
        
        Pokemon charmander = new Pokemon("Charmander", 5, Fogo);
        
        System.out.println(charmander);
        
        pikachu.atacar(0, charmander);
        
        System.out.println(charmander);
    }
}
