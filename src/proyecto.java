import java.util.Scanner;

public class proyecto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        int bebidasSelecciona;
        int dineroingresado;
        int precio;

        String[] bebidas = {"coca cola", "fanta", "agua"};
        int[] precios = {1500, 1300, 1000};

        System.out.println("ingrese una opcion");
        System.out.println("1 comprar bebida");
        System.out.println("2 ver precio");
        System.out.println("3 salir");

        opcion = Integer.parseInt(scanner.nextLine());

        switch (opcion){
            case 1:
                System.out.println("seleccionar bebidas");
                for( int i = 0; i<bebidas.length; i++){
                    System.out.println(bebidas[i] + "-$" + precios[i]);
                }
                bebidasSelecciona = Integer.parseInt(scanner.nextLine());
                if (bebidasSelecciona>0 && bebidasSelecciona< bebidas.length){
                    System.out.println("ingresar dinero");
                    dineroingresado = Integer.parseInt(scanner.nextLine());
                    if(dineroingresado>= precios[bebidasSelecciona]){
                        System.out.println("disfruta tu "+bebidas[bebidasSelecciona]);
                        System.out.println("vuelto"+(dineroingresado - precios[bebidasSelecciona]));
                     }else{
                        System.out.println("dinero insuficiente");
                    }

                }else{

                System.out.println("opcion no es valida");
            }
                break;




        }
    }
}
