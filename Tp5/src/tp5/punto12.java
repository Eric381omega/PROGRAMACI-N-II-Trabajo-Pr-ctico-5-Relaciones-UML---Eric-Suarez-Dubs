class Contribuyente {
    private String nombre;
    private String cuil;

    public Contribuyente(String nombre, String cuil) {
        this.nombre = nombre;
        this.cuil = cuil;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCuil() {
        return cuil;
    }

    @Override
    public String toString() {
        return "Contribuyente [nombre=" + nombre + ", cuil=" + cuil + "]";
    }
}

class Impuesto {
    private double monto;
    private Contribuyente contribuyente; 

    public Impuesto(double monto, Contribuyente contribuyente) {
        this.monto = monto;
        this.contribuyente = contribuyente;
    }

    public double getMonto() {
        return monto;
    }

    public Contribuyente getContribuyente() {
        return contribuyente;
    }

    @Override
    public String toString() {
        return "Impuesto [monto=" + monto + ", " + contribuyente + "]";
    }
}

class Calculadora {
    public void calcular(Impuesto impuesto) {
        double resultado = impuesto.getMonto() * 0.21; // usar getter
        System.out.println("Calculando impuesto: " + impuesto + " => Resultado: " + resultado);
    }
}

class Punto12 {
    public static void main(String[] args) {
        Contribuyente contribuyente = new Contribuyente("Juan Pérez", "20-12345678-9");
        Impuesto impuesto = new Impuesto(10000, contribuyente);
        Calculadora calculadora = new Calculadora();

        calculadora.calcular(impuesto);
    }
}

