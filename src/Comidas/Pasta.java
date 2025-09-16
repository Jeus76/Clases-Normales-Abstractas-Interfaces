package Comidas;

public class Pasta extends Preparacion implements Coccion {

    @Override
    public void meterHorno() {
        int temperatura = 90;
        System.out.println("metemos al horno la pasta a " + temperatura + "°C");

    }
//Grupo: Jesus Alejandro Hernandez Mendez, Luis Holgado Arranz, Eduardo Noriega Rodriguez

}
