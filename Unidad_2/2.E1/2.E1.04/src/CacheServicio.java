import java.util.HashMap;

class CacheServicio {

    // Única instancia de la clase. Empieza en null: se crea solo cuando se la pide.
    private static CacheServicio instancia;

    // La estructura de datos es privada: nadie de afuera puede tocarla directamente
    private HashMap<String, String> datos;

    // Constructor privado: no se puede usar "new" desde otras clases
    private CacheServicio() {
        datos = new HashMap<String, String>();
        System.out.println("[Cache] Se creó la caché en memoria");
    }

    // Crea la caché la primera vez y después devuelve siempre la misma
    public static synchronized CacheServicio obtenerInstancia() {
        if (instancia == null) {
            instancia = new CacheServicio();
        }
        return instancia;
    }

    // Guarda un elemento nuevo. Si la clave ya existe, no lo pisa.
    public synchronized void guardar(String clave, String valor) {
        if (!claveValida(clave)) {
            return;
        }
        if (datos.containsKey(clave)) {
            System.out.println("[Cache] La clave " + clave + " ya existe, use actualizar()");
        } else {
            datos.put(clave, valor);
            System.out.println("[Cache] Se guardó " + clave);
        }
    }

    // Devuelve el valor de una clave (o null si no existe)
    public synchronized String obtener(String clave) {
        return datos.get(clave);
    }

    // Cambia el valor de una clave que ya existe
    public synchronized void actualizar(String clave, String nuevoValor) {
        if (datos.containsKey(clave)) {
            datos.put(clave, nuevoValor);
            System.out.println("[Cache] Se actualizó " + clave);
        } else {
            System.out.println("[Cache] No se puede actualizar, la clave " + clave + " no existe");
        }
    }

    // Elimina un elemento
    public synchronized void eliminar(String clave) {
        if (datos.containsKey(clave)) {
            datos.remove(clave);
            System.out.println("[Cache] Se eliminó " + clave);
        } else {
            System.out.println("[Cache] No se puede eliminar, la clave " + clave + " no existe");
        }
    }
    // Verifica si una clave está en la caché
    public synchronized boolean existe(String clave) {
        return datos.containsKey(clave);
    }

    public synchronized int cantidadElementos() {
        return datos.size();
    }

    // Muestra todo lo que hay guardado (sin entregar el HashMap a nadie)
    public synchronized void mostrarContenido() {
        for (String clave : datos.keySet()) {
            System.out.println("  " + clave + " -> " + datos.get(clave));
        }
    }

    // Validación interna: la clave no puede ser nula ni estar vacía
    private boolean claveValida(String clave) {
        if (clave == null || clave.trim().equals("")) {
            System.out.println("[Cache] La clave no es válida");
            return false;
        }
        return true;
    }
}
