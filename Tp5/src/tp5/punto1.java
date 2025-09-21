package tp5;

class Foto {
    private String imagen;
    private String formato;

    public Foto(String imagen, String formato) {
        this.imagen = imagen;
        this.formato = formato;
    }

    @Override
    public String toString() {
        return "Foto [imagen=" + imagen + ", formato=" + formato + "]";
    }
}

class Titular {
    private String nombre;
    private String dni;
    private Pasaporte pasaporte; 

    public Titular(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public void setPasaporte(Pasaporte pasaporte) {
        this.pasaporte = pasaporte;
    }

    public Pasaporte getPasaporte() {
        return pasaporte;
    }

    @Override
    public String toString() {
        return "Titular [nombre=" + nombre + ", dni=" + dni + "]";
    }
}

class Pasaporte {
    private String numero;
    private String fechaEmision;
    private Foto foto;      
    private Titular titular; 

    public Pasaporte(String numero, String fechaEmision, Foto foto) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = foto;
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
        titular.setPasaporte(this); 
    }

    public Titular getTitular() {
        return titular;
    }

    @Override
    public String toString() {
        return "Pasaporte [numero=" + numero + ", fechaEmision=" + fechaEmision +
               ", " + foto + "]";
    }
}

public class punto1 {
    public static void main(String[] args) {
        Foto foto = new Foto("foto123.jpg", "JPG");

        Pasaporte pasaporte = new Pasaporte("AR123456", "21/09/2025", foto);

        Titular titular = new Titular("Juan Pérez", "12345678");

        pasaporte.setTitular(titular);

        System.out.println(pasaporte);
        System.out.println("Titular del pasaporte: " + pasaporte.getTitular());
        System.out.println("Pasaporte del titular: " + titular.getPasaporte());
    }
}
