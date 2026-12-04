//Realizar un menú de 4 opciones, donde se mostrará por pantalla el siguiente formato
//
//- Bienvenido a la aplicación del menú
//-
//    1. Opción1
//-
//    1. Opción2
//-
//    1. Opción3
//-
//    1. Opción4
//-
//    1. Salir
//- Introduce la opción seleccionada
//
//Una vez mostrado la última línea, el sistema esperará a que el usuario introduzca un dato.
// Dependiendo de la opción seleccionada aparecerá un mensaje por pantalla que ponga
// "La opción seleccionada es X". En el caso de meter una diferente pondrá "opción no
// contemplada". El programa se repetiría hasta que introduzca el 5 (MenuSimple)

void main(String[] args) {
    System.out.println("Bienvenido a la aplicación del menú");

    System.out.println("" +
            "1. Opción1\n" +

            "2. Opción2\n" +

            "3. Opción3\n" +

            "4. Opción4\n" +

            "5. Salir");
    Scanner lector = new Scanner(System.in);

    String opcion = ""; //Inicializo el str que contendrá la opción seleccionada

    while (!opcion.equals("5")){
        System.out.println("Introduce la opción seleccionada");
        opcion = lector.nextLine();
        System.out.println("Ha escogido la opción " + opcion);
        if (Integer.parseInt(opcion) > 5 || Integer.parseInt(opcion) < 1){
            System.out.println("opción no contemplada");
        }
    }
}