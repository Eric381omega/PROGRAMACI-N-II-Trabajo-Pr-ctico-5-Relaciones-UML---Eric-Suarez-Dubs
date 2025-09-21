class Paciente {
    private String nombre;
    private String obraSocial;

    public Paciente(String nombre, String obraSocial) {
        this.nombre = nombre;
        this.obraSocial = obraSocial;
    }

    @Override
    public String toString() {
        return "Paciente [nombre=" + nombre + ", obraSocial=" + obraSocial + "]";
    }
}

class Profesional {
    private String nombre;
    private String especialidad;

    public Profesional(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Profesional [nombre=" + nombre + ", especialidad=" + especialidad + "]";
    }
}

class CitaMedica {
    private String fecha;
    private String hora;
    private Paciente paciente;     
    private Profesional profesional;

    public CitaMedica(String fecha, String hora, Paciente paciente, Profesional profesional) {
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.profesional = profesional;
    }

    @Override
    public String toString() {
        return "CitaMedica [fecha=" + fecha + ", hora=" + hora + ", " + paciente + ", " + profesional + "]";
    }
}

class Punto9 {
    public static void main(String[] args) {
        Paciente paciente = new Paciente("Lucía Fernández", "OSDE");
        Profesional profesional = new Profesional("Dr. Carlos Gómez", "Cardiología");

        CitaMedica cita = new CitaMedica("2025-10-05", "14:30", paciente, profesional);

        System.out.println(cita);
    }
}

