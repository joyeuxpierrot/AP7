package AP7.AP7_1;

public class Retangulo {
    private double altura, largura;

    Retangulo() {
        this.altura = 1;
        this.largura = 1;
    }

    public double getAltura () {
        return altura;
    }

    public double getLargura () {
        return largura;
    }

    public void setAltura (double alt) {
        if (alt > 0.0 && alt < 20.0) {
            this.altura = alt;
        }
    }

    public void setLargura (double larg) {
        if (larg > 0.0 && larg < 20.0) {
            this.largura = larg;
        }
    }

    public double calcularPerimetro () {
        return (2*this.altura)+(2*this.largura);
    }

    public double calcularArea () {
        return this.altura*this.largura;
    }

}