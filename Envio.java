


public class Envio {
    // atributos del builder
    private String idEnvio;
    private String destinatario;
    private String direccionOrigen;
    private String direccionDestino;
    private float peso;
    private String tipoServicio;

    // constructor que recibe todo por parametro
    public Envio(String idEnvio, String destinatario, String direccionOrigen, String direccionDestino, double peso2, String tipoServicio) {
        this.idEnvio = idEnvio;
        this.destinatario = destinatario;
        this.direccionOrigen = direccionOrigen;
        this.direccionDestino = direccionDestino;
        this.peso = (float) peso2;
        this.tipoServicio = tipoServicio;
    }

    public String getIdEnvio() {
        return idEnvio;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getdireccionOrigen() {
        return direccionOrigen;
    }

    public String getdireccionDestino() {
        return direccionDestino;
    }

    public double getPeso() {
        return peso;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    @Override
    public String toString() {
        return "Envio [ID = " + idEnvio + ", Destinatario = " + destinatario + 
               ", Origen = " + direccionOrigen + ", Destino = " + direccionDestino + 
               ", Peso = " + peso + "kg, Servicio = " + tipoServicio + "]";
    }
}