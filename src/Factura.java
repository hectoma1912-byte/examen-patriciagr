/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author patriciagr
 */
public class Factura {
    private String numeroFactura;
    private String fecha;
    private double baseImponible;
    private double totalConIVA;
    
    public Factura(String numero, String fecha, double importe) {
    this.numeroFactura = numero;
    this.fecha = fecha;
    if (importe < 0) {
        System.out.println("ADVERTENCIA: Importe negativo, se establece a 0");
        this.baseImponible = 0;
    } else {
        this.baseImponible = importe;
    }
    this.totalConIVA = this.baseImponible * IVA;
}
    private static final double IVA = 1.21;
    
    public void mostrarFactura() {
        System.out.println("Factura Nº: " + getNumeroFactura());
        System.out.println("Fecha: " + getFecha());
        System.out.println("Base Imponible: " + getBaseImponible() + " €");
        System.out.println("Total con IVA: " + getTotalConIVA() + " €");
    }
    
    public void actualizarBase(double nuevoImporte, String nuevaFecha) {
        setBaseImponible(nuevoImporte);
        setTotalConIVA(getBaseImponible() * 1.21);
        setFecha(nuevaFecha);
    }
    
    public double getIVA() {
        return getTotalConIVA() - getBaseImponible();
    }
    
    public void marcarPagada() {
        System.out.println("Factura " + getNumeroFactura() + " marcada como PAGADA");
        // Este método podría hacer más cosas en el futuro
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getBaseImponible() {
        return baseImponible;
    }

    public void setBaseImponible(double baseImponible) {
        this.baseImponible = baseImponible;
    }

    public double getTotalConIVA() {
        return totalConIVA;
    }

    public void setTotalConIVA(double totalConIVA) {
        this.totalConIVA = totalConIVA;
    }
}
