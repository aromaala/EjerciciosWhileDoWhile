//Modifica el ejercicio anterior para hacer una calculadora de cambios de base.
// Nada más ejecutar se mostrarán las opciones disponibles
//
//- Bienvenido a la aplicación de cambios de base
//    - Introduce el número que quieres cambiar de base:
//    - Pasar a base2
//    - Pasar a base8
//    - Pasar a base16
//    - Salir
//    - Selecciona la base a la que quieres pasar
//
//Al introducir un número el sistema comprobará que es mayor que 0. En caso de no serlo
// mostrará el mensaje "No válido, introduce otro", esperando una nueva introducción de datos.
// Una vez introducido, al seleccionar una de las opciones el sistema realizará la conversión
// correspondiente y mostrará el resultado por pantalla de la siguiente forma "El número XX
// en base10 es igual que XX en baseXX". Una vez terminada la operación volverá a mostrar el
// menú y pedir un número. (MenuBases)

void main(String[] args) {
    System.out.println("Bienvenido a la aplicación del menú");

    System.out.println("" +
            "1. Pasar a base2\n" +

            "2. Pasar a base8\n" +

            "3. Pasar a base16\n" +

            "4. Salir\n");
    Scanner lector = new Scanner(System.in);

    String opcion = ""; //Inicializo el str que contendrá la opción seleccionada

    int num = 0; //Incializo el int que contendrá el resultado

    int num1; //Incializo el int que contendrá el primer numero

    String baseX = ""; //Inicializo un str que contendrá el número en binario

    while (!opcion.equals("4")){


        System.out.println("Introduce la opción seleccionada");
        opcion = lector.nextLine();
        System.out.println("Ha escogido la opción " + opcion);

        //Hago un condicional para contemplar errores en la selección de opción
        if (Integer.parseInt(opcion) > 4 || Integer.parseInt(opcion) < 1){
            System.out.println("opción no contemplada");
        }

        //Hago otro condicional para que si el usuario elige salir no le pida los dos números
        if (Integer.parseInt(opcion) != 4){
            //Pido dos numeros
            System.out.println("Introduzca el número que quiere convertir");
            num1 = Integer.parseInt(lector.nextLine());


            if (Integer.parseInt(opcion) == 1){ //base2
                while (num1>0){
                    int resto = num1 % 2;
                    baseX = resto + baseX;

                    num1 /= 2;
                }
                System.out.println("En binario es " + baseX);
                baseX = ""; //Reset de la variable por si quiere volver a calcular
            }
            if (Integer.parseInt(opcion) == 2){ //base8
                while (num1>0){
                    int resto = num1 % 8;
                    baseX = resto + baseX;

                    num1 /= 8;
                }
                System.out.println("En octal es " + baseX);
                baseX = ""; //Reset de la variable por si quiere volver a calcular
            }
            if (Integer.parseInt(opcion) == 3){ //base16
                String simbolos = "0123456789ABCDEF"; //Inicializo un str que contiene los simbolos que se utilizan en el formato hexadecimal

                while (num1>0){
                    int resto = num1 % 16;
                    baseX = simbolos.charAt(resto) + baseX;

                    num1 /= 16;
                }
                System.out.println("En octal es " + baseX);
                baseX = ""; //Reset de la variable por si quiere volver a calcular
            }
        }
    }
}