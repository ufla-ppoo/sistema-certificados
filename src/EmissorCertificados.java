import br.certitech.ICertificado;
import br.certitech.Certificado;
import br.certitech.IDadosCertificado;
import br.certitech.DadosCertificado;
import br.certitech.RegistroCertificados;

/**
 * Classe responsável por emitir certificados para os participantes de um evento.
 */
public class EmissorCertificados {
    private RegistroCertificados registro;

    public EmissorCertificados() {
        this.registro = new RegistroCertificados();
    }

    public void emitirCertificados(Evento evento, String pastaDestino) throws Exception {
        for (String participante : evento.getParticipantes()) {
            IDadosCertificado dados =
                new DadosCertificado(
                        participante,
                        evento.getNome(),
                        evento.getDataHora(),
                        evento.getCargaHoraria());

            ICertificado certificado = new Certificado(dados);

            registro.adicionar(certificado);
        }

        registro.processar(pastaDestino);
    }
}
