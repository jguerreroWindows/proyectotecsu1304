package Model;

import Abstractas.Vehiculo;
import Interface.Encendible;

public class Moto extends Vehiculo  {

    private boolean tieneCasoGuardado;

    public Moto(String marca, String modelo, boolean tieneCasoGuardado) {
        super(marca, modelo);
        this.tieneCasoGuardado = tieneCasoGuardado;
    }

    public boolean isTieneCasoGuardado() {
        return tieneCasoGuardado;
    }
    public void setTieneCasoGuardado(boolean tieneCasoGuardado) {
        this.tieneCasoGuardado = tieneCasoGuardado;
    }
    @Override
    public void encender() {
        System.out.println("La moto ha sido encendico con llave o boton");
    }
    @Override
    public void apagar() {
        System.out.println("La  moto ha sido apagado");
    }
    @Override
    public void mostrarInformacion() {
        System.out.println("**********************Informacion del auto******************");
        System.out.println("Marca: "+getMarca());
        System.out.println("Modelo: "+getModelo());
        System.out.println("Tiene Casco Guardado: "+tieneCasoGuardado);
        System.out.println("Velocidad  actual: "+getVelocidad() +" km/h");

    }
}
