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

class FirmaDigital {
    private String codigoHash;
    private String fecha;
    private Usuario usuario; 

    public FirmaDigital(String codigoHash, String fecha, Usuario usuario) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "FirmaDigital [codigoHash=" + codigoHash + ", fecha=" + fecha + ", " + usuario + "]";
    }
}

class Documento {
    private String titulo;
    private String contenido;
    private FirmaDigital firma; 

    public Documento(String titulo, String contenido, FirmaDigital firma) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.firma = firma;
    }

    @Override
    public String toString() {
        return "Documento [titulo=" + titulo + ", contenido=" + contenido + ", " + firma + "]";
    }
}

class Punto8 {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("María López", "maria.lopez@email.com");
        FirmaDigital firma = new FirmaDigital("ABC123XYZ", "2025-09-21", usuario);
        Documento documento = new Documento("Contrato de Alquiler", "Contenido del contrato...", firma);

        System.out.println(documento);
    }
}
