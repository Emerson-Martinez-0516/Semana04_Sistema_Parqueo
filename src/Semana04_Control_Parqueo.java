import java.util.Locale;
import java.util.Scanner;
public class Semana04_Control_Parqueo {

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        int motocicleta = 0;
        int auto = 0;
        int vehiculo_grande = 0;
        int pago = 0;
        int ticket_Perdido = 0;
        double totalRecaudado = 0.00;

        double pagoMasAlto = -1.0;
        String placaPagoAlto = "";

        System.out.println("Digite la cantidad de Vehículos a Ingresar");
        int cantidad_Vehiculos = scan.nextInt();

        if (cantidad_Vehiculos <= 0) {
            System.out.println("La cantidad de Vehículos debe ser mayor a 0");
            System.out.println("Ingresar nuvamente la cantidad de Vehículos a Ingresar");
            cantidad_Vehiculos = scan.nextInt();
        }

        System.out.println("Ingresar su número de placa");
        String noPlaca = scan.nextLine();


        int opcion;

        do {
            System.out.println("Selecione una opción de Vehículo");
            opcion = scan.nextInt();

            switch (opcion){
                case 1:
                   int moto = motocicleta + opcion;
            }
        }while (opcion != 3);

        System.out.println("Ingrese la cantidad de horas estacionadas");
        double horas_estacionadas = scan.nextDouble();

        if(horas_estacionadas <= 0){
            System.out.println("Las horas deben ser mayor a 0");
            System.out.println("Ingrese la cantidad de horas estacionadas");
            horas_estacionadas = scan.nextDouble();
        }

        System.out.println("¿Perdió el Ticket?");

    }

    public static boolean esNumero(String texto){
        if(texto.isEmpty()){
            return false;
        }

        for(int i=0; i < texto.length(); i++){
            char caracter = texto.charAt(i);
            if(!Character.isDigit(caracter)){
                return false;
            }
        }
        return true;
    }

    public static int lEntero(Scanner scan, String mensaje, int minimo, int maximo){
        int valor = 0;
        boolean esValido = false;

        do{
            System.out.println(mensaje);
            String entrada = scan.nextLine().trim();

            if(!esNumero(entrada)){
                System.out.println("Debe ingresar un número entero válido");
                esValido = false;
            }else{
                valor = Integer.parseInt(entrada);
                if(valor < minimo || valor > maximo){
                    System.out.println("El valor debe estarr entre " + minimo + " y " + maximo);
                    esValido = false;
                }else{
                    esValido = true;
                }
            }
        }while(!esValido);
        return valor;
    }

    public static String leerPlaca(Scanner scan){
        String placa;
        boolean esValida = false;

        do{
            System.out.println("Ingrese la placa del Vehículo: ");
            placa = scan.nextLine().trim();

            if(placa.isEmpty()){
                System.out.println("La placa no puede estar vacía");
            }else{
                esValida = true;
            }
        }while (!esValida);
        return placa;
    }

    public static boolean ticketPerdido(Scanner scan){
        String respuesta;
        boolean esValida = false;

        do{
            System.out.println("¿Perdió el ticket? (S/N): ");
            respuesta = scan.nextLine().trim().toUpperCase();

            if(respuesta.equals("S") || respuesta.equals("N")){
                esValida = true;
            }else{
                System.out.println("La respuesta debe ser S o N");
            }
        }while(!esValida);
        return respuesta.equals("S");
    }

    public static double obtenerTarifa (int tipoVehiculo){
        double tarifa;

        switch(tipoVehiculo){
            case 1:
                tarifa = 5.00;
                break;
            case 2:
                tarifa = 8.00;
                break;
            case 3:
                tarifa = 12.00;
                break;
            default:
                tarifa = 0.00;
                break;
        }
        return tarifa;
    }

    public static String obtenerNombreVehiculo(int tipoVehiculo){
        String nombre;

        switch(tipoVehiculo){
            case 1:
                nombre = "Motocicleta";
                break;
            case 2:
                nombre = "Automóvil";
                break;
            case 3:
                nombre = "PickUp o Camioneta";
                break;
            default:
                nombre = "Desconocido";
                break;
        }
        return nombre;
    }

    public static double calcularDescuento(double subtotal, int horas){
        double descuento = 0.0;

        if(horas>8){
            descuento = subtotal * 0.15;
        }
        return descuento;
    }

    public static double calcularPago(int horas, double tarifa){
        double subtotal = horas * tarifa;
        double descuento = calcularDescuento(subtotal, horas);
        return subtotal - descuento;
    }

    public static double calcularPago(int horas, double tarifa, double recargo){
        double pagoBase = calcularPago(horas, tarifa);
        return pagoBase + recargo;
    }



}
