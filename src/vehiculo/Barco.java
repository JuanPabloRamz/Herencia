/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculo;

/**
 *
 * @author Ramir
 */
public class Barco extends Acuatico {
     public Barco(String NombredelVehiculo){
        super(NombredelVehiculo);
    }
    
    @Override
    public void Accionquehace(){
        System.out.println(" Prender Motor de aspas");
    }
    
    public void bar(){
        System.out.println(super.getNombredelVehiculo());
    }
}
