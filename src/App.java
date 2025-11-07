public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        int altura = 0;
        while (!correcto) {
            try {
                altura = Integer
                        .parseInt(System.console().readLine("Por favor, introduzca la altura del reloj de arena: "));
                if (altura >= 3 && altura % 2 != 0) {
                    correcto = true;
                } else{
                    System.out.println("Datos incorrectos. Debe introducir una altura impar mayor o igual a 3.");
                    correcto = false;
                    }
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número valido.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        int espacios = 0;
        int mitad = 0;
        int aux = altura;
        while (mitad != altura) {
            for (int i = 0; i < espacios; i++) {
                System.out.print(" ");
            }
            for (int j = 0; j < aux; j++) {
                System.out.print("*");
            }
            mitad ++;
            int sumaAlt = (mitad >= (int) Math.ceil(altura / 2.0)) ? 2 : -2;
            int sumaEsp = (mitad >= (int) Math.ceil(altura / 2.0)) ? -1 : 1;
            espacios += sumaEsp;
            aux += sumaAlt;
            System.out.println("");
        }

    }
}
