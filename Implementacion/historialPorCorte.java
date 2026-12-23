package Implementacion;

public class historialPorCorte {
    
 private corte aCorte;
 private int cantFallasPorTaller;
 private int precioUnitario;
 private int cantPrendas;

 public historialPorCorte(corte corte){

  this.aCorte = corte;
  this.cantFallasPorTaller = 0;
 }

 public int obtenerNumCorte(){

  return aCorte.id();
 }
 public int obtenerCantFallas(){

  return cantFallasPorTaller;
 }
 public void registrarFallas(int fallas){

  cantFallasPorTaller += fallas;
 }
 public int cantidadPrendas(){

  return aCorte.obtenerCantPrendas();
 }
 public int precioU(){

 return aCorte.obtenerPrecioU();
 }

}
