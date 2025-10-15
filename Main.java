import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<PersonajeBase> personajes = new ArrayList<>();
        ArrayList<String> bastones = new ArrayList<>(Arrays.asList("Baston de Madera", "Baston de Cristal", "Baston de Acero"));
        ArrayList<String> espadas = new ArrayList<>(Arrays.asList("Espada de Madera", "Espada de Acero"));
        ArrayList<String> arcos = new ArrayList<>(Arrays.asList("Arco corto", "Arco largo"));

        boolean ejecutando = true;

        while (ejecutando) {
            System.out.println("\n1 Crear personaje\n2 Acciones de personaje\n3 Combate\n4 Salir");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("1 Mago\n2 Caballero\n3 Arquero");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Nombre:");
                    String nombre = scanner.nextLine();

                    if (tipo == 1) {
                        System.out.println("Tipo de baston\n1 Madera\n2 Cristal\n3 Acero");
                        int baston = scanner.nextInt() - 1;
                        scanner.nextLine();
                        personajes.add(new Mago("Mago", nombre, 100, 10, 10, bastones.get(baston), 25));
                    } else if (tipo == 2) {
                        System.out.println("Tipo de espada\n1 Madera\n2 Acero");
                        int espada = scanner.nextInt() - 1;
                        scanner.nextLine();
                        personajes.add(new Caballero("Caballero", nombre, 100, 10, 10, espadas.get(espada)));
                    } else if (tipo == 3) {
                        System.out.println("Tipo de arco\n1 Corto\n2 Largo");
                        int arco = scanner.nextInt() - 1;
                        scanner.nextLine();
                        personajes.add(new Arquero("Arquero", nombre, 100, 10, 10, arcos.get(arco), 30));
                    }
                    break;

                case 2:
                    if (personajes.size() == 0) {
                        System.out.println("No hay personajes creados");
                        break;
                    }

                    for (int i = 0; i < personajes.size(); i++) {
                        System.out.println((i + 1) + " " + personajes.get(i).getNombre() + " (" + personajes.get(i).getRol() + ")");
                    }

                    System.out.println("Selecciona personaje");
                    int index = scanner.nextInt() - 1;
                    scanner.nextLine();
                    PersonajeBase p = personajes.get(index);
                    System.out.println(p.getMostrarInformacion());

                    if (p instanceof Mago) {
                        System.out.println("1 Curar\n2 Devilitar\n3 Potenciar");
                        int acc = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("A quien");
                        int objetivo = scanner.nextInt() - 1;
                        scanner.nextLine();
                        PersonajeBase obj = personajes.get(objetivo);

                        if (acc == 1) ((Mago) p).curar(obj);
                        else if (acc == 2) ((Mago) p).devilitar(obj);
                        else if (acc == 3) ((Mago) p).potenciar(obj);
                    }

                    if (p instanceof Arquero) {
                        System.out.println("1 Atacar\n2 Potenciar");
                        int acc = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("A quien");
                        int objetivo = scanner.nextInt() - 1;
                        scanner.nextLine();
                        PersonajeBase obj = personajes.get(objetivo);

                        if (acc == 1) ((Arquero) p).atacar(obj);
                        else if (acc == 2) ((Arquero) p).potenciar(obj);
                    }

                                        if (p instanceof Caballero) {
                        System.out.println("1 Atacar");
                        int acc = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("A quien");
                        int objetivo = scanner.nextInt() - 1;
                        scanner.nextLine();
                        PersonajeBase obj = personajes.get(objetivo);

                        if (acc == 1) ((Caballero) p).atacar(obj);
                    }
                    break;

                case 3:
                    if (personajes.size() < 2) {
                        System.out.println("Necesitas al menos 2 personajes para combatir");
                        break;
                    }

                    System.out.println("Personajes disponibles:");
                    for (int i = 0; i < personajes.size(); i++) {
                        System.out.println((i + 1) + " " + personajes.get(i).getNombre() + " (" + personajes.get(i).getRol() + ")");
                    }

                    System.out.println("Selecciona el numero del personaje que ataca");
                    int atacanteIndex = scanner.nextInt() - 1;
                    scanner.nextLine();

                    System.out.println("Selecciona el numero del personaje que recibe el ataque");
                    int objetivoIndex = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (atacanteIndex == objetivoIndex) {
                        System.out.println("No puedes atacarte a ti mismo");
                        break;
                    }

                    PersonajeBase atacante = personajes.get(atacanteIndex);
                    PersonajeBase objetivo = personajes.get(objetivoIndex);

                    if (atacante instanceof Arquero) {
                        ((Arquero) atacante).atacar(objetivo);
                    } else if (atacante instanceof Caballero) {
                        ((Caballero) atacante).atacar(objetivo);
                    } else {
                        System.out.println("Este personaje no tiene ataque implementado");
                    }

                    System.out.println("Estado del objetivo despues del ataque:");
                    System.out.println(objetivo.getMostrarInformacion());
                    break;

                case 4:
                    ejecutando = false;
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }

        scanner.close();
    }
}