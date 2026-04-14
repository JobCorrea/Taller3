public class Coche {
    String marca;
    String modelo;

    static int contadorCoche = 0;

    public Coche(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
        contadorCoche ++;
    }

    public static void contadorCoche(){
        System.out.println("Coches creados: "+ contadorCoche);
    }
}
