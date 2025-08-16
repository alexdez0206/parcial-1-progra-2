public class Pacientes extends MedIA {
    private String dpi;
    private String nombre;
    private String direccion;
    private String telefono;
    private String correo;

    // Constructor
    public Pacientes(int id, String dpi, String nombre, String direccion, String telefono, String correo) {
        this.dpi = dpi;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Getters
    public String getDpi() {
        return dpi;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    // Setters
    public void setDpi(String dpi) {
        this.dpi = dpi;

    }

    public void setNombre(String nombre) {
        this.nombre = nombre;

    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;

    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;

    }

    public void setCorreo(String correo) {
        this.correo = correo;

    }

    // Implementación de métodos abstractos de la clase padre

    public String obtenerInformacion() {
        return "Paciente: " + nombre + " (DPI: " + dpi + ")";
    }

    public void validarDatos() {
        if (dpi == null || dpi.isEmpty()) {
            throw new IllegalArgumentException("El DPI no puede estar vacío");
        }
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        // Más validaciones según sea necesario
    }

    // Método toString
    @Override
    public String toString() {
        return "Pacientes{" +
                ", dpi='" + dpi + '\'' +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                '}';
    }
}