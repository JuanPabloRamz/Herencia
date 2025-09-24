/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculo;

/**
 *
 * @author Ramir
 */
public class Avion extends Aereo {
    public Avion(String NombredelVehiculo){
        super(NombredelVehiculo);
    }
    
    @Override
    public void Accionquehace(){
        System.out.println(" Aterriza");
    }
    public void avi(){
        System.out.println(super.getNombredelVehiculo());
    }
}
