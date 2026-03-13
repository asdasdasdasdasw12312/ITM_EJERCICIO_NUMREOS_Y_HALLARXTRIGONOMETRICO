public class Ejercicio {
    public static boolean diferentes(int[] a){
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if(a[i] == a[j]){
                    return false;
                }
            }
        }
        return true;

    }
    public static int numeroMayor(int[] a){
        int mayor = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            if(a[i] >= mayor){
                mayor = a[i];
            }
        }
        return mayor;
    }
    public static int numeroMenor(int[] a){
        int menor = Integer.MAX_VALUE;
        for (int i = 0; i < a.length; i++) {
            if(a[i] <= menor){
                menor = a[i];
            }
        }
        return menor;
    }
    public static void imprimir(clsGenerales cls){
        int k = 0;
         
        int[] numeros = new int[5];
        do{
            cls.Mensaje((k >= 1) ? "Error todos los numeros deben ser diferentes" : "Bievenido al programa");

        for (int i = 0; i < numeros.length; i++) {
            System.out.println();
            numeros[i] = cls.leerEnteroPos("Ingrese el numero # " + (i+1));
        }   
        k++;
        }while(!diferentes(numeros));

        System.out.println(diferentes(numeros));
        int numeroMayor1 = numeroMayor(numeros);
        int numeroMeno1 = numeroMenor(numeros);
        int acomulador = 0;
        for (int i = 0; i < numeros.length; i++) {
            acomulador += numeros[i];
            
        }
        int promedio = (acomulador - numeroMayor1 - numeroMeno1) / 3;
        cls.Mensaje("El promedio es: " + promedio);

    }

    public static void main(String[] args) {
        clsGenerales cls = new clsGenerales();
        imprimir(cls);
        clsGenerales leison = new clsGenerales();
        leison.Mensaje("hola");
        
    
}
}