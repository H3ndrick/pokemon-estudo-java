package pokemon.model;

//TODO: implementar tablea de efetividade
public class Tipo {
    private String nome;
    private Tipo fraqueza;
    
    public Tipo(String nome){
        this.setNome(nome);
    }
    
    public Tipo(String nome, Tipo fraqueza){
        this.setNome(nome);
        this.setFraqueza(fraqueza);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Tipo getFraqueza() {
        return fraqueza;
    }

    public void setFraqueza(Tipo fraqueza) {
        this.fraqueza = fraqueza;
    }

    @Override
    public String toString() {
        return "Tipo{" + "nome=" + nome + ", fraqueza=" + fraqueza + '}';
    }
}
