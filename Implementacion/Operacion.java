package Implementacion;

public class Operacion {
    
 private int numeroCorte;
 private String nombreTaller;
 private int cantidadFallas;
 private int prendasIngresadas;
 private String Operacion;

 public Operacion(int numCorte,String nomTaller,int cantFallas, int prIngresadas,String Op){

  numeroCorte = numCorte;
  nombreTaller = nomTaller;
  cantidadFallas = cantFallas;
  prendasIngresadas = prIngresadas;
  Operacion = Op;
 }
}
