# Rafaelo De Mello Rondon | PB | TP2
## Decisão 02 — Livro e Exemplar
UC01 e UC05. A opção B permite identificar qual cópia voltou ou precisa de reparo. Cada exemplar pertence a um livro. Assumi que um título pode ser registrado antes de receber cópias. A quantidade é o tamanho da lista. Para o teste, o patrimônio é único dentro do livro. A validação entre títulos fica para o cadastro central.
A conservação não indica se existe empréstimo em aberto. O teste considera somente a condição física.

Alteração prevista antes do código — separar podeGerenciarAcervo() da autorização de empréstimo. Membro nega e Bibliotecario permite. As novas cópias começam adequadas por padrão.

Classes.puml reúne o modelo. Tipo é interno a Membro. TesteAcervo verifica o vínculo, a proteção da lista, o acesso e a conservação individual.
