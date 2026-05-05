public class Paquete {
    private int numTrack;
    private float peso;
    private String origen;
    private String destino;
    private String destinatario;
    private String estado;
/**Creacion del contructor*/
    public Paquete(float peso, int numTrack, String origen, String destino, String destinatario) {
        this.peso = peso;
        this.numTrack = numTrack;
        this.origen = origen;
        this.destino = destino;
        this.destinatario = destinatario;
        estado="Registrado";
    }
    /**CREACION DE METODOS*/
    public int getNumTrack() {
        return numTrack;
    }

    @Override
    public String toString() {
        return "Paquete{" +
                "numTrack=" + numTrack +
                ", peso=" + peso +
                ", origen='" + origen  +
                ", destino='" + destino  +
                ", destinatario='" + destinatario +
                ", estado='" + estado + "\n";
    }
}
