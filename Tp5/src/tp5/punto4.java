class Cliente {
    private String nombre;
    private String dni;
    private TarjetaDeCrédito tarjeta; 

    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public void setTarjeta(TarjetaDeCrédito tarjeta) {
        this.tarjeta = tarjeta;
    }

    public TarjetaDeCrédito getTarjeta() {
        return tarjeta;
    }

    @Override
    public String toString() {
        return "Cliente [nombre=" + nombre + ", dni=" + dni + "]";
    }
}

class Banco {
    private String nombre;
    private String cuit;

    public Banco(String nombre, String cuit) {
        this.nombre = nombre;
        this.cuit = cuit;
    }

    @Override
    public String toString() {
        return "Banco [nombre=" + nombre + ", cuit=" + cuit + "]";
    }
}

class TarjetaDeCrédito {
    private String numero;
    private String fechaVencimiento;
    private Cliente cliente; 
    private Banco banco;   

    public TarjetaDeCrédito(String numero, String fechaVencimiento, Banco banco) {
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
        this.banco = banco;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
        cliente.setTarjeta(this); 
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        return "TarjetaDeCrédito [numero=" + numero + ", fechaVencimiento=" + fechaVencimiento + ", " + banco + "]";
    }
}

class Punto4 {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Nación", "30-12345678-9");
        Cliente cliente = new Cliente("Juan Pérez", "12345678");
        TarjetaDeCrédito tarjeta = new TarjetaDeCrédito("1234-5678-9012-3456", "12/27", banco);

        tarjeta.setCliente(cliente);

        System.out.println(tarjeta);
        System.out.println("Cliente de la tarjeta: " + tarjeta.getCliente());
        System.out.println("Tarjeta del cliente: " + cliente.getTarjeta());
    }
}
