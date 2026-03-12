package logica;

public class Procesos {

    public void calcularSueldoNuevo(Operario op) {
        double sueldo = op.getSueldo();
        int antiguedad = op.getAntiguedad();
        double porcentaje = 0;

        if (sueldo < 500 && antiguedad >= 10) {
            porcentaje = 0.20;
        } else if (sueldo < 500 && antiguedad < 10) {
            porcentaje = 0.05;
        } else {
            porcentaje = 0;
        }

        double montoAumento = sueldo * porcentaje;
        op.setAumento(montoAumento);
        op.setSueldoNuevo(sueldo + montoAumento);
    }
}