import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        
        // Bucle que se repite hasta que el usuario elija salir
        while (opcion != 3) {
            // Mostramos el menu
            System.out.println("\nCIFRADO CÉSAR");
            System.out.println("1. Cifrar texto");
            System.out.println("2. Descifrar texto");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiamos el buffer
            
            // Segun la opción elegida
            if (opcion == 1) {
                // Cifrar
                System.out.print("Ingresa el texto: ");
                String texto = sc.nextLine();
                System.out.print("Ingresa el desplazamiento: ");
                int desplazamiento = sc.nextInt();
                
                String textoCifrado = cifrar(texto, desplazamiento);
                System.out.println("Texto cifrado: " + textoCifrado);
                
            } else if (opcion == 2) {
                // Descifrar
                System.out.print("Ingresa el texto cifrado: ");
                String texto = sc.nextLine();
                System.out.print("Ingresa el desplazamiento: ");
                int desplazamiento = sc.nextInt();
                
                String textoDescifrado = descifrar(texto, desplazamiento);
                System.out.println("Texto descifrado: " + textoDescifrado);
                
            } else if (opcion == 3) {
                // Salir
                System.out.println("¡Hasta luego!");
            } else {
                System.out.println("Opción inválida");
            }
        }
        
        sc.close();
    }
    
    // Método que cifra el texto
    public static String cifrar(String texto, int desplazamiento) {
        String resultado = "";
        
        // Recorremos cada letra del texto
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            
            // Si es una letra mayúscula
            if (c >= 'A' && c <= 'Z') {
                // Aplicamos el desplazamiento y lo mantenemos en A-Z
                c = (char) ((c - 'A' + desplazamiento) % 26 + 'A');
            }
            // Si es una letra minúscula
            else if (c >= 'a' && c <= 'z') {
                // Aplicamos el desplazamiento y lo mantenemos en a-z
                c = (char) ((c - 'a' + desplazamiento) % 26 + 'a');
            }
            // Si no es letra (espacio, número, etc), se queda igual
            
            resultado += c;
        }
        
        return resultado;
    }
    
    // Método que descifra el texto
    public static String descifrar(String texto, int desplazamiento) {
        // Para descifrar, simplemente ciframos con desplazamiento negativo
        return cifrar(texto, -desplazamiento);
    }
}