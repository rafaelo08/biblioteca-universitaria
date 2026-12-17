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

Dados em memória. A troca de perfil simula o balcão sem senha. Pedidos são anotações. Confira em 8, processe em 6 ou 7 e dê baixa em 18. Informe datas em ordem cronológica. A aplicação não reconstrói o histórico para validar lançamentos retroativos. Diária de teste de R$ 1,00 em Biblioteca.java. ISBN, matrícula e patrimônio são chaves estáveis.

## Documentação
O relatório em docs inclui as duas vistas de classes, a sequência e a comunicação de UC02, UC03 e UC04 e a rastreabilidade. Classes.puml reúne as duas vistas. Os outros seis arquivos PlantUML são os cenários editáveis. Os registros Decisao01 a Decisao03 documentam a evolução do trabalho.

As interações internas foram documentadas com auxílio de IA após a implementação. A diária é uma hipótese de demonstração.

[Versão do TP2](https://github.com/rafaelo08/biblioteca-universitaria/tree/tp2-biblioteca)
