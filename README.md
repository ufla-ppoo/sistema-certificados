# Sistema de Certificados de Eventos

Este projeto possui um código-base de um sistema para emissão de certificados de eventos. 

Ele é usado como base para exercício sobre Padrões de Projetos em disciplinas da área
de Programação Orientada a Objetos, do Departamento de Computação Aplicada, do ICET-UFLA.

## Orientações Gerais

- Você deve fazer um passo de cada vez, testá-lo, fazer o commit e enviar suas alterações.
Somente depois disso é que você deve passar para o próximo passo.

- **ATENÇÃO**: **desligue o GitHub Copilot para fazer o exercício!**
  - Se você utilizá-lo você não estará realmente exercitando os conceitos aprendidos e
    não terá o domínio adequado para desenvolver as habilidades necessárias para se tornar
	um bom programador/desenvolvedor.
  - Sem contar ainda a questão do plágio.
  - Lembre-se que você pode (e deve) consultar os materiais da disciplina para fazer o exercício.

- Esse arquivo README pode ser melhor visualizado no VS Code (com formatação adequada) 
  abrindo-o no modo de visualização. Para isso, basta apertar Ctrl+Sfhit+V com ele aberto.

## Passo 0 - Contexto e Sistema Atual    

Suponha que você faça parte da equipe de desenvolvimento de uma empresa responsável pela emissão 
de certificados de participação em eventos.

Recentemente, a empresa contratou uma biblioteca de terceiros chamada **CertiTech**, responsável 
pela geração dos certificados em PDF. 
Essa biblioteca é distribuída apenas na forma de um arquivo `.jar`, ou seja, temos acesso apenas 
à sua documentação e às suas interfaces públicas, mas **não temos acesso ao código-fonte**.

A API disponibiliza as interfaces `ICertificado` e `IDadosCertificado`, além de implementações 
concretas capazes de gerar certificados básicos em PDF, conforme apresentado no Diagrama de Classes 
abaixo.

```mermaid
classDiagram

class IDadosCertificado {
    <<interface>>
    +UUID getCodigo()
    +String getParticipante()
    +String getEvento()
    +LocalDateTime getDataHora()
    +int getCargaHoraria()
}

class ICertificado {
    <<interface>>
    +PDDocument gerar()
    +IDadosCertificado getDados()
}

class DadosCertificado {    
}

class Certificado {
}

class RegistroCertificados {
    +adicionar(ICertificado)
    +processar()
}

IDadosCertificado <|.. DadosCertificado
ICertificado <|.. Certificado

Certificado o-- IDadosCertificado
RegistroCertificados o-- "0..n" ICertificado
```

A geração dos certificados, usando a API CertiTech, ocorre da seguinte forma:

1. Para cada participante é criado um objeto contendo os dados para o certificado.
2. Depois é criado um objeto que implementa `ICertificado`.
3. Os certificados são adicionados ao `RegistroCertificados`.
4. O método `processar()` é chamado.
5. O framework gera os arquivos PDF correspondentes para cada participante.

Obs.: A classe `PDDocument` é parte da biblioteca Apache PDFBox, que é utilizada internamente pela 
API CertiTech para manipulação de arquivos PDF. Ela representa um documento PDF e fornece métodos 
para criar, modificar e salvar arquivos PDF.

O sistema da empresa para a qual você trabalha, já utiliza a API CertiTech por meio da classe 
`EmissorCertificados`, que recebe um objeto que representa um Evento e gera os certificados dos 
participantes do mesmo.

Com o passar do tempo, novas necessidades surgiram e seu objetivo será evoluir o sistema de 
forma que novos comportamentos possam ser adicionados aos certificados sem alterar o código da API.

Neste passo, você deve executar o programa atual para testar seu funcionamento e estudar o código 
existente para entender como a biblioteca CertiTech é utilizada. Portanto, não há commit a ser feito.

- Teste o programa adicionando mais de um participante a algum evento e confira os arquivos PDF gerados.
- Lembre-se, entender o código existente é fundamental para a implementação dos próximos passos, 
  então dedique um tempo para isso.


# Passo 1 - Análise da Primeira Necessidade

A empresa na qual você trabalha recebeu a requisição de um cliente, para que os certificados
possam ter uma **nota rodapé contendo um código de validação**.
- O texto da nota de rodapé deve ser o seguinte: `Código de validação: NNNN"`, onde `NNNN` é o código 
de validação do certificado, que pode ser obtido por meio do método `getCodigo()` da interface 
`IDadosCertificado`.

Entretanto, nem todos os eventos devem possuir esse rodapé. Alguns eventos precisarão e outros não.

Considerando que:

- o comportamento deve ser adicionado ao processo de emissão de certificados já existentes;
- não podemos modificar as classes da API CertiTech;
- e a inclusão do rodapé deve ser opcional;

qual padrão de projeto estudado na disciplina pode ser utilizado para resolver esse problema?
Justifique sua resposta.

**Resposta:**

> Responda aqui.

Faça a modelagem para a aplicação do padrão de projeto no sistema atual, apresentando abaixo um 
diagrama de classes que deixe claro como o padrão será implementado.

- Por enquanto, não se preocupe com os detalhes de implementação de como fazer a alteração no
  PDF, usando a classe `PDDocument`.

```mermaid

```

# Passo 2 - Implementação da Nota de Rodapé

Agora você deve implementar a solução usando o padrão de projeto identificado no passo anterior.

Em uma situação real, seria responsabilidade sua e da sua equipe desenvolver toda a lógica de 
manipulação de PDF necessária para acrescentar o rodapé.
Entretanto, como o objetivo desta atividade é praticar padrões de projeto e não manipulação de PDFs, 
você pode usar o código fornecido abaixo para realizar essa tarefa.

```java
private void adicionarRodape(PDDocument documento, String texto) throws IOException {

    PDPage pagina = documento.getPage(0);

    try (PDPageContentStream content =
            new PDPageContentStream(documento, pagina,
                PDPageContentStream.AppendMode.APPEND, true, true)) {

        content.beginText();

        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 8);

        content.newLineAtOffset(20, 30);

        content.showText(texto);

        content.endText();
    }
}
```

Lembre-se que a inclusão do rodapé deve ser opcional e definida em tempo de execução.
Para isso, altere a classe `EmissorCertificados` de forma que o método `emitirCertificados` receba 
um parâmetro booleano indicando se os certificados devem ou não conter a nota de rodapé.

Antes de comitar sua solução, teste suas alterações e confira os certificados gerados para verificar 
se o rodapé foi adicionado corretamente.

# Passo 3 - Inclusão de Borda

Após a implementação do rodapé, surgiu uma nova solicitação. 
Alguns clientes desejam que os certificados sejam emitidos com uma borda decorativa.

Novamente:

- nem todos os certificados devem possuir essa borda;
- a escolha deve ser feita em tempo de execução;
- e não é permitido modificar o código da API CertiTech.

Além disso, o sistema deve ser flexível de forma que seja possível combinar a borda com o rodapé, 
ou seja, um certificado pode conter ambos, apenas um deles ou nenhum dos dois.

Implemente essa nova funcionalidade utilizando a mesma solução de projeto adotada anteriormente.
Para facilitar a implementação, você pode usar o código fornecido abaixo para adicionar a borda 
ao certificado.

```java
private void adicionarBorda(PDDocument documento) throws IOException {

    PDPage pagina = documento.getPage(0);

    float largura = pagina.getMediaBox().getWidth();
    float altura = pagina.getMediaBox().getHeight();

    float margem = 20;

    try (PDPageContentStream content =
            new PDPageContentStream(documento, pagina,
                PDPageContentStream.AppendMode.APPEND, true, true)) {

        content.setLineWidth(2);

        content.addRect(margem, margem, largura - 2 * margem, altura - 2 * margem);

        content.stroke();
    }
}
```

# Passo 4 - Reflexão sobre o Exercício

Após a implementação das duas primeiras novas funcionalidades, reflita sobre o exercício e responda:

a) Como a API CertiTech consegue gerar certificados com comportamentos adicionais, sem que 
seja necessário modificar o código da API?

> Responda aqui.

b) Se você não conhecesse o padrão de projeto utilizado, como teria implementado a solução? 
Quais seriam os problemas dessa implementação alternativa?

> Responda aqui.

# Passo 5 - Inclusão de Marca d'Água

A empresa recebeu uma nova demanda.
Alguns certificados deverão conter uma marca d'água indicando uma situação específica, por exemplo:

- APROVADO
- PALESTRANTE
- SIGILOSO

Diferentemente dos casos anteriores, agora não basta apenas ativar ou desativar a funcionalidade.
Será necessário que o usuário forneça um texto que será exibido na marca d'água (que deve ser opcional, 
ou seja, o usuário pode optar por não incluir a marca d'água).

Dica: implemente a funcionalidade de forma que o texto da marca d'água possa ser definido durante 
a criação do objeto responsável por esse comportamento.

Você pode usar o código fornecido abaixo para implementar a funcionalidade de marca d'água.

```java
private void adicionarMarcaDagua(PDDocument documento, String texto) throws IOException {

    PDPage pagina = documento.getPage(0);

    float largura = pagina.getMediaBox().getWidth();
    float altura = pagina.getMediaBox().getHeight();

    try (PDPageContentStream content =
            new PDPageContentStream(documento, pagina,
                PDPageContentStream.AppendMode.APPEND, true, true)) {

        content.beginText();

        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 48);

        content.setTextMatrix(Matrix.getRotateInstance(Math.toRadians(45), largura / 3, altura / 3));

        content.showText(texto);

        content.endText();
    }
}
```

# Passo 6 - Inclusão de Selo

Por fim, a empresa decidiu disponibilizar certificados contendo um selo visual indicando uma 
característica específica do certificado.

Alguns exemplos:

- OFICIAL
- PREMIUM

Implemente essa nova funcionalidade, e lembre-se que, ao final o sistema deve permitir combinar 
livremente os comportamentos desenvolvidos, sem modificar as classes da API CertiTech.

Por exemplo:

* certificado com rodapé;
* certificado com borda e rodapé;
* certificado com marca d'água e selo;
* certificado com borda, selo, marca d'água e rodapé;
* certificado básico sem nenhuma funcionalidade adicional.

Você pode usar o código fornecido abaixo para implementar a funcionalidade de selo.

```java
private void adicionarSelo(PDDocument documento, String texto) throws IOException {

    PDPage pagina = documento.getPage(0);

    float largura = pagina.getMediaBox().getWidth();
    float altura = pagina.getMediaBox().getHeight();

    float raio = 50;

    float centroX = largura - 90;
    float centroY = altura - 90;

    try (PDPageContentStream content =
            new PDPageContentStream(documento, pagina,
                PDPageContentStream.AppendMode.APPEND, true, true)) {

        // Desenha o círculo utilizando 4 curvas de Bézier
        float k = 0.552284749831f;

        content.moveTo( centroX, centroY + raio);

        content.curveTo(centroX + k * raio, centroY + raio, centroX + raio,
            centroY + k * raio, centroX + raio, centroY);

        content.curveTo(centroX + raio, centroY - k * raio, centroX + k * raio,
            centroY - raio, centroX, centroY - raio);

        content.curveTo(centroX - k * raio, centroY - raio, centroX - raio,
            centroY - k * raio, centroX - raio, centroY);

        content.curveTo(centroX - raio, centroY + k * raio, centroX - k * raio,
            centroY + raio, centroX, centroY + raio);

        content.setLineWidth(3);
        content.stroke();

        // Texto do selo
        content.beginText();

        content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 12);

        float larguraTexto = 
            new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD).getStringWidth(texto) / 1000f * 12;

        content.newLineAtOffset(centroX - larguraTexto / 2, centroY - 5);

        content.showText(texto);

        content.endText();
    }
}
```

