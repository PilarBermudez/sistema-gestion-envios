/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */



// interfaz que define los metodos de todas las estrategias de envio
public interface EstrategiaEnvio {
    
    //calcula el costo de envio por estrategia segun el peso
    public abstract float calcularCosto (float peso);
    
    //tiempo de entrega
    public abstract int calcularTiempoEntrega ();
    
}
