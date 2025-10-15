public class Caballero extends PersonajeBase {
    private String tipoEspada;

    public Caballero(String rol, String nombre, int salud, int ataque, int proteccion, String tipoEspada){
        super(rol, salud, ataque, proteccion, nombre);
        this.tipoEspada = tipoEspada;
    }

    public void atacar(PersonajeBase objetivo){
        System.out.println(this.nombre + " ataca a --> " + objetivo.getNombre());
        objetivo.setAtaque(objetivo.getAtaque() - this.ataque);
    }

    @Override
    public String getMostrarInformacion(){
        return super.getMostrarInformacion() + "\nEspada: " + tipoEspada;
    }
}