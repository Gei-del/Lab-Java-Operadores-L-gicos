import java.util.Scanner;

public class ValidadorPerfilUsuario {
    public static void main(String[] args) {

        // inicio preparar los datos
        Scanner sc = new Scanner(System.in);

        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;


        System.out.print("Ingrese su nombre de usuario: ");
        nombreUsuario = sc.nextLine();

        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();

        System.out.print("Ingrese su saldo en la cuenta: ");
        saldoCuenta = sc.nextDouble();

        // buffer - memoria temporal
        sc.nextLine();

        System.out.print("¿Es usuario premium? (true/false): ");
        esPremium = sc.nextBoolean();

        // validacion de datos

        boolean accesoExclusivo = edad >= 18 && esPremium;

        boolean calificaPromocion = saldoCuenta > 1000 || edad < 25;

        boolean perfilIncompleto = (saldoCuenta == 0) || !nombreUsuario.equals("invitado");

        boolean perfilActivoTotal = !perfilIncompleto && (accesoExclusivo || calificaPromocion);

        // resultado final
        System.out.println("\n----- RESULTADO DEL PERFIL -----");
        System.out.println("Nombre: " + nombreUsuario);
        System.out.println("Edad: " + edad);
        System.out.println("Saldo en cuenta: " + saldoCuenta);
        System.out.println("Usuario Premium: " + esPremium);

        System.out.println("\nAcceso Exclusivo: " + accesoExclusivo);
        System.out.println("Califica para Promoción: " + calificaPromocion);
        System.out.println("Perfil Incompleto: " + perfilIncompleto);
        System.out.println("Perfil Activo Total: " + perfilActivoTotal);

        sc.close();
    }
}
