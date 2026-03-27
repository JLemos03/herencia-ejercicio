public abstract class Contenido { //no se puede instanciar la calse
    private String titulo;
    private int duracion;
    private int visitas;
    private String autor;

    

    public String getTitulo() {
        return titulo;
    }



    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }



    public int getDuracion() {
        return duracion;
    }



    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }



    public int getVisitas() {
        return visitas;
    }



    public void setVisitas(int visitas) {
        this.visitas = visitas;
    }



    public String getAutor() {
        return autor;
    }



    public void setAutor(String autor) {
        this.autor = autor;
    }



    void reproducir (){
        System.out.println("Reproducionedo: " + this.titulo);
    }
}

