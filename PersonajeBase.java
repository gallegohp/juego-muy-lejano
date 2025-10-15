public class PersonajeBase {
    protected String rol;
    protected int salud;
    protected int ataque;
    protected int proteccion;
    protected String nombre;

    public PersonajeBase(String rol, int salud, int ataque, int proteccion, String nombre){
        this.rol = rol;
        this.salud = salud;
        this.ataque = ataque;
        this.proteccion = proteccion;
        this.nombre = nombre;
    }

    public String getRol(){
        return rol;
    }

    public void setRol(String rol){
        this.rol = rol;
    }

    public int getSalud(){
        return salud;
    }

    public void setSalud(int salud){
        this.salud = salud;
    }

    public int getAtaque(){
        return ataque;
    }

    public void setAtaque(int ataque){
        this.ataque = ataque;
    }

    public int getProteccion(){
        return proteccion;
    }

    public void setProteccion(int proteccion){
        this.proteccion = proteccion;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getMostrarInformacion(){
        return "-Informacion-\nRol: " + rol + "\nNombre: " + nombre + "\nSalud: " + salud + " HP\nAtaque: " + ataque + "\nProteccion: " + proteccion;
    }
}