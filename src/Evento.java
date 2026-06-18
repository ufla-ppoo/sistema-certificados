import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa um evento com nome, data/hora, carga horária e lista de participantes.
 */
public class Evento {
    private String nome;
    private LocalDateTime dataHora;
    private int cargaHoraria;
    private List<String> participantes;

    /**
     * Construtor da classe Evento.
     * @param nome O nome do evento.
     * @param dataHora A data e hora do evento.
     * @param cargaHoraria A carga horária do evento em horas.
     */
    public Evento(String nome, LocalDateTime dataHora, int cargaHoraria) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.cargaHoraria = cargaHoraria;
        this.participantes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void adicionarParticipante(String participante) {
        participantes.add(participante);
    }

    public List<String> getParticipantes() {
        return Collections.unmodifiableList(participantes);
    }
}
