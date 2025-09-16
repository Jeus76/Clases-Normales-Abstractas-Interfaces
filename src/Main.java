import Comidas.*;

public class Main {
    public static void main(String[] args) {
        //Preparar Pizza
        Pizza pizza = new Pizza();
        pizza.prepararMasa(); //Extiende de la clase Preparacion
        pizza.meterHorno(); //Implementa la interfaz Coccion
        pizza.servir(); //Extiende de la clase Preparacion

        //Preparar Pasta
        Pasta pasta = new Pasta();
        pasta.prepararMasa(); //Extiende de la clase Preparacion
        pasta.meterHorno(); //Implementa la interfaz Coccion
        pasta.servir(); //Extiende de la clase

//Grupo: Jesus Alejandro Hernandez Mendez, Luis Holgado Arranz, Eduardo Noriega Rodriguez

    }
}