# Rafaelo De Mello Rondon | PB | TP2
## Biblioteca universitária • Java 21
Abra PB no IntelliJ, selecione o JDK 21 e marque src como Sources Root. Execute Main. No Windows com Java 21, também é possível abrir Iniciar.bat ou usar no cmd, dentro de PB:

    java -jar Rafaelo_Rondon_PB_TP2.jar

Para recompilar e testar no cmd:

    javac -encoding UTF-8 -d out src\*.java
    java -cp out TestePermissoes
    java -cp out TesteAcervo
    java -cp out TesteCirculacao
    java -cp out Main

Dados em memória. Use uma sessão nova para a defesa. A troca de perfil simula o balcão sem senha. Pedidos são anotações. Confira em 8, processe em 6 ou 7 e dê baixa em 18. Informe datas em ordem cronológica. A aplicação não reconstrói o histórico para validar lançamentos retroativos. Diária de teste de R$ 1,00 em Biblioteca.java. ISBN, matrícula e patrimônio são chaves estáveis.
## Roteiro para gravação com tela e webcam
- 0:00–0:35. Mostre o acervo com 1 e Enter. Explique por que cada cópia tem patrimônio próprio.
- 0:35–1:20. Use 6, A1, 001, 01/12/2026. Mostre o prazo de 15/12 e tente repetir com P1. Mostre a verificação de empréstimo aberto.
- 1:20–2:00. Use 2, P1, 3, 9780000000002, 02/12/2026. Mostre que a reserva está no título mesmo com outras cópias livres.
- 2:00–3:00. Use 2 e Enter para voltar. Use 7, 001, 18/12/2026, ADEQUADO. Mostre três dias de atraso. Use 10, 1 e depois 8 para conferir o pagamento.
- 3:00–4:30. Mostre Usuario e suas subclasses, a contagem em Biblioteca.emprestar e o cálculo em Emprestimo.devolver. Compare com seu modelo e explique uma decisão sua.

## Documentação
O relatório em docs inclui as duas vistas de classes, a sequência e a comunicação de UC02, UC03 e UC04 e a rastreabilidade. Classes.puml reúne as duas vistas. Os outros seis arquivos PlantUML são os cenários editáveis. Os registros Decisao01 a Decisao03 documentam a evolução do trabalho.

As interações internas foram documentadas com auxílio de IA após a implementação. Compare com seu modelo autoral antes de entregar. A diária é uma hipótese de demonstração. A gravação da defesa com webcam é individual.

[Versão do TP2](https://github.com/rafaelo08/biblioteca-universitaria/tree/tp2-biblioteca)
