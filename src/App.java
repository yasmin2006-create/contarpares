//YASMIN LOUISE FONTES GUIMARAES
//1261935138

public class App {
    

        public static int contarPares(int[] array) {
            int contar = 0;
            for (int i = 0; i < array.length; i++) {
                if (array[i] % 2 == 0) {
                    contar++;
                }
            }
    
            return contar;
        }
        public static void main(String[] args) {
            int[] valores = {55,77,88,99};
    
            int resultado = contarPares(valores);
            System.out.println("os pares são: " + resultado);
        }
    }

