
package vehiculo;

public class Aereo extends Vehiculo{
        public Aereo(String NombredelVehiculo){
        super(NombredelVehiculo);
    }
    
    @Override
    public void Accionquehace(){
        System.out.println(" Vuela");
    }
    
    public void volar(){
        System.out.println(super.getNombredelVehiculo() + " Vuela");
    }
}
