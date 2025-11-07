public class ReproductorMusica {
    private EstadoReproductor estado;

    public ReproductorMusica() {
        this.estado = new DetenidoState();
    }

    public void setEstado(EstadoReproductor estado) {
        this.estado = estado;
    }

    public void play() { estado.play(this); }
    public void pause() { estado.pause(this); }
    public void stop() { estado.stop(this); }
    public void next() { estado.next(this); }
}
