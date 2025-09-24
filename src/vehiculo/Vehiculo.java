
package vehiculo;

public class Vehiculo {
    
        private String NombredelVehiculo;

     public Vehiculo(String NombredelVehiculo) {
        this.NombredelVehiculo = NombredelVehiculo;
    }

    public String getNombredelVehiculo() {
        return NombredelVehiculo;
    }

    public void setNombredelVehiculo(String NombredelVehiculo) {
        this.NombredelVehiculo = NombredelVehiculo;
    }
    
    public void Accionquehace(){
        System.out.println(NombredelVehiculo + " Transportar");
    }
    }
    

