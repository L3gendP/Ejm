package PyPooEje1;

public class ContainerRect {
    private Rectangulo[] arregloRectangulos;
    private double[] arregloDistancias;
    private double[] arregloAreas;
    private int n; // Capacidad máxima
    private static int numRec = 0; // Contador de rectángulos guardados
    
    // Constructor
    public ContainerRect(int capacidad) {
        this.n = capacidad;
        this.arregloRectangulos = new Rectangulo[n];
        this.arregloDistancias = new double[n];
        this.arregloAreas = new double[n];
    }
    
    // Método para agregar un rectángulo
    public void addRectangulo(Rectangulo rect) {
        if (numRec < n) {
            arregloRectangulos[numRec] = rect;
            arregloDistancias[numRec] = calcularDistanciaEuclidiana(rect);
            arregloAreas[numRec] = rect.calculoArea();
            numRec++;
            System.out.println("Rectángulo agregado exitosamente. (" + numRec + "/" + n + ")");
        } else {
            System.out.println("No es posible guardar el rectángulo. Capacidad máxima alcanzada (" + n + ")");
        }
    }
    
    // Método para calcular la distancia euclidiana entre las coordenadas del rectángulo
    private double calcularDistanciaEuclidiana(Rectangulo rect) {
        Coordenada c1 = rect.getEsquina1();
        Coordenada c2 = rect.getEsquina2();
        
        double dx = c1.getX() - c2.getX();
        double dy = c1.getY() - c2.getY();
        
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    // Método toString para mostrar todos los rectángulos almacenados
    public String toString() {
        if (numRec == 0) {
            return "No hay rectángulos almacenados en el contenedor.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Rectangulo\tCoordenadas\t\t\t\tDistancia\tArea\n");
        sb.append("----------------------------------------------------------------------------------------\n");
        
        for (int i = 0; i < numRec; i++) {
            Rectangulo rect = arregloRectangulos[i];
            Coordenada c1 = rect.getEsquina1();
            Coordenada c2 = rect.getEsquina2();
            
            sb.append((i + 1) + "\t");
            sb.append("(" + c1.getX() + ", " + c1.getY() + "), ");
            sb.append("(" + c2.getX() + ", " + c2.getY() + ")\t\t");
            sb.append(String.format("%.3f", arregloDistancias[i]) + "\t\t");
            sb.append(String.format("%.2f", arregloAreas[i]) + "\n");
        }
        
        return sb.toString();
    }
    
    public int getNumRec() {
        return numRec;
    }
    
    public int getCapacidad() {
        return n;
    }
    
    public boolean estaLleno() {
        return numRec >= n;
    }
}