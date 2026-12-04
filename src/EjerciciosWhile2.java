//Calcúlese el mínimo común múltiplo de dos números entre 1 y 100.
// Para obtener el mcm se tomará uno de los valores introducidos y se irá multiplicando
// por 1, 2, 3, etc, hasta que el valor obtenido sea múltiplo del otro número, que sería el
// valor buscado. (MinimoComunMultiplo)

void main(String[] args) {

    //Input
    Scanner lector = new Scanner(System.in);

    System.out.println("Introduzca un número del 1 al 100");
    int num = Integer.parseInt(lector.nextLine());

    System.out.println("Introduzca otro número del 1 al 100");
    int num2 = Integer.parseInt(lector.nextLine());

    //Inicializo dos valores int que almacenen los múltiplos de cada numero
    int multi1 = 1;
    int multi2 = 1;
    //Inicializo un int que almacen el MinimoComunMultiplo

    int MinimoComunMultiplo = 0;

    //Inicializo un booleano que determine si ya se ha cumplido el minimo comun múltiplo

    boolean mincommulOk = false;

    //Inicializo un bucle for dentro de otro que recorra los múltiplos de ambos números

    for (int i = 0; i < 10; i++) {
        multi1 = num * (i+1);
        for (int j = 0; j < 10; j++) {
            multi2 = num2 * (j+1);

            if (multi1 == multi2){
                MinimoComunMultiplo = multi1;
                mincommulOk = true;
                break;
            }
        }
        if (multi1 == multi2){
            MinimoComunMultiplo = multi1;
            mincommulOk = true;
            break;
        }

    }
    if (mincommulOk) {
        System.out.println("El MinimoComunMultiplo es " + MinimoComunMultiplo);
    }

}