package pokemon.model;

public class Move {
    private String moveNome;
    private Tipo tipo;
    private int power;
    private int accuracy;
    private int powerPoints;
    
    public Move(String moveNome, Tipo tipo, int power, int accuracy, int powerPoints){
        this.setMoveNome(moveNome);
        this.setTipo(tipo);
        this.setPower(power);
        this.setAccuracy(accuracy);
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
    
    public int getPP(){
        return this.powerPoints; 
    }
    
    public void setPP(int powerPoints){
        this.powerPoints = powerPoints;
    }

    @Override
    public String toString() {
        return "Move{" + "moveNome=" + moveNome + ", tipo=" + tipo + ", power=" + power + ", accuracy=" + accuracy + ", powerPoints=" + powerPoints + '}';
    }
}
