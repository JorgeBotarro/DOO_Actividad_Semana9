package data;

import interfaces.Registrable;

import java.util.*;

public class Gestor {
    private static Integer curId = 1;
    private static final HashMap<Integer, Registrable> registros = new HashMap<>();
    private static final List<Runnable> listeners = new ArrayList<>();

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

    public static Registrable get(Integer id) {
        return registros.get(id);
    }

    public static void remove(Integer id) {
        Registrable r = registros.remove(id);

        if (r != null) {
            for (Runnable l : listeners) {
                l.run();
            }
        }
    }

    public static void addListener(Runnable listener) {
        System.out.println("Agregando listener!");
        listeners.add(listener);
    }

    public static void removeListener(Runnable listener) {
        listeners.remove(listener);
    }

    public static Collection<Registrable> getView() {
        return Collections.unmodifiableCollection(registros.values());
    }

    public static java.util.Iterator<Registrable> getAll() {
        return registros.values().iterator();
    }

    public static void serializar() {
        System.out.println("Serializando...");
    }

    public static void deserializar() {
        System.out.println("Deserializando...");
    }

}
