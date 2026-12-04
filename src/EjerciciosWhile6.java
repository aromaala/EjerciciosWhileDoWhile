// Modifica el ejercicio anterior para que una vez adivinado el número el
// sistema muestre el siguiente mensaje: "Quieres volver a jugar (S/N)":
//
//- En caso de introducir N la aplicación se detendrá
//- En caso de introducir S la aplicación empezará de nuevo
// (generando un aleatorio, pidiendo números hasta acertar el generado, etc...)
// Cuando el usuario acierte el número generado se mostrará un mensaje diciendo si ha superado
// el record de intentos (si ha hecho menos intentos que las veces anteriores) (AdivinaRecord)

void main(String[] args) {
    int num = (int) (Math.random() * 21); //Inicializo el numero aleatorio

    int num2 = 0; //Inicializo el número introducido por el usuario

    Scanner lector = new Scanner(System.in); //Inicializo el Scanner

    int AdivinaRecord = 0; //Inicializo la variable que contendrá el record

    int contador = 0; //Inicializo la variable que contendrá el contador de intentos

    boolean gameOn = true; //Inicializo un booleano que determine si el juego continua

    //String continuar = ""; //Inicializo un String que almacene la respuesta del jugador sobre continuar el juego

    System.out.println(num);

    while (gameOn == true) {
        System.out.println("Introduzca un número del 0 al 20 a ver si adivina en cual estoy pensando");
        num2 = Integer.parseInt(lector.nextLine());
        contador ++;


        if (num2 == num){
            System.out.println("Ha acertado");
            if (contador < AdivinaRecord){
                System.out.println("Has batido tu record de " + AdivinaRecord + " veces");
                System.out.println("Lo has conseguido en " + contador + " veces");

            }

            System.out.println("Quieres volver a jugar (S/N)");
            String continuar = lector.nextLine();

            if (continuar.equals("N")){
                gameOn = false;
                break;
            } else {
                num = (int) (Math.random() * 21); //Inicializo el nuevo numero aleatorio
                System.out.println(num);
                AdivinaRecord = contador;
                contador = 0;
            }
        }
    }
}