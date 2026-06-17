import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Interface de usuário para interagir com o sistema de eventos e emissão de certificados.
 */
public class InterfaceUsuario {
	private final Scanner scanner;
	private final EmissorCertificados emissor;
	private Evento eventoAtual;

	public InterfaceUsuario() {
		this.scanner = new Scanner(System.in);
		this.emissor = new EmissorCertificados();
	}

	public void iniciar() {
		boolean executando = true;

		while (executando) {
			exibirMenu();

			String opcao = scanner.nextLine().trim();

			switch (opcao) {
				case "1":
					criarEvento();
					pausar();
					break;
				case "2":
					adicionarParticipante();
					pausar();
					break;
				case "3":
					emitirCertificados();
					pausar();
					break;
				case "0":
					executando = false;
					System.out.println("Encerrando.");
					break;
				default:
					System.out.println("Opção inválida.");
					pausar();
					break;
			}
		}
	}

	private void exibirMenu() {
		System.out.println("\n=== Menu ===");
		System.out.println("1. Criar evento");
		System.out.println("2. Adicionar participante");
		System.out.println("3. Emitir certificados");
		System.out.println("0. Sair");
		System.out.print("Escolha uma opção: ");
	}

	private void criarEvento() {
		System.out.print("Nome do evento: ");
		String nome = scanner.nextLine().trim();

		System.out.print("Data e hora (yyyy-MM-dd HH:mm): ");
		String dataHoraTexto = scanner.nextLine().trim();

		System.out.print("Carga horária (em horas): ");
		String cargaHorariaTexto = scanner.nextLine().trim();

		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
			LocalDateTime dataHora = LocalDateTime.parse(dataHoraTexto, formatter);
			int cargaHoraria = Integer.parseInt(cargaHorariaTexto);

			eventoAtual = new Evento(nome, dataHora, cargaHoraria);
			System.out.println("Evento criado com sucesso.");
		} catch (DateTimeParseException e) {
			System.out.println("Data/hora inválida. Use o formato yyyy-MM-dd HH:mm.");
		} catch (NumberFormatException e) {
			System.out.println("Carga horária inválida.");
		}
	}

	private void adicionarParticipante() {
		if (eventoAtual == null) {
			System.out.println("Crie um evento antes de adicionar participantes.");
			return;
		}

		System.out.print("Nome do participante: ");
		String participante = scanner.nextLine().trim();

		if (participante.isEmpty()) {
			System.out.println("Nome do participante não pode ser vazio.");
			return;
		}

		eventoAtual.adicionarParticipante(participante);
		System.out.println("Participante adicionado com sucesso.");
	}

	private void emitirCertificados() {
		if (eventoAtual == null) {
			System.out.println("Crie um evento antes de emitir certificados.");
			return;
		}

		if (eventoAtual.getParticipantes().isEmpty()) {
			System.out.println("Adicione pelo menos um participante antes de emitir certificados.");
			return;
		}

		System.out.print("Pasta de destino: ");
		String pastaDestino = scanner.nextLine().trim();

		if (pastaDestino.isEmpty()) {
			System.out.println("Pasta de destino inválida.");
			return;
		}

		try {
			emissor.emitirCertificados(eventoAtual, pastaDestino);
			System.out.println("Certificados emitidos com sucesso.");
		} catch (Exception e) {
			System.out.println("Erro ao emitir certificados: " + e.getMessage());
		}
	}

	private void pausar() {
		System.out.print("\nPressione ENTER para continuar...");
		scanner.nextLine();
	}
}
