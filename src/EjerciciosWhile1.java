//Leer números enteros hasta introducir un 0.
// El programa obtendrá la suma de todos los números positivos. (SumarPositivos)

void main(String[] args) {
    //Input
    Scanner lector = new Scanner(System.in);

    System.out.println("Introduzca números enteros. El sistema parará cuando introduzca un 0");
    int num = Integer.parseInt(lector.nextLine());

    //Inicializo la variable que contendrá la suma de los positivos
    int SumarPositivos = 0;

    //Condición while
    while (num != 0){
        if (num > 0) {
            SumarPositivos += num;
        }
        num = Integer.parseInt(lector.nextLine());
    }

    System.out.println("La suma total es: " + SumarPositivos);
}