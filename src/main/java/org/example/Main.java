package org.example;
import org.example.Modelo.Pokemon;
import org.example.Modelo.Vendedor;
import org.example.Modelo.cliente;
import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //LA TIENDA POKEMON TIENE A DISPOSICION
        //PRODUCTOS BASADOS DE LA SERIE

        //cada producto cuenta con los seguientes datos:
        //ID ENTERO
        //NOMBRE STRING
        //TIPO (PELUCHE , CARTA ,POKEMON VIVO)
        //precio (Double)
        //tipo (AGUA, TIERRA, ELECTRICO,FUEGO)
        //STRING DEESCRIPCION

        //modificadores acceso privado
        //constructores (2)
        //getters y setter
        //DOS objetos usando el constructor lleno}

        cliente objetoCliente = new cliente(1,"pipe San", LocalDate.of(2004-10-06),"Alemania","Berlin",4.6);
        cliente objetoClienteDos = new cliente();

        //Vendedor de la tienda

        Pokemon objetoTres = new Pokemon();
        objetoTres.setNombre("Ditto");
        objetoTres.setTipo("vivo");
        objetoTres.setPrecio(3000.0);
    }
}