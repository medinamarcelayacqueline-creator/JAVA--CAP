void main() {
    List<String> nombres = List.of("Ana Pérez", "Juan Melo", "Lucía Gómez", "Sofía Melo");

    // 1. Imprimir listado de nombres
    imprimirNombres(nombres);

    // 2. Verificar si existe un elemento igual
    boolean existeExacto = contieneExacto(nombres, "Juan Melo");
    IO.println("¿Existe exactamente 'Juan Melo'? " + existeExacto);

    // 3. Nueva lista con elementos que contienen el String
    List<String> coinciden = filtrarPorSubcadena(nombres, "Melo");
    IO.println("Coinciden con 'Melo': " + coinciden);

    // 4. Generar Map (Long -> String) y consultar clave/valor
    Map<Long, String> mapa = crearMapa();
    long claveConsulta = 2L;
    IO.println("¿Existe clave " + claveConsulta + "? " + existeClave(mapa, claveConsulta));
    IO.println("Valor de clave " + claveConsulta + ": " + obtenerValor(mapa, claveConsulta));
}

public static void imprimirNombres(List<String> nombres) {
    for (String nombre : nombres) {
        IO.println(nombre);
    }
}

public static boolean contieneExacto(List<String> nombres, String objetivo) {
    for (String nombre : nombres) {
        if (nombre.equals(objetivo)) {
            return true;
        }
    }
    return false;
}

public static List<String> filtrarPorSubcadena(List<String> nombres, String filtro) {
    List<String> resultado = new ArrayList<>();
    for (String nombre : nombres) {
        if (nombre.contains(filtro)) {
            resultado.add(nombre);
        }
    }
    return resultado;
}

public static Map<Long, String> crearMapa() {
    Map<Long, String> mapa = new HashMap<>();
    mapa.put(1L, "Ana Pérez");
    mapa.put(2L, "Juan Melo");
    mapa.put(3L, "Lucía Gómez");
    return mapa;
}

public static boolean existeClave(Map<Long, String> mapa, long clave) {
    return mapa.containsKey(clave);
}

public static String obtenerValor(Map<Long, String> mapa, long clave) {
    return mapa.get(clave);
}