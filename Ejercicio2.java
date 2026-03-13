public class Ejercicio2 {
    public static double calcularT(int h, double n, clsGenerales cls){
        double t=0;
        switch (h) {
            case 10:
                t =n/2 + 1;
                
                break;
            case 20:
                t = n+2;
                break;
            case 30:
                t = (n+2) / (n+1);
                break;
            case 40:
                t = 3 * (n/2);
                break;
        
            default:
                cls.Mensaje("Solo puede ingresar valores de h con 10,20,30,40");
                break;
        }
        return t;
    }
    public static double hallarx(clsGenerales cls, double alfa, double beta){
        int h = leerEnteroH(cls);
        
        double alfaRadianes = Math.toDegrees(alfa);
        double betaRadianes = Math.toDegrees(beta);
        double n = cls.leerEntero("Ingrese el valor de n");
        double t =calcularT(h, n, cls);
        double x = 2*t*(Math.sin(alfaRadianes + betaRadianes)) * (Math.cos(alfaRadianes-betaRadianes));
        return x;
    }
    public static int leerEnteroH(clsGenerales cls){
       int a=0;
        while(true){
            a = cls.leerEntero("Ingrese el valor de H");
            if(a != 10 && a != 20 && a != 30 && 1 != 40){
                System.out.println("Debe ingresar un numero que sea valido (10-20-30-40)");
            }else{
                return a;
            }
            
            
        }
    }
    public static void imprimir(clsGenerales cls){
        double alfa = cls.leerReal_f("Ingrese el angulo de alfa");
        double beta = cls.leerReal_f("Ingrese el angulo de beta");
        double x =hallarx(cls, alfa, beta);
        cls.Mensaje("El valor de X es: " + x);

    }
    public static void main(String[] args) {
        clsGenerales cls = new clsGenerales();
        imprimir(cls);
    }
    
}
