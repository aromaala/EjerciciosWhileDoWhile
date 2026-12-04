//Modifica el ejercicio anterior para hacer una calculadora. Nada más ejecutar se mostrarán las opciones disponibles
//
//- Bienvenido a la aplicación de calculos
//- Introduce operando uno:
//- Introduce operando dos:
//-
//    1. Sumar
//-
//    1. Restar
//-
//    1. Multiplicar
//-
//    1. Dividir
//-
//    1. Módulo
//-
//    1. Salir
//- Selecciona la operacion que quieres realizar.
//
//Al seleccionar una de las opciones el sistema realizará la operación correspondiente y
//mostrará el resultado por pantalla de la siguiente forma "El resultado de la operación
// es:". Una vez terminada la operación volverá a mostrar el menú y pedir dos números nuevos.
// (MenuCalculo)

void main(String[] args) {
    System.out.println("Bienvenido a la aplicación del menú");

    System.out.println("" +
            "1. Sumar\n" +

            "2. Restar\n" +

            "3. Multiplicar\n" +

            "4. Dividir\n" +

            "5. Módulo\n" +

            "6. Salir");
    Scanner lector = new Scanner(System.in);

    String opcion = ""; //Inicializo el str que contendrá la opción seleccionada

    int num = 0; //Incializo el int que contendrá el resultado

    int num1; //Incializo el int que contendrá el primer numero

    int num2; //Incializo el int que contendrá el segundo numero

    while (!opcion.equals("6")){


        System.out.println("Introduce la opción seleccionada");
        opcion = lector.nextLine();
        System.out.println("Ha escogido la opción " + opcion);

        //Hago un condicional para contemplar errores en la selección de opción
        if (Integer.parseInt(opcion) > 6 || Integer.parseInt(opcion) < 1){
            System.out.println("opción no contemplada");
        }

        //Hago otro condicional para que si el usuario elige salir no le pida los dos números
        if (Integer.parseInt(opcion) != 6){
            //Pido dos numeros
            System.out.println("Introduzca el primer número");
            num1 = Integer.parseInt(lector.nextLine());

            System.out.println("Introduzca el segundo número");
            num2 = Integer.parseInt(lector.nextLine());

            if (Integer.parseInt(opcion) == 1){ //Suma
                num = num1 + num2;
            }
            if (Integer.parseInt(opcion) == 2){ //Resta
                num = num1 - num2;
            }
            if (Integer.parseInt(opcion) == 3){ //Multiplicación
                num = num1 * num2;
            }
            if (Integer.parseInt(opcion) == 4){ //Division
                num = num1 / num2;
            }
            if (Integer.parseInt(opcion) == 5){ //Módulo
                num = num1 % num2;
            }
            System.out.println("El resultado es: " + num);
        }
    }
}