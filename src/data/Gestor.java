package data;

import interfaces.Registrable;
import model.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Administra los registros, sus avisos de cambio y su almacenamiento.
 */
public class Gestor {
    private static final String rutaBackup = "src/resources/backup.txt";

    private static Integer curId = 1;
    private static final HashMap<Integer, Registrable> registros = new HashMap<>();
    private static final List<Runnable> listeners = new ArrayList<>();

    /**
     * Agrega un registro nuevo y notifica el cambio a los observadores.
     */
    public static void add(Registrable reg) {
        if (reg.getId() != 0) {
            throw new IllegalArgumentException("Agregando registrable con ID en uso");
        }

        reg.setId(++curId);
        registros.put(reg.getId(), reg);
        for (Runnable l : listeners) {
            l.run();
        }
    }

    /**
     * Reemplaza un registro existente y notifica el cambio.
     */
    public static void replace(Registrable reg) {
        if (reg.getId() == 0) {
            throw new IllegalArgumentException("Reemplazando registrable con ID nulo");
        }

        if (registros.containsKey(reg.getId())) {
            registros.remove(reg.getId());
            registros.put(reg.getId(), reg);

            for (Runnable l : listeners) {
                l.run();
            }
        }
    }

    /**
     * Busca y devuelve un registro por su identificador.
     */
    public static Registrable get(Integer id) {
        return registros.get(id);
    }

    /**
     * Elimina el registro indicado y notifica si hubo un cambio.
     */
    public static void remove(Integer id) {
        Registrable r = registros.remove(id);

        if (r != null) {
            for (Runnable l : listeners) {
                l.run();
            }
        }
    }

    /**
     * Añade una acción que se ejecuta cuando cambian los registros.
     */
    public static void addListener(Runnable listener) {
        listeners.add(listener);
    }

    /**
     * Retira una acción de las notificaciones de cambios.
     */
    public static void removeListener(Runnable listener) {
        listeners.remove(listener);
    }

    /**
     * Devuelve una vista de solo lectura de los registros actuales.
     */
    public static Collection<Registrable> getView() {
        return Collections.unmodifiableCollection(registros.values());
    }

    /**
     * Devuelve un iterador sobre los registros actuales.
     */
    public static java.util.Iterator<Registrable> getAll() {
        return registros.values().iterator();
    }

    /**
     * Guarda los registros actuales en el archivo de respaldo.
     */
    public static void serializar() {
        System.out.println("Serializando...");
        try {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaBackup))) {
                for (Registrable reg : registros.values()) {
                    bw.write(reg.getClass().getTypeName() + "|" + reg.getSerializado() + "\n");
                }
            }
        } catch (Exception e) {
            System.out.println("Error al Serializar: " + e.getMessage());
        }
        System.out.println("Serializado.");
    }

    /**
     * Carga los registros desde el respaldo o crea datos de prueba.
     */
    public static void deserializar() {
        if (!Files.exists(Path.of(rutaBackup))) {
            System.out.println("Backup no encontrado. Generando datos de prueba...");
            Gestor.generarDatosDePrueba();
            return;
        }

        System.out.println("Deserializando...");
        try (BufferedReader br = new BufferedReader(new FileReader(rutaBackup))) {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) {
                numLinea++;

                if (linea.isEmpty()) {
                    continue;
                }

                String[] partes = linea.split("\\|");
                if (partes.length < 1) {
                    continue;
                }

                Registrable reg = null;

                try {
                    String clase = partes[0];
                    switch (clase) {
                        case "model.Producto":
                            reg = new Producto().deserializar(partes);
                            break;
                        case "model.Persona":
                            reg = new Persona().deserializar(partes);
                            break;
                        case "model.Cliente":
                            reg = new Cliente().deserializar(partes);
                            break;
                        case "model.Empleado":
                            reg = new Empleado().deserializar(partes);
                            break;
                        case "model.Tarjeta":
                            reg = new Tarjeta().deserializar(partes);
                            break;

                        default:
                            System.out.println("Ignorando clase: " + clase);
                            break;
                    }
                } catch (Exception e) {
                    System.out.println("Error al deserializar [" + numLinea + "]: " + e.getMessage());
                }

                if (reg != null) {
                    registros.put(reg.getId(), reg);
                    if (curId < reg.getId()) {
                        curId = reg.getId() + 1;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al Deserializar: " + e.getMessage());
        }
        System.out.println("Deserializado.");
    }

    /**
     * Crea registros de ejemplo para iniciar la aplicación sin respaldo.
     */
    private static void generarDatosDePrueba() {
        try {
            Producto pr1 = new Producto("Prod1", 123.4d, 6, "Descripcion de Prod1");
            Producto pr2 = new Producto("Prod2", 234.5d, 7, "Descripcion de Prod2");
            Producto pr3 = new Producto("Prod3", 345.6d, 8, "Descripcion de Prod3");

            pr1.registrar();
            pr2.registrar();
            pr3.registrar();

            Persona p1 = new Persona("Jorge1", "Botarro1", new Direccion("Valparaiso", "Valparaiso", "Valparaiso", "Etchegaray", 68), new Rut("19.357.933-7"));
            Persona p2 = new Persona("Jorge2", "Botarro2", new Direccion("Valparaiso", "Valparaiso", "Valparaiso", "Etchegaray", 69), new Rut("19.357.933-7"));
            Empleado em1 = new Empleado("Empleado", "Numero1", new Direccion("Valparaiso", "Valparaiso", "Valparaiso", "Etchegaray", 70), new Rut("19.357.933-7"), "Finanzas");
            Cliente cl1 = new Cliente("Cliente", "Numero1", new Direccion("Valparaiso", "Valparaiso", "Valparaiso", "Etchegaray", 71), new Rut("19.357.933-7"), 4.0d);

            p1.registrar();
            p2.registrar();
            em1.registrar();
            cl1.registrar();

            Tarjeta t1 = new Tarjeta();
            Tarjeta t2 = new Tarjeta();
            Tarjeta t3 = new Tarjeta();

            t1.registrar();
            t2.registrar();
            t3.registrar();

            for (Registrable r : Gestor.getView()) {
                System.out.print(r.datosParaMostrar(0));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
