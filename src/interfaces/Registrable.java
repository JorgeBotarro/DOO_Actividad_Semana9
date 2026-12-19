package interfaces;

public interface Registrable {
    public void registrar();

    public String getSerializado();

    public Registrable deserializar(String[] datos);

    public String datosParaMostrar(int indentacion);

    public Integer getId();

    public void setId(Integer id);

    public String getEmoji();

    public String getResumen();
}
