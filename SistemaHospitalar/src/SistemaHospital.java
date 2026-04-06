import java.util.*;

public class SistemaHospital {
    private Queue<Integer> fila = new LinkedList<>();
    private List<Integer> historico = new ArrayList<>();
    private int contador = 1;

    public void gerarSenha() {
        fila.add(contador);
        System.out.println("Senha gerada: " + contador);
        contador++;
    }

    public void chamarProximo() {
        if (!fila.isEmpty()) {
            int senha = fila.poll();
            historico.add(senha);
            System.out.println("Chamando senha: " + senha);
        } else {
            System.out.println("Fila vazia.");
        }
    }

    public void mostrarFila() {
        System.out.println("Fila atual: " + fila);
    }

    public void mostrarHistorico() {
        System.out.println("Histórico: " + historico);
    }
}