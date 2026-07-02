public class LimpiaTexto {

    /**
     * Función que limpia y normaliza un texto.
     */
    public static String limpiarTexto(String texto) {

        if (texto == null) {
            return "";
        }
        texto = texto.trim();
        texto = texto.replace("\\t", " ");
        texto = texto.replace("\\n", " ");
        texto = texto.replace("\\r", " ");



        texto = texto.replaceAll("\\s+", " ");

        texto = texto.toLowerCase();

        String[] palabras = texto.split(" ");

        StringBuilder resultado = new StringBuilder();

        for (String palabra : palabras) {

            if (!palabra.isEmpty()) {

                resultado.append(
                        Character.toUpperCase(palabra.charAt(0))
                );

                if (palabra.length() > 1) {
                    resultado.append(palabra.substring(1));
                }

                resultado.append(" ");
            }
        }

        return resultado.toString().trim();
    }


}