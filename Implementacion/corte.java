package Implementacion;

public class corte{
    
 private int cantidad;
 private int id;
 private String descripcion;
 private String estado;
 private String nombreTallerActual;
 private int fallas;

 public corte(int cantidad, String descripcion, String estado, int id){

  this.cantidad = cantidad;
  this.descripcion = descripcion;
  this.estado = estado;
  fallas = 0;
  this.id = id;
 }
 public String obtenerNombreTallerActual(){

  return nombreTallerActual;
 }
 public void asignarTallerActual(String taller){

  this.nombreTallerActual = taller;
 }

 public void registrarFallas(int fallas){

  this.fallas += fallas;
 }
 public int id(){

  return id;
 }
 public String descripcion(){

  return descripcion;
 }
 public int fallas(){

  return fallas;
 }
}
