public class PausadoState implements EstadoReproductor {
    @Override
    public void play(ReproductorMusica reproductor) {
        System.out.println("Reanudando desde pausa…");
        reproductor.setEstado(new ReproduciendoState());
    }

    @Override
    public void pause(ReproductorMusica reproductor) {
        System.out.println("Ya estaba en pausa.");
    }

    @Override
    public void stop(ReproductorMusica reproductor) {
        System.out.println("Deteniendo…");
        reproductor.setEstado(new DetenidoState());
    }

    @Override
    public void next(ReproductorMusica reproductor) {
        System.out.println("Siguiente pista (seguirá en pausa)...");
    }
}
