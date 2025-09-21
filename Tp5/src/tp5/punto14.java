class Proyecto {
    private String nombre;
    private int duracionMin;

    public Proyecto(String nombre, int duracionMin) {
        this.nombre = nombre;
        this.duracionMin = duracionMin;
    }

    @Override
    public String toString() {
        return "Proyecto [nombre=" + nombre + ", duracionMin=" + duracionMin + "]";
    }
}

class Render {
    private String formato;
    private Proyecto proyecto; 

    public Render(String formato, Proyecto proyecto) {
        this.formato = formato;
        this.proyecto = proyecto;
    }

    @Override
    public String toString() {
        return "Render [formato=" + formato + ", " + proyecto + "]";
    }
}

class EditorVideo {
    public void exportar(String formato, Proyecto proyecto) {
        Render render = new Render(formato, proyecto); 
        System.out.println("Render generado: " + render);
    }
}

class Punto14 {
    public static void main(String[] args) {
        Proyecto proyecto = new Proyecto("Video Tutorial", 15);
        EditorVideo editor = new EditorVideo();

        editor.exportar("MP4", proyecto);
    }
}
