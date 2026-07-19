import java.util.Scanner;
import java.util.Random;

public class Adivinanza {
    public static void main(String[] args) {
        // Crear objetos para entrada de usuario y números aleatorios
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        // Generar número aleatorio entre 1 y 10
        int numeroSecreto = random.nextInt(10) + 1;
        int intentos = 0;
        int maxIntentos = 3;
        boolean acertado = false;
        
        System.out.println("🎯 ¡BIENVENIDO AL JUEGO DE ADIVINANZA!");
        System.out.println("🔢 He pensado un número entre 1 y 10");
        System.out.println("💡 Tienes " + maxIntentos + " intentos para adivinarlo");
        System.out.println("➖➖➖➖➖➖➖➖➖➖➖➖➖➖➖");
        
        // Bucle principal del juego
        while (intentos < maxIntentos && !acertado) {
            System.out.print("\n📝 Intento #" + (intentos + 1) + ": Ingresa un número: ");
            
            // Validar que el usuario ingrese un número
            while (!scanner.hasNextInt()) {
                System.out.print("❌ Error: Ingresa un número válido: ");
                scanner.next(); // Limpiar entrada incorrecta
            }
            
            int numeroUsuario = scanner.nextInt();
            intentos++;
            
            // Comparar el número del usuario con el secreto
            if (numeroUsuario == numeroSecreto) {
                acertado = true;
                System.out.println("\n🎉 ¡FELICITACIONES! ¡ADIVINASTE EL NÚMERO!");
                System.out.println("✅ Lo lograste en " + intentos + " intentos");
            } else if (numeroUsuario < numeroSecreto) {
                System.out.println("📈 El número es MAYOR que " + numeroUsuario);
            } else {
                System.out.println("📉 El número es MENOR que " + numeroUsuario);
            }
            
            // Mostrar intentos restantes
            if (!acertado) {
                int intentosRestantes = maxIntentos - intentos;
                if (intentosRestantes > 0) {
                    System.out.println("💪 Te quedan " + intentosRestantes + " intentos");
                }
            }
        }
        
        // Mensaje si no acertó
        if (!acertado) {
            System.out.println("\n😢 ¡AGOTASTE TUS INTENTOS!");
            System.out.println("🔍 El número secreto era: " + numeroSecreto);
        }
        
        System.out.println("\n👋 ¡Gracias por jugar!");
        scanner.close();
    }
}