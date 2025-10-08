package ec.edu.espoch.sistemasolar;

public class Planeta {
    //atributos declarados
    public String nombre;
    public int cantidadSatelites;
    public double masa;
    public double volumen;
    public double diametro;
    public double distanciaAlSol;
    public TipoPlaneta tipoPlaneta;

    //metodos
    public void imprimirPlaneta() {
        //imprime todos los atributos
        System.out.println("Nombre: " + nombre);
        System.out.println("Cantidad de satelites: " + cantidadSatelites);
        System.out.println("Masa: " + masa);
        System.out.println("Volumen: " + volumen);
        System.out.println("Diametro: " + diametro);
        System.out.println("Distancia al Sol: " + distanciaAlSol);
        System.out.println("Tipo de planeta: " + tipoPlaneta);
    }
    
    public double calcularDensidad() {
        return masa / volumen;
    }
    
    public boolean planetaExterior() {
        double distancia = 149597870;
        boolean exterior;
        double limiteSuperior = 3.4 * distancia;
        double limiteInferior = 2.1 * distancia;
        if (distanciaAlSol >= limiteInferior && distanciaAlSol <= limiteSuperior) {
            exterior = true;
        } else {
            exterior = false;
        }
        return exterior;
    }
    
    public void imprimirInformacionPlaneta(){
    imprimirPlaneta(); 
    System.out.println("Densidad del planeta: " + calcularDensidad());
    
    if (planetaExterior() == true) {
        System.out.println("El planeta es exterior al cinturón de asteroides.");
    } else {
        System.out.println("El planeta no es exterior al cinturón de asteroides.");
    }
    }
}