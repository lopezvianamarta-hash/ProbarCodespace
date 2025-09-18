package src.model;

public class Solicitante {
    private String identidad; // DNI, NIE, etc.
    private String nombre;
    private String apellidos;
    private String tipoVia; // Calle, Avenida, etc.
    private String nombreVia;
    private String numero;
    private String piso;
    private String puerta;
    private String escalera;
    private String codigoPostal;
    private String municipio;
    private String provincia;
    private String pais;

    private int edad;
    private String fechaNacimiento; // Formato: YYYY-MM-DD
    private String genero; // Identidad de género
    private String sexo;   // Sexo biológico

    public Solicitante(String identidad, String nombre, String apellidos, String tipoVia, String nombreVia, String numero, String piso, String puerta, String escalera, String codigoPostal, String municipio, String provincia, String pais, int edad, String fechaNacimiento, String genero, String sexo) {
        this.identidad = identidad;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.tipoVia = tipoVia;
        this.nombreVia = nombreVia;
        this.numero = numero;
        this.piso = piso;
        this.puerta = puerta;
        this.escalera = escalera;
        this.codigoPostal = codigoPostal;
        this.municipio = municipio;
        this.provincia = provincia;
        this.pais = pais;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.sexo = sexo;
    }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public String getIdentidad() { return identidad; }
    public void setIdentidad(String identidad) { this.identidad = identidad; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getTipoVia() { return tipoVia; }
    public void setTipoVia(String tipoVia) { this.tipoVia = tipoVia; }

    public String getNombreVia() { return nombreVia; }
    public void setNombreVia(String nombreVia) { this.nombreVia = nombreVia; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getPiso() { return piso; }
    public void setPiso(String piso) { this.piso = piso; }

    public String getPuerta() { return puerta; }
    public void setPuerta(String puerta) { this.puerta = puerta; }

    public String getEscalera() { return escalera; }
    public void setEscalera(String escalera) { this.escalera = escalera; }

    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }

    public String getMunicipio() { return municipio; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
}
