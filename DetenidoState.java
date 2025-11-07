public class DetenidoState implements EstadoReproductor {
    @Override
    public void play(ReproductorMusica reproductor) {
        System.out.println("Iniciando reproducción…");
        reproductor.setEstado(new ReproduciendoState());
    }

    @Override
    public void pause(ReproductorMusica reproductor) {
        System.out.println("No se puede pausar: está detenido.");
    }

    @Override
    public void stop(ReproductorMusica reproductor) {
        System.out.println("Ya estaba detenido.");
    }

    @Override
    public void next(ReproductorMusica reproductor) {
        System.out.println("Saltar pista y reproducir.");
        reproductor.setEstado(new ReproduciendoState());
    }
}
