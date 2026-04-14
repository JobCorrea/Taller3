// public class Banco {
//     double saldo; // atributo NO estático

//     //método static intentando acceder a atributo no estático
//     public static void modificarSaldo(double nuevoSaldo) {
//         saldo = nuevoSaldo; // Error de compilación
//         System.out.println("Saldo: " + saldo); // Error de compilación
//     }
// }
//Error-error: non-static variable saldo cannot be referenced from a static context
/*¿Por qué sucede? Porque static pertenece a la clase y existe aunque no haya 
objetos creados, en cambio saldo pertenece a cada objeto individualmente. Java no sabe a cuál objeto le quieres modificar el saldo. */
        
        //EJEMPLO CORREGIDO

    public class Banco {
    private static double saldo; //ahora ambos son static

    public static void modificarSaldo(double nuevoSaldo) {
        saldo = nuevoSaldo;
        System.out.println("Saldo: " + saldo);
    }
}