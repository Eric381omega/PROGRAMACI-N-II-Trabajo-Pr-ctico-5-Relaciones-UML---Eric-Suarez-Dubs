class Cliente {
    private String nombre;
    private String telefono;

    public Cliente(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Cliente [nombre=" + nombre + ", telefono=" + telefono + "]";
    }
}

class Mesa {
    private int numero;
    private int capacidad;

    public Mesa(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "Mesa [numero=" + numero + ", capacidad=" + capacidad + "]";
    }
}

class Reserva {
    private String fecha;
    private String hora;
    private Cliente cliente; 
    private Mesa mesa;   

    public Reserva(String fecha, String hora, Cliente cliente, Mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.cliente = cliente;
        this.mesa = mesa;
    }

    @Override
    public String toString() {
        return "Reserva [fecha=" + fecha + ", hora=" + hora + ", " + cliente + ", " + mesa + "]";
    }
}

class Punto6 {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Carlos Gómez", "555-1234");
        Mesa mesa = new Mesa(5, 4);
        Reserva reserva = new Reserva("2025-10-01", "20:00", cliente, mesa);

        System.out.println(reserva);
    }
}
