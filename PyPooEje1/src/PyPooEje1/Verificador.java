package PyPooEje1;

public class Verificador {
    
    // Método para determinar si dos rectángulos se sobreponen
    public static boolean seSobreponen(Rectangulo r1, Rectangulo r2) {
        Coordenada c1_r1 = r1.getEsquina1();
        Coordenada c2_r1 = r1.getEsquina2();
        Coordenada c1_r2 = r2.getEsquina1();
        Coordenada c2_r2 = r2.getEsquina2();
        
        // Obtener los límites de cada rectángulo
        double x1_r1 = Math.min(c1_r1.getX(), c2_r1.getX());
        double x2_r1 = Math.max(c1_r1.getX(), c2_r1.getX());
        double y1_r1 = Math.min(c1_r1.getY(), c2_r1.getY());
        double y2_r1 = Math.max(c1_r1.getY(), c2_r1.getY());
        
        double x1_r2 = Math.min(c1_r2.getX(), c2_r2.getX());
        double x2_r2 = Math.max(c1_r2.getX(), c2_r2.getX());
        double y1_r2 = Math.min(c1_r2.getY(), c2_r2.getY());
        double y2_r2 = Math.max(c1_r2.getY(), c2_r2.getY());
        
        // Verificar si hay sobreposición (área de intersección > 0)
        boolean sobreposicionX = (x1_r1 < x2_r2) && (x2_r1 > x1_r2);
        boolean sobreposicionY = (y1_r1 < y2_r2) && (y2_r1 > y1_r2);
        
        return sobreposicionX && sobreposicionY;
    }
    
    // Método para determinar si dos rectángulos están juntos (se tocan en los bordes)
    public static boolean estanJuntos(Rectangulo r1, Rectangulo r2) {
        Coordenada c1_r1 = r1.getEsquina1();
        Coordenada c2_r1 = r1.getEsquina2();
        Coordenada c1_r2 = r2.getEsquina1();
        Coordenada c2_r2 = r2.getEsquina2();
        
        // Obtener los límites de cada rectángulo
        double x1_r1 = Math.min(c1_r1.getX(), c2_r1.getX());
        double x2_r1 = Math.max(c1_r1.getX(), c2_r1.getX());
        double y1_r1 = Math.min(c1_r1.getY(), c2_r1.getY());
        double y2_r1 = Math.max(c1_r1.getY(), c2_r1.getY());
        
        double x1_r2 = Math.min(c1_r2.getX(), c2_r2.getX());
        double x2_r2 = Math.max(c1_r2.getX(), c2_r2.getX());
        double y1_r2 = Math.min(c1_r2.getY(), c2_r2.getY());
        double y2_r2 = Math.max(c1_r2.getY(), c2_r2.getY());
        
        // Verificar si están juntos (se tocan en un borde pero no se sobreponen)
        boolean juntosX = (x2_r1 == x1_r2) || (x2_r2 == x1_r1);
        boolean juntosY = (y2_r1 == y1_r2) || (y2_r2 == y1_r1);
        
        // Están juntos si se tocan en al menos un lado y no se sobreponen
        return (juntosX && (y1_r1 < y2_r2) && (y2_r1 > y1_r2)) ||
               (juntosY && (x1_r1 < x2_r2) && (x2_r1 > x1_r2)) ||
               (juntosX && juntosY);
    }
    
    // Método para determinar si dos rectángulos son disjuntos
    public static boolean sonDisjuntos(Rectangulo r1, Rectangulo r2) {
        return !seSobreponen(r1, r2) && !estanJuntos(r1, r2);
    }
    
    // Método que devuelve el caso como String
    public static String determinarCaso(Rectangulo r1, Rectangulo r2) {
        if (seSobreponen(r1, r2)) {
            return "Caso 1: Los rectángulos A y B se sobreponen.";
        } else if (estanJuntos(r1, r2)) {
            return "Caso 2: Los rectángulos A y B están juntos.";
        } else {
            return "Caso 3: Los rectángulos A y B son disjuntos.";
        }
    }
    
    // Método para obtener el rectángulo de sobreposición
    public static Rectangulo obtenerRectanguloSobreposicion(Rectangulo r1, Rectangulo r2) {
        Coordenada c1_r1 = r1.getEsquina1();
        Coordenada c2_r1 = r1.getEsquina2();
        Coordenada c1_r2 = r2.getEsquina1();
        Coordenada c2_r2 = r2.getEsquina2();
        
        // Obtener los límites de cada rectángulo
        double x1_r1 = Math.min(c1_r1.getX(), c2_r1.getX());
        double x2_r1 = Math.max(c1_r1.getX(), c2_r1.getX());
        double y1_r1 = Math.min(c1_r1.getY(), c2_r1.getY());
        double y2_r1 = Math.max(c1_r1.getY(), c2_r1.getY());
        
        double x1_r2 = Math.min(c1_r2.getX(), c2_r2.getX());
        double x2_r2 = Math.max(c1_r2.getX(), c2_r2.getX());
        double y1_r2 = Math.min(c1_r2.getY(), c2_r2.getY());
        double y2_r2 = Math.max(c1_r2.getY(), c2_r2.getY());
        
        // Calcular la intersección
        double x1_interseccion = Math.max(x1_r1, x1_r2);
        double x2_interseccion = Math.min(x2_r1, x2_r2);
        double y1_interseccion = Math.max(y1_r1, y1_r2);
        double y2_interseccion = Math.min(y2_r1, y2_r2);
        
        // Crear las coordenadas del rectángulo de sobreposición
        Coordenada esquina1Int = new Coordenada(x1_interseccion, y1_interseccion);
        Coordenada esquina2Int = new Coordenada(x2_interseccion, y2_interseccion);
        
        return new Rectangulo(esquina1Int, esquina2Int);
    }
}