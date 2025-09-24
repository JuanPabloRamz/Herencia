/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculo;

/**
 *
 * @author Ramir
 */
public class Helicoptero extends Aereo {
     public Helicoptero(String NombredelVehiculo){
        super(NombredelVehiculo);
    }
    
    @Override
    public void Accionquehace(){
        System.out.println(" Prende las helices");
    }
    
    public void heli(){
        System.out.println(super.getNombredelVehiculo());
    }
}
