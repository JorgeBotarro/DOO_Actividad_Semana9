package interfaces;

/** Define las operaciones comunes para los elementos que pueden registrarse. */
public interface Registrable {
    /** Registra este elemento en el gestor. */
    public void registrar();

    /** Devuelve los datos del elemento en formato serializado. */
    public String getSerializado();

    /** Restaura los datos del elemento desde sus partes serializadas. */
    public Registrable deserializar(String[] datos);

    /** Devuelve una representación jerárquica de los datos del elemento. */
    public String datosParaMostrar(int indentacion);

    /** Devuelve el identificador del elemento. */
    public Integer getId();

    /** Asigna el identificador del elemento. */
    public void setId(Integer id);

    /** Devuelve el emoji asociado al elemento. */
    public String getEmoji();

    /** Devuelve un resumen breve para mostrar en la interfaz. */
    public String getResumen();
}
