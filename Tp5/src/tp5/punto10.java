class Titular {
    private String nombre;
    private String dni;
    private CuentaBancaria cuenta; 

    public Titular(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public void setCuenta(CuentaBancaria cuenta) {
        this.cuenta = cuenta;
    }

    public CuentaBancaria getCuenta() {
        return cuenta;
    }

    @Override
    public String toString() {
        return "Titular [nombre=" + nombre + ", dni=" + dni + "]";
    }
}

class ClaveSeguridad {
    private String codigo;
    private String ultimaModificacion;

    public ClaveSeguridad(String codigo, String ultimaModificacion) {
        this.codigo = codigo;
        this.ultimaModificacion = ultimaModificacion;
    }

    @Override
    public String toString() {
        return "ClaveSeguridad [codigo=" + codigo + ", ultimaModificacion=" + ultimaModificacion + "]";
    }
}

class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad clave; 
    private Titular titular;       

    public CuentaBancaria(String cbu, double saldo, ClaveSeguridad clave) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.clave = clave;
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
        titular.setCuenta(this);
    }

    public Titular getTitular() {
        return titular;
    }

    @Override
    public String toString() {
        return "CuentaBancaria [cbu=" + cbu + ", saldo=" + saldo + ", " + clave + "]";
    }
}

class Punto10 {
    public static void main(String[] args) {
        ClaveSeguridad clave = new ClaveSeguridad("1234ABCD", "2025-09-21");
        CuentaBancaria cuenta = new CuentaBancaria("000123456789", 15000.0, clave);
        Titular titular = new Titular("Sofía Martínez", "23456789");

        cuenta.setTitular(titular);

        System.out.println(cuenta);
        System.out.println("Titular de la cuenta: " + cuenta.getTitular());
        System.out.println("Cuenta del titular: " + titular.getCuenta());
    }
}
