import br.certitech.ICertificado;
import br.certitech.Certificado;
import br.certitech.IDadosCertificado;
import br.certitech.DadosCertificado;
import br.certitech.RegistroCertificados;

/**
 * Classe responsável por emitir certificados para os participantes de um evento.
 */
public class EmissorCertificados {
    // Objeto efetivamente usado para gerar os certificados.
    // Ele é parte da API CertiTech, e não temos acesso ao código-fonte de sua classe.
    private RegistroCertificados registro;

    /**
     * Construtor da classe EmissorCertificados.
     * Ele inicializa o objeto RegistroCertificados.
     */
    public EmissorCertificados() {
        this.registro = new RegistroCertificados();
    }

    /**
     * Emite os certificados para os participantes do evento e os salva na pasta de destino.
     * @param evento O evento para o qual os certificados serão emitidos.
     * @param pastaDestino O caminho da pasta onde os certificados serão salvos.
     * @throws Exception Caso ocorra algum erro durante a emissão dos certificados.
     */
    public void emitirCertificados(Evento evento, String pastaDestino) throws Exception {
        for (String participante : evento.getParticipantes()) {
            IDadosCertificado dados =
                new DadosCertificado(participante, evento.getNome(), evento.getDataHora(), evento.getCargaHoraria());

            ICertificado certificado = new Certificado(dados);

            registro.adicionar(certificado);
        }

        registro.processar(pastaDestino);
    }
}
