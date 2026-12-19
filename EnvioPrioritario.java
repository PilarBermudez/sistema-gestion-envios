/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



public class EnvioPrioritario implements EstrategiaEnvio {
    
     // implemetacion del calculo del valor para el envio prioritario
    @Override
    public float calcularCosto (float peso) {
        
        return 3000 + (peso * 1500);
  
    }
    
    //implementacion del tiempo de entrega para el envio prioritario
    @Override
    public int calcularTiempoEntrega () {
        return 1;
    }
    
    
    
    
}
