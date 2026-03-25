package PyPooEje1;

import java.util.*;

public class Rectangulo {
    private Coordenada esquina1;
    private Coordenada esquina2;
    
    // Constructor
    public Rectangulo(Coordenada c1, Coordenada c2) {
        setEsquina1(c1);
        setEsquina2(c2);
    }
    
    public void setEsquina1(Coordenada coo) {
        this.esquina1 = coo;
    }
    
    public void setEsquina2(Coordenada coo) {
        this.esquina2 = coo;
    }
    
    public Coordenada getEsquina1() {
        return this.esquina1;
    }
    
    public Coordenada getEsquina2() {
        return this.esquina2;
    }
    
    // Método para calcular el área del rectángulo
    public double calculoArea() {
        double x1 = Math.min(esquina1.getX(), esquina2.getX());
        double x2 = Math.max(esquina1.getX(), esquina2.getX());
        double y1 = Math.min(esquina1.getY(), esquina2.getY());
        double y2 = Math.max(esquina1.getY(), esquina2.getY());
        
        double base = x2 - x1;
        double altura = y2 - y1;
        
        return base * altura;
    }
    
    public String toString() {
        return "Rectángulo: [" + esquina1 + ", " + esquina2 + "]";
    }
}