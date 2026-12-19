/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class EnvioEstandar implements EstrategiaEnvio {
    
    // implemetacion del calculo del valor para el envio estandar
    @Override
    public float calcularCosto (float peso) {
        return 1000 + (peso * 500);
    }
    
    //implementacion del tiempo de entrega para el estandar
    @Override
    public int calcularTiempoEntrega () {
        return 10;
    }
    
    
  
}
