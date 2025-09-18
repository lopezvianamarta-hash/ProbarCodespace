public class hola {
    public static void main(String[] args) {
        System.out.println("Hola, Mundo!");
        String texto1 = "Primera variable";
        String texto2 = "Segunda variable";
        String texto3 = "Tercera variable";
        int suma = 0;
        for (int i = 0; i <= 10; i++) {
            suma += i;
            System.out.println("Suma hasta " + i + ": " + suma);
        }

        // Ejemplo de conexión a Oracle
        String url = "jdbc:oracle:thin:@//host:puerto/servicio"; // Cambia host, puerto y servicio
        String usuario = "usuario"; // Cambia por tu usuario
        String contrasena = "contrasena"; // Cambia por tu contraseña
        java.sql.Connection conexion = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            conexion = java.sql.DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("Conexión a Oracle exitosa!");
        } catch (Exception e) {
            System.out.println("Error al conectar a Oracle: " + e.getMessage());
        } finally {
            if (conexion != null) {
                try { conexion.close(); } catch (Exception ex) { /* Ignorar */ }
            }
        }
    }
}
