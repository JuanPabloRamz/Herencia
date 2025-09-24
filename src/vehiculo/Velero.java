/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculo;

/**
 *
 * @author Ramir
 */
public class Velero extends Acuatico {
    public Velero(String NombredelVehiculo){
        super(NombredelVehiculo);
    }
    @Override
    public void Accionquehace(){
        System.out.println(" Alzar las velas en el mastin");
    }
    
    public void vel(){
        System.out.println(super.getNombredelVehiculo());
    }
}
