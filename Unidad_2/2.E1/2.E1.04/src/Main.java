import java.util.HashMap;

public class Main {
 public static void main(String[] args) {
System.out.println("--- 1. Creación de la caché (por primera vez) ---");
System.out.println("Todavía no se pidió la caché, no existe en memoria");
CacheServicio cache = CacheServicio.obtenerInstancia();

System.out.println();
System.out.println("--- 2. Guardar perfiles en la caché ---");
        ModuloPerfiles moduloPerfiles = new ModuloPerfiles();
moduloPerfiles.cargarPerfil("usuario1", "Julieta Benavides- Administradora");
moduloPerfiles.cargarPerfil("usuario2", "Marisol Rivera - Cliente");
moduloPerfiles.cargarPerfil("usuario1", "Otro perfil");

System.out.println();
System.out.println("--- 3. Otro módulo recupera los datos de la misma caché ---");
ModuloSesiones moduloSesiones = new ModuloSesiones();
        moduloSesiones.iniciarSesion("usuario1");
        moduloSesiones.iniciarSesion("usuario9");

System.out.println();
System.out.println("--- 4. Verificar si existe una clave --- ");
System.out.println("¿Existe usuario2? " + cache.existe("usuario2"));
System.out.println("¿Existe usuario9? " + cache.existe("usuario9"));

System.out.println();
System.out.println("--- 5. Actualizar datos ---");
     cache.actualizar("usuario2", "Agustin Corts - Cliente Premium");
      cache.actualizar("usuario9", "Perfil que no existe");
System.out.println("Ahora usuario2 es: " + cache.obtener("usuario2"));

System.out.println();
System.out.println("--- 6. Eliminar datos ---");
    cache.eliminar("usuario1");
     cache.eliminar("usuario1");
System.out.println("Elementos en la caché: " + cache.cantidadElementos());

System.out.println();
System.out.println("--- 7. Verificar que es una única instancia ---");
    CacheServicio cache1 = CacheServicio.obtenerInstancia();
     CacheServicio cache2 = CacheServicio.obtenerInstancia();
    if (cache1 == cache2) {
System.out.println("cache1 y cache2 son el mismo objeto");
} else {
System.out.println("cache1 y cache2 son objetos distintos");
}
System.out.println("Contenido actual de la caché:");
cache1.mostrarContenido();
}
}
