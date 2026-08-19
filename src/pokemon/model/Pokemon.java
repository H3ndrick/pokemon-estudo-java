package pokemon.model;

import java.util.List;
import java.util.ArrayList;

public class Pokemon {
    //atributos
    private String nome;
    private int lvl;
    
    private double xp;
    
    private int maxHP;
    private int hpAtual;
    
    //TODO: Os atributos existem, mas ainda não estão implementados funcionalmente.
    private int attack;
    private int defense;
    private int spAtk;
    private int spDef;
    private int speed;
    
    private Tipo tipo;
    private Tipo tipoSecundario;
    
    //TODO: lista de moves
    private List<Move> moves;
    
    //metodos
    public Pokemon(String nome, int lvl, Tipo tipo){
        this.setNome(nome);
        this.setLvl(lvl);
        //TODO: decidir como será o calculo de hp a partir dos status base e lvl do pokémon.
        this.setMaxHP(10);
        this.setHpAtual(this.getMaxHP());
        this.setTipo(tipo);
        this.moves = new ArrayList<>();
    }
    
    public void sofrerDano(int dano){
        this.setHpAtual(Math.max(0, this.getHpAtual() - dano));
    }
    
    public boolean isDerrotado(){
        return this.getHpAtual() <= 0;
    }
    
    public void atacar(int movimentoId, Pokemon alvo){
        Move move = this.moves.get(movimentoId);
        int danoBaseMove = move.getPower();
        int danoCausado = this.calcularDano(danoBaseMove, alvo.getFraqueza());
        alvo.sofrerDano(danoCausado);
        //TODO: após a fase de testes remover esse log utilizado para validar os métodos.
        System.out.println(this.nome + " atacou " + alvo.getNome() + " com " + move.getMoveNome());
    }
    
    //TODO: será substituído no Card de cálculo de dano.
    public int calcularDano(int danoBase, Tipo fraqueza){
        int danoFinal = danoBase;
        
        if (fraqueza != null && (fraqueza == this.getTipo() || fraqueza == this.getTipoSecundario())){
            danoFinal *= 2;
        }
        
        return danoFinal;
    }

    //getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getLvl() {
        return lvl;
    }

    public void setLvl(int lvl) {
        this.lvl = lvl;
    }

    public double getXp() {
        return xp;
    }

    public void setXp(double xp) {
        this.xp = xp;
    }

    public int getMaxHP() {
        return maxHP;
    }

    public void setMaxHP(int maxHP) {
        this.maxHP = maxHP;
    }

    public int getHpAtual() {
        return hpAtual;
    }

    public void setHpAtual(int hpAtual) {
        this.hpAtual = hpAtual;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getSpAtk() {
        return spAtk;
    }

    public void setSpAtk(int spAtk) {
        this.spAtk = spAtk;
    }

    public int getSpDef() {
        return spDef;
    }

    public void setSpDef(int spDef) {
        this.spDef = spDef;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public Tipo getTipoSecundario() {
        return tipoSecundario;
    }

    public void setTipoSecundario(Tipo tipoSecundario) {
        this.tipoSecundario = tipoSecundario;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void addMove(Move move){
        this.getMoves().add(move);
    }
    
    public Tipo getFraqueza(){
        return this.getTipo().getFraqueza();
    }
    
    

    @Override
    public String toString() {
        return "Pokemon{" + "nome=" + nome + ", lvl=" + lvl + ", xp=" + xp + ", maxHP=" + maxHP + ", hpAtual=" + hpAtual + ", attack=" + attack + ", defense=" + defense + ", spAtk=" + spAtk + ", spDef=" + spDef + ", speed=" + speed + ", tipo=" + tipo + ", tipoSecundario=" + tipoSecundario + ", moves=" + moves + '}';
    }
    
}
