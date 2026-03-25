package PyPooEje1;

import java.util.*;

public class Principal {
    
    // Método para mostrar la información de un rectángulo
    public static void mostrarInformacionRectangulo(Rectangulo rect, String nombre) {
        System.out.println(nombre + ": " + rect.toString());
    }
    
    // Método de clase para obtener el rectángulo de sobreposición
    public static Rectangulo rectanguloSobre(Rectangulo r1, Rectangulo r2) {
        if (Verificador.seSobreponen(r1, r2)) {
            return Verificador.obtenerRectanguloSobreposicion(r1, r2);
        }
        return null;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar la capacidad máxima del contenedor
        System.out.print("Ingrese la capacidad máxima del contenedor de rectángulos: ");
        int capacidad = scanner.nextInt();
        ContainerRect contenedor = new ContainerRect(capacidad);
        
        System.out.println("\n=== Creación de Rectángulos ===");
        
        // Variable para controlar si se continúa creando rectángulos
        boolean continuar = true;
        
        while (continuar && !contenedor.estaLleno()) {
            System.out.println("\n--- Nuevo Rectángulo ---");
            
            // Crear Rectángulo
            System.out.println("Ingrese las coordenadas de la esquina 1 (x y): ");
            double x1 = scanner.nextDouble();
            double y1 = scanner.nextDouble();
            Coordenada c1 = new Coordenada(x1, y1);
            
            System.out.println("Ingrese las coordenadas de la esquina 2 (x y): ");
            double x2 = scanner.nextDouble();
            double y2 = scanner.nextDouble();
            Coordenada c2 = new Coordenada(x2, y2);
            
            Rectangulo rectangulo = new Rectangulo(c1, c2);
            
            // Almacenar el rectángulo en el contenedor
            contenedor.addRectangulo(rectangulo);
            
            // Preguntar si desea continuar
            if (!contenedor.estaLleno()) {
                System.out.print("¿Desea agregar otro rectángulo? (s/n): ");
                String respuesta = scanner.next();
                continuar = respuesta.equalsIgnoreCase("s");
            }
        }
        
        if (contenedor.estaLleno()) {
            System.out.println("\nEl contenedor ha alcanzado su capacidad máxima.");
        }
        
        // Mostrar el contenido del contenedor
        System.out.println("\n=== Contenido del Contenedor de Rectángulos ===");
        System.out.println(contenedor.toString());
        
        scanner.close();
    }
}