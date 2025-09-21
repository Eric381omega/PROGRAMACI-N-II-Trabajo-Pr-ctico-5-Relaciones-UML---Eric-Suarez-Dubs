class Conductor {
    private String nombre;
    private String licencia;
    private Vehiculo vehiculo; 
    
    public Conductor(String nombre, String licencia) {
        this.nombre = nombre;
        this.licencia = licencia;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    @Override
    public String toString() {
        return "Conductor [nombre=" + nombre + ", licencia=" + licencia + "]";
    }
}

class Motor {
    private String tipo;
    private String numeroSerie;

    public Motor(String tipo, String numeroSerie) {
        this.tipo = tipo;
        this.numeroSerie = numeroSerie;
    }

    @Override
    public String toString() {
        return "Motor [tipo=" + tipo + ", numeroSerie=" + numeroSerie + "]";
    }
}

class Vehiculo {
    private String patente;
    private String modelo;
    private Motor motor;          
    private Conductor conductor;   

    public Vehiculo(String patente, String modelo, Motor motor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
        conductor.setVehiculo(this);
    }

    public Conductor getConductor() {
        return conductor;
    }

    @Override
    public String toString() {
        return "Vehiculo [patente=" + patente + ", modelo=" + modelo + ", " + motor + "]";
    }
}

class Punto7 {
    public static void main(String[] args) {
        Motor motor = new Motor("Diesel", "MTR123456");
        Vehiculo vehiculo = new Vehiculo("ABC123", "Toyota Hilux", motor);
        Conductor conductor = new Conductor("Diego Fernández", "LIC987654");

        vehiculo.setConductor(conductor);

        System.out.println(vehiculo);
        System.out.println("Conductor del vehículo: " + vehiculo.getConductor());
        System.out.println("Vehículo del conductor: " + conductor.getVehiculo());
    }
}

