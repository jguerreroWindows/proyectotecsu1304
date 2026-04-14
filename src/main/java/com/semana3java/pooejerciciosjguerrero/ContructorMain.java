package com.semana3java.pooejerciciosjguerrero;

import Abstractas.Vehiculo;
import Model.Auto;
import Model.Moto;

public class ContructorMain {

    public static void main(String[] args){
        Vehiculo vehiculo1 = new Auto("Toyota", "Corolla",4);
        Vehiculo vehiculo2 = new Moto("Yamaga", "FZ",true);

        vehiculo1.encender();
        vehiculo1.acelerar(30);
        vehiculo1.mostrarInformacion();
        vehiculo1.frenar(30);
        vehiculo1.apagar();

        System.out.println("Vehiculo 2");

        vehiculo2.encender();
        vehiculo2.acelerar(50);
        vehiculo2.mostrarInformacion();
        vehiculo2.frenar(11);
        vehiculo2.apagar();

    }
}
