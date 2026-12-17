package Implementacion;

import java.util.ArrayList;

public class sistemaDePagos{
    private ArrayList<corte> cortesEnSistema = new ArrayList<>();
    private ArrayList<taller> talleresDisponibles = new ArrayList<>();   

 public sistemaDePagos(ArrayList<corte> cortesEntrantes, ArrayList<taller> talleres){

  cortesEnSistema = cortesEntrantes;
  talleresDisponibles = talleres;
 }
 public int obtenercantidadCortes(){

  return cortesEnSistema.size();
 }
 public void agregarCorte(int cantidad, String descripcion, String estado,int id){

  corte corteAGuardar = new corte(cantidad, descripcion, estado, id);
  cortesEnSistema.add(corteAGuardar);
 }
 public void agregarTaller(String nombre,String tipoTaller){

  taller taller = new taller(nombre,tipoTaller);
  talleresDisponibles.add(taller);
 }

 public void registrarFallas(String nombreTaller,int numeroCorte, int fallas){

    taller tallerAModificar = buscarTaller(nombreTaller);
    tallerAModificar.registrarFallas(numeroCorte,fallas);
 }
 public void asignarCorte(String nombreTaller, int numeroCorte){

    corte  corteaAsignar = buscarCorte(numeroCorte);

    taller tallerOrigen = buscarTaller(corteaAsignar.obtenerNombreTallerActual());
    if(tallerOrigen != null){

        tallerOrigen.eliminarCorte(corteaAsignar);
    }
    
    taller talleraDestino = buscarTaller(nombreTaller);
    

   talleraDestino.agregarCorte(corteaAsignar);
   corteaAsignar.asignarTallerActual(nombreTaller);
 }
 public String resumen(){

   String resumen = "";
  for (corte c : cortesEnSistema) {
   
   int numeroCorte = c.id();
   String descripcion = c.descripcion();
   String nombreTaller = c.obtenerNombreTallerActual();
   if(c.obtenerNombreTallerActual() == null){

    nombreTaller = "SinAsignar";  
   }
   int fallasPorCorte = c.fallas();

   String resumenPorCorte = ""+numeroCorte+" "+descripcion+" "+nombreTaller+" "+fallasPorCorte+"\n";
   resumen += resumenPorCorte;

  }
  return resumen;
 }
 public void totalPorUbicacion(){

    
 }
 private taller buscarTaller(String nombreTaller){

  for (taller t : talleresDisponibles) {
    
   if(t.obtenerNombre() != null && t.obtenerNombre().equalsIgnoreCase(nombreTaller)){

    return t;
   }
  }
  return null;
 }

 private corte buscarCorte(int numeroCorte){

  for (corte c : cortesEnSistema){
    
   if(c.id() == numeroCorte){

    return c;
   }
  }
  return null;
 }
}