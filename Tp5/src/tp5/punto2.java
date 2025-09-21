package tp5;

class Bateria {
    private String modelo;
    private int capacidad; 

    public Bateria(String modelo, int capacidad) {
        this.modelo = modelo;
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "Batería [modelo=" + modelo + ", capacidad=" + capacidad + "mAh]";
    }
}

class Usuario {
    private String nombre;
    private String dni;
    private Celular celular; 

    public Usuario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public void setCelular(Celular celular) {
        this.celular = celular;
    }

    public Celular getCelular() {
        return celular;
    }

    @Override
    public String toString() {
        return "Usuario [nombre=" + nombre + ", dni=" + dni + "]";
    }
}

class Celular {
    private String imei;
    private String marca;
    private String modelo;
    private Bateria bateria;  
    private Usuario usuario;  

    public Celular(String imei, String marca, String modelo, Bateria bateria) {
        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        usuario.setCelular(this); 
    }

    public Usuario getUsuario() {
        return usuario;
    }

    @Override
    public String toString() {
        return "Celular [IMEI=" + imei + ", marca=" + marca + ", modelo=" + modelo + ", " + bateria + "]";
    }
}

public class punto2 {
    public static void main(String[] args) {
        Bateria bateria = new Bateria("BT-5000", 5000);

        Celular celular = new Celular("356789123456789", "Samsung", "Galaxy S24", bateria);

        Usuario usuario = new Usuario("Ana López", "98765432");

        celular.setUsuario(usuario);

        System.out.println(celular);
        System.out.println("Usuario del celular: " + celular.getUsuario());
        System.out.println("Celular del usuario: " + usuario.getCelular());
    }
}
