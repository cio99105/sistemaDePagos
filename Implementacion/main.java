package Implementacion;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class main {
 public static void main(String [] args){

  Scanner scn_c = new Scanner(System.in);
  ArrayList<corte> cortesEntrantes = new ArrayList<>();
  ArrayList<taller> talleresEntrantes = new ArrayList<>();


  System.out.println("Ingrese numero de cortes a registrar");
  int var = scn_c.nextInt();

  int i = 0;
  while(var != 0){
  i +=1;

   System.out.println("corte Nro"+i);
   corte conrteEntrante = armarCorte(scn_c,i);
   cortesEntrantes.add(conrteEntrante);
   var -= 1;
  }
  System.out.println("Ingrese numero de talleres a registrar");
  var = scn_c.nextInt();
  scn_c.nextLine();

  while(var != 0){

   taller conrteEntrante = armarTaller(scn_c);
   talleresEntrantes.add(conrteEntrante);
   var -= 1;
  }

  sistemaDePagos sistem = new sistemaDePagos(cortesEntrantes, talleresEntrantes);
  int op = 0;
  while (op != 8){

   op = menu(scn_c);
   switch(op){
    case 1:
        interfazAgregarCorte(scn_c,sistem);
        System.out.println("Realizado");
        break;
    case 2:
        interfazAgregarTaller(scn_c,sistem);
        System.out.println("Realizado");
        break;
    case 3:
        interfazRegistrarFallas(scn_c, sistem);
        System.out.println("Realizado");
        break;
    case 4:
        interfazAsignarCorte(scn_c,sistem);
        System.out.println("Realizado");
        break;
    case 5:
        String resumen = sistem.resumen();
        System.out.println(resumen);
        break;
    case 6:
        String resumenPorTaller = sistem.resumenPorTaller();
        System.out.println(resumenPorTaller);
        break;
    default:
        System.out.println("Saliendo");
        op = 8;
        break;
   }
  }


 }

 private static corte armarCorte(Scanner scn_c, int id){

  System.out.println("Ingrese la cantidad de prendas que tiene el corte");
  int cantPrendas = scn_c.nextInt();
  System.out.println("Ingrese el precio unitario del corte");
  int precioU = scn_c.nextInt();
  System.out.println("Ingrese una breve descripción del corte");
  scn_c.nextLine();
  String descripcion = scn_c.nextLine();
  corte nuevCorte = new corte(cantPrendas, descripcion,"",id,precioU);

  return nuevCorte;
 }

  private static taller armarTaller(Scanner scn_c){

  System.out.println("Ingrese el nombre del taller");
  String nombreTaller = scn_c.nextLine();
  System.out.println("Ingrese el tipo de taller");
  String tipoDeTaller = scn_c.nextLine();
  taller nuevTaller = new taller(nombreTaller, tipoDeTaller);

  return nuevTaller;
 }

 private static int menu(Scanner scn_c){

  System.out.println("----------------------------");
  System.out.println("-1.- agregar Corte         -");
  System.out.println("-2.- agregar Taller        -");
  System.out.println("-3.- registrarFallas       -");
  System.out.println("-4.- asignarCorte          -");
  System.out.println("-5.- resumen               -");
  System.out.println("-6.- resumenPorTaller      -");
  System.out.println("-7.- salir                 -");
  System.out.println("----------------------------");

  int op = scn_c.nextInt();
  scn_c.nextLine();
  return op;
 }
 private static void interfazAgregarCorte(Scanner scn_c, sistemaDePagos sistem){

  System.out.println("Ingrese la cantidad de prendas que tiene el corte");
  int cantPrendas = scn_c.nextInt();
  System.out.println("Ingrese el precio unitario del corte");
  int precioU = scn_c.nextInt();
  System.out.println("Ingrese una breve descripción del corte");
  scn_c.nextLine();
  String descripcion = scn_c.nextLine();

  sistem.agregarCorte(cantPrendas, descripcion,"",sistem.obtenercantidadCortes()+1,precioU);
 }
 private static void interfazAgregarTaller(Scanner scn_c, sistemaDePagos sistem){

  System.out.println("Ingrese el nombre del taller");
  String nombreTaller = scn_c.nextLine();
  System.out.println("Ingrese el tipo de taller");
  String tipoDeTaller = scn_c.nextLine();
  sistem.agregarTaller(nombreTaller, tipoDeTaller);
 }
 private static void interfazRegistrarFallas(Scanner scn_c, sistemaDePagos sistem){
  System.out.println("Ingrese el nombre del taller");
  String nombreTaller = scn_c.nextLine();
  System.out.println("Ingrese el numero de corte");
  int numeroDeCorte = scn_c.nextInt();
  System.out.println("Ingrese la cantidad de fallas encontradas");
  int fallas = scn_c.nextInt();
  scn_c.nextLine();
    sistem.registrarFallas(nombreTaller, numeroDeCorte, fallas);
 }
 private static void interfazAsignarCorte(Scanner scn_c, sistemaDePagos sistem){

  System.out.println("Ingrese el nombre del taller");
  String nombreTaller = scn_c.nextLine();
  System.out.println("Ingrese el numero de corte");
  int numeroDeCorte = scn_c.nextInt();
  scn_c.nextLine();
  sistem.asignarCorte(nombreTaller, numeroDeCorte);
 }
}

