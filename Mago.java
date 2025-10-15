public class Mago extends PersonajeBase {
    private String tipoBaston;
    private int poderCurativo;

    public Mago(String rol, String nombre, int salud, int ataque, int proteccion, String tipoBaston, int poderCurativo){
        super(rol, salud, ataque, proteccion, nombre);
        this.tipoBaston = tipoBaston;
        this.poderCurativo = poderCurativo;
    }

    public void curar(PersonajeBase objetivo){
        System.out.println(this.nombre + " curo a --> " + objetivo.getNombre());
        int nuevaVida = objetivo.getSalud() + poderCurativo;
        objetivo.setSalud(nuevaVida);
    }

    public void potenciar(PersonajeBase objetivo){
        System.out.println(this.nombre + " potencio a --> " + objetivo.getNombre());
        objetivo.setProteccion(objetivo.getProteccion() + 10);
        objetivo.setAtaque(objetivo.getAtaque() + 10);
    }

    public void devilitar(PersonajeBase objetivo){
        System.out.println(this.nombre + " devilito a --> " + objetivo.getNombre());
        objetivo.setSalud(0);
        objetivo.setProteccion(0);
        objetivo.setAtaque(0);
        objetivo.setRol("Muerto");
        System.out.println(objetivo.getNombre() + " se ha muerto");
    }

    @Override
    public String getMostrarInformacion(){
        return super.getMostrarInformacion() + "\nBaston: " + tipoBaston + "\nPoder curativo: " + poderCurativo + " HP";
    }
}