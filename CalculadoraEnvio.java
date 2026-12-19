/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


//calcula el valor y tiempo de entrega segun la estrategia seleccionada
public class CalculadoraEnvio {
    
    private EstrategiaEnvio estrategia;
    
    public void setEstrategia (EstrategiaEnvio estrategia) {
        this.estrategia = estrategia;
    }
    
    public float calcularCosto (float peso) {
        return estrategia.calcularCosto (peso);
    }
    
    
    public int calcularTiempoEntrega () {
        return estrategia.calcularTiempoEntrega ();
        
    }
    
}
