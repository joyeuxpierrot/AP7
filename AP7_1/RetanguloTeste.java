package AP7.AP7_1;

public class RetanguloTeste {
    public static void main(String[] args) {
        Retangulo obj = new Retangulo();
        obj.setAltura(0);
        obj.setLargura(0);
        System.out.println(obj.getAltura());
        System.out.println(obj.getLargura());

        obj.setAltura(21);
        obj.setLargura(21);
        System.out.println(obj.getAltura());
        System.out.println(obj.getLargura());

        obj.setAltura(5.2);
        obj.setLargura(3);
        System.out.println(obj.getAltura());
        System.out.println(obj.getLargura());
        System.out.printf("%.1f\n",obj.calcularArea());
        System.out.println(obj.calcularPerimetro());
    }
}
