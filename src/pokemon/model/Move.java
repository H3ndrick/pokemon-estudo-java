package pokemon.model;

public class Move {
    //TODO: categoria do move
    private String moveNome;
    private Tipo tipo;
    private int power;
    private int accuracy;
    private int ppMax;
    private int ppAtual;
    
    public Move(String moveNome, Tipo tipo, int power, int accuracy, int ppMax){
        this.setMoveNome(moveNome);
        this.setTipo(tipo);
        this.setPower(power);
        this.setAccuracy(accuracy);
        this.setPPMax(ppMax);
        this.setPPAtual(this.getPPMax());
    }
    
    public String getMoveNome(){
        return this.moveNome;
    }
    
    public void setMoveNome(String moveNome){
        this.moveNome = moveNome;
    }
    
    public Tipo getTipo(){
        return this.tipo;
    }
    
    public void setTipo(Tipo tipo){
        this.tipo = tipo;
    }
    
    public int getPower(){
        return this.power; 
    }
    
    public void setPower(int power){
        this.power = power;
    }
    
    public int getAccuracy(){
        return this.accuracy; 
    }
    
    public void setAccuracy(int accuracy){
        this.accuracy = accuracy;
    }
    
    public int getPPMax(){
        return this.ppMax; 
    }
    
    public void setPPMax(int ppMax){
        this.ppMax = ppMax;
    }
    
    public int getPPAtual(){
        return this.ppAtual; 
    }
    
    public void setPPAtual(int ppAtual){
        this.ppAtual = ppAtual;
    }

    @Override
    public String toString() {
        return "Move{" + "moveNome=" + moveNome + ", tipo=" + tipo + ", power=" + power + ", accuracy=" + accuracy + ", ppMax=" + ppMax + ", ppAtual=" + ppAtual + '}';
    }
}
