package AP7.AP7_2.utilitario;

public class Contador {
    private int contarVezes;
    
    public Contador () {
        this.contarVezes = 0;
    }

    public Contador (int contarVezes){
        this.contarVezes = contarVezes;
    }

    public void zerarContador (){
        this.contarVezes = 0;
    }
    public void incrementarContador (){
        this.contarVezes++;
    }

    public int consultarContador (){
        return this.contarVezes;
    }
}

