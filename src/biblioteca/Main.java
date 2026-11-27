package biblioteca;

// Ponto de partida do programa. Ele so cria o Sistema e manda iniciar;
// toda a logica fica nas outras classes.
public class Main {

    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        sistema.iniciar();
    }
}
