package Implementacion;

import java.util.ArrayList;

public class sistemaDePagos {
   private ArrayList<corte> cortesEnSistema = new ArrayList<>();
   private ArrayList<taller> talleresDisponibles = new ArrayList<>();
   private ArrayList<Operacion> OperacionesEnSistema = new ArrayList<>();

   public sistemaDePagos(ArrayList<corte> cortesEntrantes, ArrayList<taller> talleres) {

      cortesEnSistema = cortesEntrantes;
      talleresDisponibles = talleres;
   }
////////////////////////////////////////////////////////////////////////////////////////

// Funciones que modifican el sistema
   public void agregarCorte(int cantidad, String descripcion, String estado, int numeroDeCorte, int precioUnitario) {

      corte corteAGuardar = new corte(cantidad, descripcion, estado, numeroDeCorte, precioUnitario);
      cortesEnSistema.add(corteAGuardar);
      Operacion Op = new Operacion(numeroDeCorte, "Sin Asignar", 0,cantidad, "AgregarCorte");
      OperacionesEnSistema.add(Op);
   }

   public void agregarTaller(String nombre, String tipoTaller) {

      taller taller = new taller(nombre, tipoTaller);
      talleresDisponibles.add(taller);
      Operacion Op = new Operacion(-1, nombre, 0,0, "AgregarTaller");
      OperacionesEnSistema.add(Op);
   }

   public void registrarFallas(String nombreTaller, int numeroDeCorte, int fallas) {

      taller tallerAModificar = buscarTaller(nombreTaller);
      tallerAModificar.registrarFallas(numeroDeCorte, fallas);
      Operacion Op = new Operacion(numeroDeCorte, nombreTaller, fallas,0, "RegistrarFallas");
      OperacionesEnSistema.add(Op);
   }

   public void asignarCorte(String nombreTaller, int numeroCorte) {

      corte corteaAsignar = buscarCorte(numeroCorte);

      taller tallerOrigen = buscarTaller(corteaAsignar.obtenerNombreTallerActual());
      if (tallerOrigen != null) {

         tallerOrigen.eliminarCorte(corteaAsignar);
      }

      taller talleraDestino = buscarTaller(nombreTaller);

      talleraDestino.agregarCorte(corteaAsignar);
      corteaAsignar.asignarTallerActual(nombreTaller);
   }

///////////////////////////////////////////////////////////////////////////////////////////////////

//Funciones que no modifican el Sistema
   public int obtenercantidadCortes() {

      return cortesEnSistema.size();
   }

   public String resumen() {

      String resumen = "";
      for (corte c : cortesEnSistema) {

         int numeroCorte = c.id();
         String descripcion = c.descripcion();
         String nombreTaller = c.obtenerNombreTallerActual();
         if (c.obtenerNombreTallerActual() == null) {

            nombreTaller = "SinAsignar";
         }
         int fallasPorCorte = c.fallas();
         int costo = c.obtenerCostoFabricacion();

         String resumenPorCorte = "" + numeroCorte + " " + descripcion + " " + nombreTaller + " " + fallasPorCorte
               + " " + costo +"\n";
         resumen += resumenPorCorte;

      }
      return resumen;
   }

   public String resumenPorTaller() {

      String resumenPorTaller = "";
      for (taller t : talleresDisponibles) {

         resumenPorTaller += t.resumen();
      }
      return resumenPorTaller;
   }

   private taller buscarTaller(String nombreTaller) {

      for (taller t : talleresDisponibles) {

         if (t.obtenerNombre() != null && t.obtenerNombre().equalsIgnoreCase(nombreTaller)) {

            return t;
         }
      }
      return null;
   }

   private corte buscarCorte(int numeroCorte) {

      for (corte c : cortesEnSistema) {

         if (c.id() == numeroCorte) {

            return c;
         }
      }
      return null;
   }

   public ArrayList<String> obtenerNombreTalleres(){

    ArrayList<String> nombreTalleres = new ArrayList<>();

    for (taller t: talleresDisponibles){

     nombreTalleres.add(t.obtenerNombre());
    }
    return nombreTalleres;
   }
}