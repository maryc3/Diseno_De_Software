import java.util.HashMap;

class ModuloPerfiles {
    public void cargarPerfil(String usuario, String perfil) {
        CacheServicio cache = CacheServicio.obtenerInstancia();
        cache.guardar(usuario, perfil);
    }
}
