/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



public class EnvioExpress implements EstrategiaEnvio {
    
     // implemetacion del calculo del valor para el envio express
    @Override
    public float calcularCosto (float peso) {
        
        return 2000 + (peso * 800);
    }
    
    //implementacion del tiempo de entrega para el envio express
    @Override
    public int calcularTiempoEntrega () {
        return 5;
    }
    
    
    
}
