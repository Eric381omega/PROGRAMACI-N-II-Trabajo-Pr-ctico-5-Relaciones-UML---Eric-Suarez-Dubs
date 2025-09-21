class Usuario {
    private String nombre;
    private String email;

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Usuario [nombre=" + nombre + ", email=" + email + "]";
    }
}

class CodigoQR {
    private String valor;
    private Usuario usuario; 

    public CodigoQR(String valor, Usuario usuario) {
        this.valor = valor;
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "CodigoQR [valor=" + valor + ", " + usuario + "]";
    }
}

class GeneradorQR {
    public void generar(String valor, Usuario usuario) {
        CodigoQR codigo = new CodigoQR(valor, usuario); 
        System.out.println("Código QR generado: " + codigo);
    }
}

class Punto13 {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Laura Pérez", "laura.perez@email.com");
        GeneradorQR generador = new GeneradorQR();

        generador.generar("https://www.ejemplo.com", usuario);
    }
}
