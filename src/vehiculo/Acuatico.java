
package vehiculo;

public class Acuatico extends Vehiculo {
      public Acuatico (String NombredelVehiculo){
        super(NombredelVehiculo);
    }
    
    @Override
    public void Accionquehace(){
        System.out.println("Flota");
    }
    
    public void navegar(){
        System.out.println(super.getNombredelVehiculo() + " Flota");
    }
}
