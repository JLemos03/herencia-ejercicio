public class Short extends Contenido{
    //1 debo crear el contenido, llamar al constructor d ela calse padre.
    //el constructor da valores iniciales 
    public Short (String titulo, String autor) {
        this.setTitulo(titulo); // primero debo llamar al constructor de la clase padre 
        this.setAutor(autor);
    }
    

    void reproducir(int a){
        
        System.out.println("Reproduciendo Short en vertical: " + this.getTitulo());
    }

}
