package Implementacion;

public class corte {

    private int cantidadPrendas;
    private int id;
    private String descripcion;
    private String estado;
    private String nombreTallerActual;
    private int fallas;
    private int precioUnitario;

    public corte(int cantidadPrendas, String descripcion, String estado, int id, int precioUnitario) {

        this.cantidadPrendas = cantidadPrendas;
        this.descripcion = descripcion;
        this.estado = estado;
        fallas = 0;
        this.id = id;
        this.precioUnitario = precioUnitario;
    }

    /////////////////////////////////////////////
    // Metodos que modifican la clase

    public void asignarTallerActual(String taller) {

        this.nombreTallerActual = taller;
    }

    public void registrarFallas(int fallas) {

        this.fallas += fallas;
    }

    /////////////////////////////////////////////////////////////////////
    // Metodos que no modifican la clase
    public String obtenerNombreTallerActual() {

        return nombreTallerActual;
    }
    
    public int obtenerCostoFabricacion(){

     int prendasSinFallas = (cantidadPrendas - fallas);
     return prendasSinFallas*precioUnitario;
    }

    public int id() {

        return id;
    }

    public String descripcion() {

        return descripcion;
    }

    public int fallas() {

        return fallas;
    }
    public int obtenerPrecioU(){

     return precioUnitario;
    }
    public int obtenerCantPrendas(){

     return cantidadPrendas;
    }
}
