# Biblioteca universitária | PB | TP1
Rafaelo De Mello Rondon · Instituto Infnet · Java 21

## Estado do projeto

Em docs estão os requisitos, o diagrama UML e o escopo. Em src,
Main.java simula apenas o limite de empréstimos do RF05.

## Preparação no Windows

No terminal, confira java -version e javac -version. Ambos devem indicar 21.
No IntelliJ IDEA Community, abra a pasta PB e selecione o JDK 21 em
File > Project Structure > Project SDK. Marque src como Sources Root.
Execute Main. Para testar também pelo terminal, na pasta PB, use

    javac -encoding UTF-8 -d out src/Main.java
    java -cp out Main

## Revisão e testes

Minha primeira condição foi ativos <= 3. Na revisão com IA, a
comparação passou a ser ativos < 3 porque a contagem é anterior
à retirada. A IA ajudou a completar a sintaxe, as mensagens e a
verificação de valores negativos. Para repetir os testes, altere
o valor inicial de ativos e execute novamente.

| Ativos antes | Resultado esperado para o limite |
|---|---|
| 0 | Cabe mais um |
| 2 | Cabe mais um |
| 3 | Limite atingido |
| 4 | Não permitir nova retirada |
| -1 | Quantidade inválida |

## Entrega no Moodle

Publique docs, src e README.md no GitHub e confira o acesso do professor.
Inclua a URL em Rafaelo_Rondon_PB_TP1_GitHub.txt no ZIP final.
Envie o PDF, o link do repositório e o ZIP.
