package interfaz;

import javax.swing.*;

import modelo.Dato;
import modelo.Operacion;
import utilidades.Terminal;


public class Gui {

    private JPanel panel1;
    private JButton abrirTerminalButton;
    private JTextField txtPrecioSingleEntrada;
    private JTextField txtNumeroEntradas;
    private JTextField txtDiaSemana;
    private JTextField txtEstudiante;
    private JButton calcularPreciosButton;
    private JTextArea taResults;
    private JButton resetearCamposButton;

    Operacion operacion = new Operacion();
    Dato dato = new Dato();
    Terminal terminal = new Terminal();

    private String errores = "";

    public Gui() {
        calcularPreciosButton.addActionListener(_ -> {
            comprobarNuevoPrecioEntrada();
            comprobarCantidadEntradas();
            comprobarDiaSemana();
            comprobarEstudiante();
            hacerOperaciones();
        });
        resetearCamposButton.addActionListener(_ -> limpiarCampos());

        abrirTerminalButton.addActionListener(_ -> {
            terminal.ejcutarTerminal();
        });

    }

    private void hacerOperaciones() {
        if (validarCampos()) {
            operacion.aplicarDescuentos(dato.getDiaSemana(), dato.getEstudiante());
            double precioFinal = operacion.calcularPrecioFinal(dato.getNumeroEntradas());
            operacion.comboChecker(precioFinal);
            mostrarResumen();
            resetearParametros();
        } else {
            mostrarErrores();
            limpiarErrores();
        }
    }

    private void mostrarResumen() {
        taResults.setText(operacion.generarResumen(dato.getNumeroEntradas()));
    }

    private boolean validarCampos() {
        return (operacion.getprecioBase() > 0 && dato.getNumeroEntradas() > 0 && dato.getDiaSemana() != null && dato.getEstudiante() != null);
    }

    private void comprobarEstudiante() {
        String datosRecibidos = txtEstudiante.getText();
        if (datosRecibidos.equalsIgnoreCase("SI") || datosRecibidos.equalsIgnoreCase("NO")) {
            dato.setEstudiante(datosRecibidos.toUpperCase());
        } else {
            errores += "Debe indicar si es estudiante en el campo 'Estudiante'\n";
        }
    }

    private void comprobarDiaSemana() {
        String diaElegido = txtDiaSemana.getText().toUpperCase();
        if (dato.comprobarDiaSemana(diaElegido)) {
            dato.setDiaSemana(diaElegido);
        } else {
            errores += "Debe introducir un día de la semana válido en el campo 'Día de la semana'\n";
        }
    }

    private void comprobarCantidadEntradas() {
        try {
            dato.setNumeroEntradas(Integer.parseInt(txtNumeroEntradas.getText()));
            if (dato.getNumeroEntradas() <= 0) {
                errores += "Debe introducir un número mayor a 0 en el campo 'Número de entradas'\n";
            }
        } catch (NumberFormatException error) {
            errores += "Debe introducir un número entero en el campo 'Número de entradas'\n";
        }
    }

    public void cargarPrecioBase() {
        txtPrecioSingleEntrada.setText(String.valueOf(operacion.getprecioBase()));
    }

    private void comprobarNuevoPrecioEntrada() {
        try {
            double valorElegidoEntrada = Double.parseDouble(txtPrecioSingleEntrada.getText());
            if (valorElegidoEntrada <= 0) {
                errores += "Debe introducir un valor mayor a 0 en el campo 'Precio por entrada'\n";
            } else {
                operacion.setPrecioBase(valorElegidoEntrada);
            }
        } catch (NumberFormatException error) {
            errores += "Debe introducir un valor numérico en el campo 'Precio por entrada'\n";
        }

    }

    private void limpiarCampos() {
        resetearParametros();
        txtNumeroEntradas.setText("");
        txtDiaSemana.setText("");
        txtEstudiante.setText("");
        taResults.setText(errores);
    }

    private void resetearParametros() {
        dato.setNumeroEntradas(0);
        dato.setDiaSemana(null);
        dato.setEstudiante(null);
        operacion.resetearValores();
    }

    private void mostrarErrores() {
        taResults.setText(errores);
    }

    private void limpiarErrores() {
        errores = "";
    }

    public JPanel getPanel() {
        return panel1;
    }
}
