//Crea un programa que genere un número aleatorio (entre 0 y 20) de entrada y
// lo guarde en una variable. El sistema irá pidiendo números al usuario hasta que
// coincida con el aleatorio generado (en caso de no coincidir mostrará el mensaje
// "Lo siento, intentalo de nuevo"). Cuando coincida el sistema deberá mostar el mensaje
// "Enhorabuena, has acertado el número en 5 intentos" (Adivina)

void main(String[] args) {
    int num = (int) (Math.random() * 21); //Inicializo el numero aleatorio

    int num2 = 0; //Inicializo el número introducido por el usuario

    Scanner lector = new Scanner(System.in); //Inicializo el Scanner

    while (num2 != num) {
        System.out.println("Introduzca un número del 0 al 20 a ver si adivina en cual estoy pensando");
        num2 = Integer.parseInt(lector.nextLine());

        if (num2 == num){
            System.out.println("Ha acertado");
            break;
        }
    }
}