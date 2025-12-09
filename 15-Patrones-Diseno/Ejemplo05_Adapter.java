/**
 * Ejemplo 5: Patrón Adapter
 * Adaptar interfaces incompatibles
 */
interface Reproductor {
    void reproducir(String tipo, String archivo);
}

class ReproductorMP3 {
    public void reproducirMP3(String archivo) {
        System.out.println("Reproduciendo MP3: " + archivo);
    }
}

class ReproductorVLC {
    public void reproducirVLC(String archivo) {
        System.out.println("Reproduciendo VLC: " + archivo);
    }
}

class AdaptadorReproductor implements Reproductor {
    private ReproductorMP3 mp3;
    private ReproductorVLC vlc;
    
    AdaptadorReproductor() {
        mp3 = new ReproductorMP3();
        vlc = new ReproductorVLC();
    }
    
    @Override
    public void reproducir(String tipo, String archivo) {
        if (tipo.equals("mp3")) {
            mp3.reproducirMP3(archivo);
        } else if (tipo.equals("vlc")) {
            vlc.reproducirVLC(archivo);
        }
    }
}

public class Ejemplo05_Adapter {
    public static void main(String[] args) {
        Reproductor reproductor = new AdaptadorReproductor();
        reproductor.reproducir("mp3", "cancion.mp3");
        reproductor.reproducir("vlc", "video.vlc");
    }
}


