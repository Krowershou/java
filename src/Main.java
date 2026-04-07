public class Main {
    public static void main(String[] args) {

        String texto = "hola";
        int desplazamiento = 1;

        String resultado = "";

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            // Solo letras minúsculas solo pruebo 2
            if (letra >= 'a' && letra <= 'z') {

                char nueva = (char) (letra + desplazamiento);

                // Si se pasa de 'z', vuelve a 'a'
                if (nueva > 'z') {
                    nueva = (char) (nueva - 26);
                }

                resultado += nueva;
            } else {
                resultado += letra;
            }
        }

        System.out.println("Resultado: " + resultado);
    }
}