public class ReproduciendoState implements EstadoReproductor {
    @Override
    public void play(ReproductorMusica reproductor) {
        System.out.println("Ya se está reproduciendo.");
    }

    @Override
    public void pause(ReproductorMusica reproductor) {
        System.out.println("Pausando…");
        reproductor.setEstado(new PausadoState());
    }

    @Override
    public void stop(ReproductorMusica reproductor) {
        System.out.println("Deteniendo…");
        reproductor.setEstado(new DetenidoState());
    }

    @Override
    public void next(ReproductorMusica reproductor) {
        System.out.println("Siguiente pista…");
    }
}
