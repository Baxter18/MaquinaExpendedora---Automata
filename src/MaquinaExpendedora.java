import java.util.Scanner;

public class MaquinaExpendedora {

    public static void main(String[] args) {

        int moneda = 0;
        int saldo = 0;
        boolean ingreso = true;
        String Producto = "";
        int precio = 0;

        Scanner sc = new Scanner(System.in);

        while (ingreso==true) {
            System.out.println("Inserte las Monedas (0 para terminar): ");
            moneda = sc.nextInt();

            if (moneda == 0) {
                if(saldo<10){
                   System.out.println("Error"); 
                } else {
                    ingreso = false;
                }
            } else {
                if(moneda == 5 || moneda == 10 || moneda == 25 || moneda==50 || moneda==100){
                    if((saldo + moneda)>100){
                        System.out.println("Se paso del saldo maximo");
                        System.out.println("Vuelto: " + moneda + "$");
                    } else {
                        saldo += moneda;
                        if(saldo == 100){
                            System.out.println("Limite Alcanzado, pasando al menu");
                            ingreso = false;
                        }
                    }
                } else {
                    System.out.println("Moneda no reconocida por la maquina");
                }
            }
        }

        System.out.println("Saldo total: " + saldo + "$");
        System.out.println("Selecciona el producto: ");
        System.out.println("1. Chicle(10$)");
        System.out.println("2. Pan(25$)");
        System.out.println("3. Gaseosa(60$)");
        System.out.println("4. Papas(80$)");
        System.out.println("5. Salchipapa(100$ o 1D)");
        int opcion = sc.nextInt();

        switch(opcion){
            case 1:
                precio = 10;
                Producto = "Chicle";
                break;
            case 2:
                precio = 25;
                Producto = "Pan";
                break;
            case 3:
                precio = 60;
                Producto = "Gaseosa";
                break;
            case 4:
                precio = 80;
                Producto = "Papas";
                break;
            case 5:
                precio = 100;
                Producto = "Salchipapa";
                break;
            default:
                Producto = "No Existente";
                break;
        }

        if(Producto == "No Existente"){
            System.out.println("Opcion no valida. Devolviendo dinero: " + saldo + "$");
        } else{
            if(saldo >= precio){
                int vuelto = saldo - precio;
                System.out.println("Tome su producto: " + Producto);
                if (vuelto>0) {
                    System.out.println("Tome su vuelto: " + vuelto + "$");
                } 
            } else {
                System.out.println("Saldo insuficiente para: " + Producto);
                System.out.println("Devolviendo dinero: " + saldo + "$");
            }
        }

        saldo = 0;
        System.out.println("Reiniciando Sistema");
    }
}

