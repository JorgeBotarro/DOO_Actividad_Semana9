package data;

import interfaces.Registrable;

import java.util.*;

public class Gestor {
    private static Integer curId = 1;
    private static final HashMap<Integer, Registrable> registros = new HashMap<>();
    private static final List<Runnable> listeners = new ArrayList<>();

    public static Integer add(Registrable reg) {
        if (reg.getId() != 0) {
            if (registros.containsValue(reg)) {
                for (Runnable l : listeners) {
                    l.run();
                }
                return reg.getId();
            }
        }

        Integer id = curId++;
        registros.put(id, reg);
        {
            for(Runnable l: listeners) {
                l.run();
            }
        }
        return id;
    }

    public static Registrable get(Integer id) {
        return registros.get(id);
    }

    public static Registrable remove(Integer id) {
        Registrable r = registros.remove(id);

        if (r != null) {
            for(Runnable l :  listeners) {
                l.run();
            }
        }

        return r;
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
