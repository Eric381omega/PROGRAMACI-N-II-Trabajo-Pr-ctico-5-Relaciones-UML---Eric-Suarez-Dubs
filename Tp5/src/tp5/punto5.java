class Propietario {
    private String nombre;
    private String dni;
    private Computadora computadora; 

    public Propietario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public void setComputadora(Computadora computadora) {
        this.computadora = computadora;
    }

    public Computadora getComputadora() {
        return computadora;
    }

    @Override
    public String toString() {
        return "Propietario [nombre=" + nombre + ", dni=" + dni + "]";
    }
}

class PlacaMadre {
    private String modelo;
    private String chipset;

    public PlacaMadre(String modelo, String chipset) {
        this.modelo = modelo;
        this.chipset = chipset;
    }

    @Override
    public String toString() {
        return "PlacaMadre [modelo=" + modelo + ", chipset=" + chipset + "]";
    }
}

class Computadora {
    private String marca;
    private String numeroSerie;
    private PlacaMadre placaMadre;  
    private Propietario propietario;  

    public Computadora(String marca, String numeroSerie, PlacaMadre placaMadre) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placaMadre = placaMadre;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
        propietario.setComputadora(this); 
    }

    public Propietario getPropietario() {
        return propietario;
    }

    @Override
    public String toString() {
        return "Computadora [marca=" + marca + ", numeroSerie=" + numeroSerie + ", " + placaMadre + "]";
    }
}

class Punto5 {
    public static void main(String[] args) {
        PlacaMadre placa = new PlacaMadre("ASUS ROG STRIX", "Z690");
        Computadora computadora = new Computadora("Dell", "SN12345678", placa);
        Propietario propietario = new Propietario("Laura Martínez", "87654321");

        computadora.setPropietario(propietario);

        System.out.println(computadora);
        System.out.println("Propietario de la computadora: " + computadora.getPropietario());
        System.out.println("Computadora del propietario: " + propietario.getComputadora());
    }
}
