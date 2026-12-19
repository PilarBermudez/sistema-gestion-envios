/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */



public class Main {


    public static void main(String[] args) {
        System.out.println();
        System.out.println("Datos del Envio: ");
        
        Envio envio1 = new EnvioBuilder()
            .conId(" ENV-001")
            .conDestinatario("Juan Perez")
            .condireccionOrigen("Berisso")
            .condireccionDestino("La pampa")
            .conPeso(3)
            .conTipoServicio("Express")
            .build();
        
        System.out.println(envio1);
        System.out.println();
        
        new EnvioFacade().registrarEnvio((float) envio1.getPeso(), new EnvioExpress());
        
        // creacion de la calculadora de envios 
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        
        float peso = 3;

        // estrategia estandar
        calculadora.setEstrategia(new EnvioEstandar ());

        System.out.println();
        
        System.out.println("Tipos de Envio: ");
        
        System.out.println();

        System.out.println ("Envio Estandar: ");
        
        System.out.println ("el costo estandar es: $" + calculadora.calcularCosto (peso));
        
        System.out.println ("el tiempo de entrega es :" + calculadora.calcularTiempoEntrega() + " dias");
        
        
        //estrategia a express
        calculadora.setEstrategia(new EnvioExpress());
        
        System.out.println();

        System.out.println ("Envio Express: ");
        
        System.out.println ("el costo express es: $" + calculadora.calcularCosto (peso));
        
        System.out.println ("el tiempo de etrega es: " + calculadora.calcularTiempoEntrega() + " dias");
        
        
        // estrategia a prioritario
        calculadora.setEstrategia(new EnvioPrioritario ());

        System.out.println();
        
        System.out.println ("Envio Prioritario: ");
        
        System.out.println("el costo prioritario es: $" + calculadora.calcularCosto (peso));
        
        System.out.println ("el tiempo de entrega es: " + calculadora.calcularTiempoEntrega() + " dia");
        
    }
    
    
}
