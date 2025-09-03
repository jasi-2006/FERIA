import java.util.*;

abstract class Inventor {
    private final String nombre;
    private final int edad;
    private int nivelCreatividad; 

    public Inventor(String nombre, int edad, int nivelCreatividadInicial) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        if (nivelCreatividadInicial < 0) {
            throw new IllegalArgumentException("El nivel de creatividad no puede ser negativo");
        }
        this.nombre = nombre;
        this.edad = edad;
        this.nivelCreatividad = nivelCreatividadInicial;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getNivelCreatividad() {
        return nivelCreatividad;
    }

    public void ganarPuntosCreatividad(int puntos) {
        if (puntos <= 0) return;
        this.nivelCreatividad += puntos;
    }

    public void perderPuntosCreatividad(int puntos) {
        if (puntos <= 0) return;
        this.nivelCreatividad = Math.max(0, this.nivelCreatividad - puntos);
    }
    public abstract void presentarInvento();
}

class InventorMecanico extends Inventor {
    private final String maquina;

    public InventorMecanico(String nombre, int edad, int creatividadInicial, String maquina) {
        super(nombre, edad, creatividadInicial);
        this.maquina = maquina;
    }

    @Override
    public void presentarInvento() {
        System.out.println("Mecanico" + getNombre() + " (" + getEdad() + " años, creatividad " + getNivelCreatividad() + ") presenta la máquina: " + maquina + ".");
        System.out.println("  La enciendo y demuestro engranajes sincronizados y eficiencia energetica");
    }
}

class InventorSoftware extends Inventor {
    private final String aplicacion;

    public InventorSoftware(String nombre, int edad, int creatividadInicial, String aplicacion) {
        super(nombre, edad, creatividadInicial);
        this.aplicacion = aplicacion;
    }

    @Override
    public void presentarInvento() {
        System.out.println("Software" + getNombre() + " (" + getEdad() + " años, creatividad " + getNivelCreatividad() + ") hace un live-coding de: " + aplicacion + ".");
        System.out.println("  Muestra interfaz, algoritmos optimizados y resultados en tiempo real.");
    }
}

class InventorQuimico extends Inventor {
    private final String experimento;

    public InventorQuimico(String nombre, int edad, int creatividadInicial, String experimento) {
        super(nombre, edad, creatividadInicial);
        this.experimento = experimento;
    }

    @Override
    public void presentarInvento() {
        System.out.println("Quimico" + getNombre() + " (" + getEdad() + " años, creatividad " + getNivelCreatividad() + ") realiza el experimento: " + experimento + ".");
        System.out.println("  Explica hipotesis, procedimientos seguros y analizo los productos obtenidos.");
    }
}

public class feria {
    public static void main(String[] args) {
        List<Inventor> inventores = new ArrayList<>();

        inventores.add(new InventorMecanico("Daniela Murga",19,  80, "Prensa automatica de precision"));
        inventores.add(new InventorSoftware("Paulo Rodiguez",22,  50, "App de vision por computadora"));
        inventores.add(new InventorQuimico("Maik Giraldo",31, 45, "Sintesis verde de polimeros"));
        
        System.out.println("Competencia: otorgando puntos de creatividad");
        
        int[] puntos = {10, 07, 15, 9, 14};
        for (int i = 0; i < inventores.size(); i++) {
            inventores.get(i).ganarPuntosCreatividad(puntos[i]);
            System.out.println("+ " + inventores.get(i).getNombre() + " gana " + puntos[i] + " puntos. Creatividad ahora: " + inventores.get(i).getNivelCreatividad());
        }

        System.out.println();
        System.out.println("Presentaciones al jurado");
        for (Inventor inventor : inventores) {
            inventor.presentarInvento();
            System.out.println();
        }

        System.out.println("Fin de la feria de ciencia.");
    }
}

