public class Main {

    public static void main(String[] args) {
        //Contador
        Coche c1 = new Coche("Toyota", "Corolla");
        Coche c2 = new Coche("Ford", "Mustang");
        Coche c3 = new Coche("Porshe", "CaimanS");

        Coche.contadorCoche();

        // Main probando las 4 operaciones
        System.out.println("_____________________________");
        System.out.println("Suma: " + Matematicas.suma(5, 7));
        System.out.println("Resta: " + Matematicas.resta(5, 7));    
        System.out.println("Multiplicacion: " + Matematicas.multiplicacion(5, 7));
        System.out.println("Division: " + Matematicas.division(10, 3));

        //Clase banco -- Sin crear objeto
        Banco.modificarSaldo(5000);
    }
}