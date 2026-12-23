package Implementacion;

import java.util.ArrayList;

public class taller implements ubicacion {

  private int prendasTrabajadas;
  private int cantidadFallas;
  private String nombre;
  private String tipoTaller;
  private ArrayList<corte> cortesEnTaller = new ArrayList<>();
  private ArrayList<historialPorCorte> historial = new ArrayList<>();

  public taller(String nombre, String tipoTaller) {

    cantidadFallas = 0;
    prendasTrabajadas = 0;
    this.nombre = nombre;
    this.tipoTaller = tipoTaller;
  }

  //////////////////////////////////////////////////////////////////
  // funciones que modifican la clase

  public void registrarFallas(int corte, int fallas) {

    this.cantidadFallas += fallas;
    for (corte c : cortesEnTaller) {

      if (c.id() == corte) {

        c.registrarFallas(fallas);
      }
    }for(historialPorCorte h : historial){

      if(h.obtenerNumCorte() == corte){

       h.registrarFallas(fallas);
      }
    }
  }

  public void eliminarCorte(corte corteaEliminar) {

    for (int i = 0; i < cortesEnTaller.size(); i++) {

      if (cortesEnTaller.get(i) == corteaEliminar) {

        cortesEnTaller.remove(i);
      }
    }
  }

  public void agregarCorte(corte corteaAgregar) {

    cortesEnTaller.add(corteaAgregar);
    prendasTrabajadas += corteaAgregar.obtenerCantPrendas();
    historialPorCorte h1 = new historialPorCorte(corteaAgregar);
    historial.add(h1);
  }

  ///////////////////////////////////////////////////////
  // funciones que no modifican la clase

  public String obtenerNombre() {

    return nombre;
  }

  public String resumen() {

    int totalAPagar = 0;
    int totalPorCorte = 0;
    int numCorteAct = historial.get(0).obtenerNumCorte();

    for(historialPorCorte h: historial){
      
     if(numCorteAct == h.obtenerNumCorte()){

      totalPorCorte += (h.cantidadPrendas()-h.obtenerCantFallas())*h.precioU();
     }else{

      totalAPagar += totalPorCorte;
      totalPorCorte = 0;
      numCorteAct = h.obtenerNumCorte();

      totalPorCorte += (h.cantidadPrendas()-h.obtenerCantFallas())*h.precioU();
     }
    }
    totalAPagar += totalPorCorte;

    String resumen = "NombreDelTaller: " + nombre + ", TipoDeTaller: " + tipoTaller + ", PrendasTrabajadas: "
        + prendasTrabajadas + ", CantidadDeFallas: " + cantidadFallas+ ", Total a pagar al taller: " + totalAPagar;

    return resumen;
  }

  public String obtenerTipo(){

    return tipoTaller;
  }
}
