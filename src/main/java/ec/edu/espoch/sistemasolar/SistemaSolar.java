package ec.edu.espoch.sistemasolar;

public class SistemaSolar {

    public static void main(String[] args) {
        Planeta planetaUno = new Planeta();
        planetaUno.nombre = "Tierra";
        planetaUno.cantidadSatelites = 1;
        planetaUno.masa = 5.972e24;
        planetaUno.volumen = 1.08321e12;
        planetaUno.diametro = 12742;
        planetaUno.distanciaAlSol = 149597870;
        planetaUno.tipoPlaneta = TipoPlaneta.TERRESTRE;
        
        planetaUno.imprimirPlaneta();
        planetaUno.imprimirInformacionPlaneta();
        System.out.println("");
        
        Planeta planetaDos = new Planeta();
        planetaDos.nombre = "Jupiter";
        planetaDos.cantidadSatelites = 79;
        planetaDos.masa= 1.898e27;
        planetaDos.volumen = 1.43128e15;
        planetaDos.diametro = 139820;
        planetaDos.distanciaAlSol = 778500000;
        planetaDos.tipoPlaneta = TipoPlaneta.GASEOSO;
        
        planetaDos.imprimirPlaneta();
        planetaDos.imprimirInformacionPlaneta();
        System.out.println("");
    }
}