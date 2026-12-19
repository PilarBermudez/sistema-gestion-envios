


public class EnvioBuilder {
    private String idEnvio;
    private String destinatario;
    private String direccionOrigen;
    private String direccionDestino;
    private float peso;
    private String tipoServicio; 

    public EnvioBuilder conId(String idEnvio) {
        this.idEnvio = idEnvio;
        return this;
    }

    public EnvioBuilder conDestinatario(String destinatario) {
        this.destinatario = destinatario;
        return this;
    }

    public EnvioBuilder condireccionOrigen(String origen) {
        this.direccionOrigen = origen;
        return this;
    }

    public EnvioBuilder condireccionDestino(String destino) {
        this.direccionDestino = destino;
        return this;
    }

    public EnvioBuilder conPeso(float peso) {
        this.peso = peso;
        return this;
    }

    public EnvioBuilder conTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
        return this;
    }

    public Envio build() {
        return new Envio(idEnvio, destinatario, direccionOrigen, direccionDestino, peso, tipoServicio);
    }
}