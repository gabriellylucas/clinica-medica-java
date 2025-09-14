import java.util.LinkedList;
import java.util.Queue;

public class FilaDeAtendimento {

    private Queue<Paciente> fila = new LinkedList<>();

    public void adicionarPaciente(Paciente p) {
        fila.add(p);
        System.out.println("Paciente adicionado à fila: " + p.getNome());
    }

    public Paciente atenderPaciente() {
        if (!fila.isEmpty()) {
            return fila.poll();
        }
        return null;
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void mostrarFila() {
        if (fila.isEmpty()) {
            System.out.println("Nenhum paciente na fila de atendimento.");
        } else {
            System.out.println("=== Fila de Atendimento ===");
            for (Paciente p : fila) {
                System.out.println(p.exibirInfo());
            }
        }
    }
}
