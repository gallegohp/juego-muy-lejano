public class Arquero extends PersonajeBase {
    private String arco;
    private int poderArco;

    public Arquero(String rol, String nombre, int salud, int ataque, int proteccion, String arco, int poderArco){
        super(rol, salud, ataque, proteccion, nombre);
        this.arco = arco;
        this.poderArco = poderArco;
    }

    public void atacar(PersonajeBase objetivo){
        System.out.println(this.nombre + " ataca a --> " + objetivo.getNombre());
        objetivo.setAtaque(objetivo.getAtaque() - this.ataque);
    }

    public void potenciar(PersonajeBase objetivo){
        System.out.println(this.nombre + " potencio a --> " + objetivo.getNombre());
        objetivo.setProteccion(objetivo.getProteccion() + 10);
        objetivo.setAtaque(objetivo.getAtaque() + 10);
    }

    @Override
    public String getMostrarInformacion(){
        return super.getMostrarInformacion() + "\nArco: " + arco + "\nPoder arco: " + poderArco + " HP";
    }
}