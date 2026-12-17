package Implementacion;
import java.util.ArrayList;

public class taller implements ubicacion{
   
 private int prendasTrabajadas;
 private int fallas;
 private String nombre;
 private String tipoTaller;
 private ArrayList<corte> cortesEnTaller = new ArrayList<>();

 public taller(String nombre, String tipoTaller){

  fallas = 0;
  prendasTrabajadas = 0;
  this.nombre = nombre;
  this.tipoTaller = tipoTaller;
 }

 public String obtenerNombre(){

   return nombre;
  }

 public void registrarFallas(int corte, int fallas){

  this.fallas += fallas;
  for (corte c : cortesEnTaller) {

   if(c.id() == corte){

    c.registrarFallas(fallas);
   }
  }
 }

 public void eliminarCorte(corte corteaEliminar){

  for (int i = 0; i < cortesEnTaller.size();i ++){
    
   if(cortesEnTaller.get(i) == corteaEliminar){

    cortesEnTaller.remove(i);
   }
  }
 }

 public void agregarCorte(corte corteaAgregar){

  cortesEnTaller.add(corteaAgregar);
 }
}
