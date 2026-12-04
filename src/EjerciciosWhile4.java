//Introducir un entero no negativo,
// y convertirlo a binario, octal y hexadecimal. (BinarioOctalHexadecimal)

void main(String[] args) {
    Scanner lector = new Scanner(System.in); //Inicializo el scanner

    //Input
    System.out.println("Introduzca un número entero no negativo");
    int num = Integer.parseInt(lector.nextLine());

    //------------ Convertirlo a binario ------------

    //Inicializo el int que almacenará el valor del carácter de num durante el recorrido
    int numBase2 = 0;

    //Inicializo otro int que almacenará el valor cambiante del carácter de num durante el recorrido
    int numDiv = 0;

    //Inicializo la variable que contendrá el binario final
    String binFin = "";

    //Inicializo la primera reduccion de numDiv ya que no la puedo meter en el bucle while

    numBase2 = num;
    binFin += numBase2%2;
    numDiv = numBase2/2;

    while (numDiv>1){   //Hago un bucle while que vaya reduciendo numDiv y se detenga cuando este = 1
        binFin += numDiv%2;
        numDiv = numDiv/2;
    }

    //Interacción final que completa el número binario
    binFin += numDiv%2;
    numDiv = numDiv/2;


    //Inicializo un String (binFinDef) que almacenará el binario final definitivo

    String binFinDef = "";

    //Inicializo un bucle for que recorra binFin de atrás adelante y lo almacene en binFinDef
    //(Ahora mismo binFin es el binario pero dado la vuelta, solo tengo que ponerlo del revés
    for (int i = binFin.length()-1; i >=0 ; i--) {
        binFinDef += binFin.charAt(i);
    }

    //Output
    System.out.println(num + " En binario es: "+binFinDef);

    //------------ Convertirlo a octal ------------

    //Inicializo el int que almacenará num convertido a int

    int numBase8 = num;

    //Inicializo el int que contendrá el cociente de las divisiones efectuadas

    int divNumBase8 = numBase8/8;

    //Inicializo el int que contendrá el Resto de las divisiones efectuadas

    int restoNumBase8 = numBase8%8;

    //Inicializo el String que almacenará el octal final NO definitivo

    String base8Fin = "";


    //Para convertir el decimal a base 8 tengo que realizar divisiones enteras hasta que el cociente sea 0

    while (divNumBase8 != 0){

        base8Fin += restoNumBase8;
        restoNumBase8 = divNumBase8%8;
        divNumBase8 /= 8;

    }

    base8Fin += restoNumBase8;  //Este le pongo fuera para que coja el último valor ya que los valores se añaden al principio del while

    //Inicializo un String (octFinDef) que almacenará el binario final definitivo

    String base8FinDef = "";

    //Inicializo un bucle for que recorra base8Fin de atrás adelante y lo almacene en base8FinDef
    //(Ahora mismo base8Fin es el binario pero dado la vuelta, solo tengo que ponerlo del revés
    for (int i = base8Fin.length()-1; i >=0 ; i--) {
        base8FinDef += base8Fin.charAt(i);
    }

    //Output
    System.out.println(num + " En octal es: " + base8FinDef);

    //------------ Convertirlo a hexadecimal ------------

    //Inicializo el int que almacenará num convertido a int

    int numBase16 = num;

    //Inicializo el int que contendrá el Resto de las divisiones efectuadas

    int restoNumBase16 = 0;

    //Voy a hacer un switch para determinar los casos en los que los números se convierten en letras

    String digito = "";


    //Inicializo un String que almacenará los restos de las divisiones efectuadas

    String base16restos = "";

    //Para convertir el decimal a base 16 tengo que realizar divisiones enteras hasta que el cociente sea 0

    while (numBase16 > 0){


        //Calculo de restos

        restoNumBase16 = numBase16%16;


        switch (restoNumBase16) {
            case 10:
                digito = "A";
                break;
            case 11:
                digito = "B";
                break;
            case 12:
                digito = "C";
                break;
            case 13:
                digito = "D";
                break;
            case 14:
                digito = "E";
                break;
            case 15:
                digito = "F";
                break;
            default:
                digito = String.valueOf(restoNumBase16);
        }
        //Guardo el resto en un digito
        base16restos += digito;

        //Actualizo el número
        numBase16 /= 16;

    }

    //Inicializo un String (base16FinDef) que almacenará el binario final definitivo

    String base16FinDef = "";

    //Inicializo un bucle for que recorra base16restos de atrás adelante y lo almacene en base16FinDef
    //(Ahora mismo base16Fin es el binario pero dado la vuelta, solo tengo que ponerlo del revés
    for (int i = base16restos.length()-1; i >=0 ; i--) {
        base16FinDef += base16restos.charAt(i);
    }
    if (num == 0) {  //Añado para el 0 también
        base16FinDef = "0";
    }

    //Output
    System.out.println(num + " En base 16 es: " + base16FinDef);

}