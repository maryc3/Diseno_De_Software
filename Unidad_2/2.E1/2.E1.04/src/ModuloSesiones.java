import java.util.HashMap;

class ModuloSesiones {
    public void iniciarSesion(String usuario) {
        CacheServicio cache = CacheServicio.obtenerInstancia();
        String perfil = cache.obtener(usuario);
        if (perfil != null) {
            System.out.println("[Sesiones] Perfil encontrado en la caché: " + perfil);
        } else {
            System.out.println("[Sesiones] " + usuario + " no está en la caché, habría que consultar al servidor");
        }
    }
}
