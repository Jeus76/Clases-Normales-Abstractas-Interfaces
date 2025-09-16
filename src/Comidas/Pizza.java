package Comidas;

public class Pizza extends Preparacion implements Coccion {

    @Override
    public void meterHorno() {
        int temperatura = 210;
        System.out.println("metemos al horno la pizza a " + temperatura + "°C");

    }
//Grupo: Jesus Alejandro Hernandez Mendez, Luis Holgado Arranz, Eduardo Noriega Rodriguez

}
