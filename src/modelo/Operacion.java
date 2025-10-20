package modelo;

public class Operacion {
    private double precioBase = 8;
    private double cantidadDescuentoTotalAplicado = 0;
    private int porcentajeDescuentoTotalAplicado = 0;
    private boolean descuentoAnterior;
    private String palomitasGratis;

    public double getprecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public void aplicarDescuentos(String dia, String estudiante) {
        aplicarDescuentoDia(dia);
        aplicarDescuentoEstudiante(estudiante);
    }

    private void aplicarDescuentoDia(String dia) {
        if (dia.equals("MIERCOLES")) {
            System.out.println(dia);
            double descuentoEspectador = 0.5;
            cantidadDescuentoTotalAplicado = precioBase * descuentoEspectador;
            porcentajeDescuentoTotalAplicado = (int) (descuentoEspectador * 100);
            precioBase -= cantidadDescuentoTotalAplicado;
            descuentoAnterior = true;
        }
    }

    private void aplicarDescuentoEstudiante(String estudiante) {
        if (estudiante.equals("SI")) {
            double descuentoEstudiante = 0.2;
            double cantidadActualDescuento = precioBase * descuentoEstudiante;
            cantidadDescuentoTotalAplicado += cantidadActualDescuento;
            precioBase -= cantidadActualDescuento;
            if (descuentoAnterior) {
                int porcentajeActualDescuento = (int) (porcentajeDescuentoTotalAplicado * descuentoEstudiante);
                porcentajeDescuentoTotalAplicado += porcentajeActualDescuento;
            } else {
                porcentajeDescuentoTotalAplicado = (int) (descuentoEstudiante * 100);
            }
        }
    }

    public double calcularPrecioFinal(int numeroEntradas) {
        return precioBase * numeroEntradas;
    }

    private double calcularDescuentoTotal(int numeroEntradas) {
        return cantidadDescuentoTotalAplicado * numeroEntradas;
    }

    public void comboChecker(double importeFinal) {
        if (importeFinal >= 30) {
            palomitasGratis = "Si";
        } else {
            palomitasGratis = "NO";
        }
    }

    public String generarResumen(int entradas) {
        return String.format("Total a pagar: %.2f€%n", calcularPrecioFinal(entradas)) +
                "Porcentaje de descuento total aplicado: " + porcentajeDescuentoTotalAplicado + "%\n" +
                String.format("Cantidad total de los descuentos: %.2f€%n", calcularDescuentoTotal(entradas)) +
                "Combo de palomitas gratis incluido: " + palomitasGratis;
    }

    public void resetearValores() {
        porcentajeDescuentoTotalAplicado = 0;
        cantidadDescuentoTotalAplicado = 0;
        descuentoAnterior = false;
        palomitasGratis = null;
    }
}
