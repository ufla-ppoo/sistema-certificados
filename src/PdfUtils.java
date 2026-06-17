import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.util.Matrix;

import java.io.IOException;

/**
 * Utilitário para manipulação de documentos PDF, incluindo adição de marca d'água, rodapés, bordas e selos.
 */
public final class PdfUtils {

    /**
     * Adiciona uma marca d'água ao documento PDF.
     * @param documento PDF ao qual a marca d'água será adicionada
     * @param texto Texto da marca d'água
     * @throws IOException se ocorrer um erro ao manipular o PDF
     */
    public static void adicionarMarcaDagua(PDDocument documento, String texto) throws IOException {

        PDPage pagina = documento.getPage(0);

        float largura = pagina.getMediaBox().getWidth();
        float altura = pagina.getMediaBox().getHeight();

        try (PDPageContentStream content =
                     new PDPageContentStream(
                             documento,
                             pagina,
                             PDPageContentStream.AppendMode.APPEND,
                             true,
                             true)) {

            content.beginText();

            content.setFont(
                    new PDType1Font(
                            Standard14Fonts.FontName.HELVETICA_BOLD),
                    48);

            content.setTextMatrix(
                    Matrix.getRotateInstance(
                            Math.toRadians(45),
                            largura / 3,
                            altura / 3));

            content.showText(texto);

            content.endText();
        }
    }

    /**
     * Adiciona um rodapé ao documento PDF.
     * @param documento PDF ao qual o rodapé será adicionado
     * @param texto Texto do rodapé
     * @throws IOException se ocorrer um erro ao manipular o PDF
     */
    public static void adicionarRodape(PDDocument documento, String texto) throws IOException {

        PDPage pagina = documento.getPage(0);

        try (PDPageContentStream content =
                     new PDPageContentStream(
                             documento,
                             pagina,
                             PDPageContentStream.AppendMode.APPEND,
                             true,
                             true)) {

            content.beginText();

            content.setFont(
                    new PDType1Font(
                            Standard14Fonts.FontName.HELVETICA),
                    8);

            content.newLineAtOffset(20, 30);

            content.showText(texto);

            content.endText();
        }
    }

    /**
     * Adiciona uma borda ao redor do conteúdo do documento PDF.
     * @param documento PDF ao qual a borda será adicionada
     * @throws IOException se ocorrer um erro ao manipular o PDF
     */
    public static void adicionarBorda(PDDocument documento) throws IOException {

        PDPage pagina = documento.getPage(0);

        float largura = pagina.getMediaBox().getWidth();
        float altura = pagina.getMediaBox().getHeight();

        float margem = 20;

        try (PDPageContentStream content =
                     new PDPageContentStream(
                             documento,
                             pagina,
                             PDPageContentStream.AppendMode.APPEND,
                             true,
                             true)) {

            content.setLineWidth(2);

            content.addRect(
                    margem,
                    margem,
                    largura - 2 * margem,
                    altura - 2 * margem);

            content.stroke();
        }
    }

    /**
     * Adiciona um selo ao documento PDF.
     * @param documento PDF ao qual o selo será adicionado
     * @param texto Texto do selo
     * @throws IOException se ocorrer um erro ao manipular o PDF
     */
    public static void adicionarSelo(PDDocument documento, String texto) throws IOException {

        PDPage pagina = documento.getPage(0);

        float largura = pagina.getMediaBox().getWidth();
        float altura = pagina.getMediaBox().getHeight();

        float raio = 50;

        float centroX = largura - 90;
        float centroY = altura - 90;

        try (PDPageContentStream content =
                    new PDPageContentStream(
                            documento,
                            pagina,
                            PDPageContentStream.AppendMode.APPEND,
                            true,
                            true)) {

            // Desenha o círculo utilizando 4 curvas de Bézier
            float k = 0.552284749831f;

            content.moveTo(
                    centroX,
                    centroY + raio);

            content.curveTo(
                    centroX + k * raio,
                    centroY + raio,
                    centroX + raio,
                    centroY + k * raio,
                    centroX + raio,
                    centroY);

            content.curveTo(
                    centroX + raio,
                    centroY - k * raio,
                    centroX + k * raio,
                    centroY - raio,
                    centroX,
                    centroY - raio);

            content.curveTo(
                    centroX - k * raio,
                    centroY - raio,
                    centroX - raio,
                    centroY - k * raio,
                    centroX - raio,
                    centroY);

            content.curveTo(
                    centroX - raio,
                    centroY + k * raio,
                    centroX - k * raio,
                    centroY + raio,
                    centroX,
                    centroY + raio);

            content.setLineWidth(3);
            content.stroke();

            // Texto do selo
            content.beginText();

            content.setFont(
                    new PDType1Font(
                            Standard14Fonts.FontName.HELVETICA_BOLD),
                    12);

            float larguraTexto =
                    new PDType1Font(
                            Standard14Fonts.FontName.HELVETICA_BOLD)
                            .getStringWidth(texto)
                            / 1000f
                            * 12;

            content.newLineAtOffset(
                    centroX - larguraTexto / 2,
                    centroY - 5);

            content.showText(texto);

            content.endText();
        }
    }
}