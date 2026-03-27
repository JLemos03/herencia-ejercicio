public class VideoLargo extends Contenido implements Monetizable{


    
    
    void adelantar(int n){
        System.out.printf("Reproducionedo a %dx", n);
    }

    @Override
    void reproducir() {
        // TODO Auto-generated method stub
        super.reproducir();
    }

    @Override
    public void mostrarAnuncio() {
        System.out.println("Mostrando anuncio desde video largo...");
    }
}
