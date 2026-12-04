//Generar números enteros aleatorios entre 0 y 100 hasta obtener el 0.
// El programa mostrará cada uno de los datos generados y obtendrá el mayor de los
// números generados. (MayorNumero)

void main(String[] args) {
    //Inicializo el int que contendrá los números generados
    int num = 1; //Lo inicializo a uno para poder hacer el while

    //Inicializo el ArrayList que contendrá todos los números generados en el bucle while
    ArrayList<Integer> numeros = new ArrayList<>();

    //Inicializo un while que se detenga cuando num = 0
    while (num != 0){
        num = (int) (Math.random() * 101);
        numeros.add(num);
        System.out.println(num);
    }
    //Imprimo en consola el mayor número en el ArrayList numeros
    System.out.println("El mayor número ha sido: " +  Collections.max(numeros));
}