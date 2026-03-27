public class App {
    public static void main(String[] args) throws Exception {
        
        momento1();
        
    }

    public static void momento1() {
        VideoLargo video = new VideoLargo();
        video.setTitulo("Cusrso java"); 
        video.reproducir();
    
        Short short1 = new Short("Hola", "VEE");
        short1.setTitulo("Clase 2");
        short1.reproducir();

        Live miLive = new Live();
        miLive.setTitulo("Jaime el pro");
        
        
        Reproductor repro = new Reproductor();
        repro.play(video);
        repro.play(short1);
        repro.play(miLive);

        SistemaAnuncios sis = new SistemaAnuncios();

        sis.procesarAnunciante(video);
        sis.procesarAnunciante(miLive);

    }
}
