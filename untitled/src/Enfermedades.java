public class Enfermedades extends MedIA {
    private String codigo;
    private String descripcion;
    private String sintomas;

    // Constructor
    public Enfermedades(int id, String codigo, String descripcion, String sintomas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.sintomas = sintomas;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getSintomas() {
        return sintomas;
    }

    // Setters
    public void setCodigo(String codigo) {
        this.codigo = codigo;

    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;

    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;

    }

    // Implementación de métodos abstractos de la clase padre

    public String obtenerInformacion() {
        return "Enfermedad: " + descripcion + " (Código: " + codigo + ")";
    }

    public String toString() {
        return "Enfermedades{" +
                ", codigo='" + codigo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", sintomas='" + sintomas + '\'' +
                '}';
    }
}