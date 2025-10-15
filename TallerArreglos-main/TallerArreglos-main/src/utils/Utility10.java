package utils;

import javax.swing.*;

public class Utility10 {
    public static class Persona {
        public String cedula;
        public int sexo; // 1-Masculino, 2-Femenino
        public int sueldo;
        public boolean trabaja; // true-Si trabaja, false-No trabaja
        
        public Persona(String cedula, int sexo, int sueldo, boolean trabaja) {
            this.cedula = cedula;
            this.sexo = sexo;
            this.sueldo = sueldo;
            this.trabaja = trabaja;
        }
    }
    
    public static Persona[] leerDatosPersonas(int cantidad) {
        Persona[] personas = new Persona[cantidad];
        
        for (int i = 0; i < cantidad; i++) {
            JOptionPane.showMessageDialog(null, "Datos de la persona " + (i + 1));
            
            String cedula = JOptionPane.showInputDialog("Cédula:");
            if (cedula == null) System.exit(0);
            
            int sexo = leerOpcion("Seleccione el sexo:", new String[]{"Masculino", "Femenino"});
            if (sexo == -1) System.exit(0);
            
            int trabaja = leerOpcion("¿Trabaja actualmente?", new String[]{"Sí", "No"});
            if (trabaja == -1) System.exit(0);
            
            int sueldo = 0;
            if (trabaja == 0) { // Si trabaja
                try {
                    String sueldoStr = JOptionPane.showInputDialog("Ingrese el sueldo:");
                    if (sueldoStr == null) System.exit(0);
                    sueldo = Integer.parseInt(sueldoStr);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un sueldo válido.");
                    i--; // Repetir esta iteración
                    continue;
                }
            }
            
            personas[i] = new Persona(cedula, sexo + 1, sueldo, trabaja == 0);
        }
        
        return personas;
    }
    
    public static int leerOpcion(String mensaje, String[] opciones) {
        while (true) {
            StringBuilder sb = new StringBuilder(mensaje + "\n");
            for (int i = 0; i < opciones.length; i++) {
                sb.append(i + 1).append(". ").append(opciones[i]).append("\n");
            }
            
            try {
                String input = JOptionPane.showInputDialog(sb.toString());
                if (input == null) return -1;
                
                int opcion = Integer.parseInt(input);
                if (opcion >= 1 && opcion <= opciones.length) {
                    return opcion - 1; // Convertir a 0-based index
                }
                
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número entre 1 y " + opciones.length);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido.");
            }
        }
    }
    
    public static String generarInforme(Persona[] personas) {
        int totalPersonas = personas.length;
        int totalHombres = 0;
        int totalMujeres = 0;
        int hombresQueTrabajan = 0;
        int sumaSueldosHombres = 0;
        int mujeresQueTrabajan = 0;
        int sumaSueldosMujeres = 0;
        
        for (Persona p : personas) {
            if (p.sexo == 1) { // Hombre
                totalHombres++;
                if (p.trabaja) {
                    hombresQueTrabajan++;
                    sumaSueldosHombres += p.sueldo;
                }
            } else { // Mujer
                totalMujeres++;
                if (p.trabaja) {
                    mujeresQueTrabajan++;
                    sumaSueldosMujeres += p.sueldo;
                }
            }
        }
        
        double porcentajeHombres = (double) totalHombres / totalPersonas * 100;
        double porcentajeMujeres = (double) totalMujeres / totalPersonas * 100;
        
        double porcentajeHombresTrabajan = totalHombres > 0 ? 
            (double) hombresQueTrabajan / totalHombres * 100 : 0;
        double sueldoPromedioHombres = hombresQueTrabajan > 0 ? 
            (double) sumaSueldosHombres / hombresQueTrabajan : 0;
            
        double porcentajeMujeresTrabajan = totalMujeres > 0 ? 
            (double) mujeresQueTrabajan / totalMujeres * 100 : 0;
        double sueldoPromedioMujeres = mujeresQueTrabajan > 0 ? 
            (double) sumaSueldosMujeres / mujeresQueTrabajan : 0;
        
        return String.format(
            "=== ESTADÍSTICAS DE LA UNIVERSIDAD ===\n" +
            "Porcentaje de hombres: %.2f%%\n" +
            "Porcentaje de mujeres: %.2f%%\n\n" +
            "=== HOMBRES QUE TRABAJAN ===\n" +
            "Porcentaje: %.2f%%\n" +
            "Sueldo promedio: $%,.2f\n\n" +
            "=== MUJERES QUE TRABAJAN ===\n" +
            "Porcentaje: %.2f%%\n" +
            "Sueldo promedio: $%,.2f",
            porcentajeHombres,
            porcentajeMujeres,
            porcentajeHombresTrabajan,
            sueldoPromedioHombres,
            porcentajeMujeresTrabajan,
            sueldoPromedioMujeres
        );
    }
}
