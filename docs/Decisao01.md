# Rafaelo De Mello Rondon • PB • TP2
## Decisão 01 — permissões
Escolha C. Usuario é abstrata e guarda o nome. Membro e Bibliotecario especializam Usuario. A operação podeConfirmarEmprestimo() é pública e abstrata em Usuario. Membro responde falso e Bibliotecario responde verdadeiro. A operação exigirPermissao() verifica o resultado antes de autorizar o próximo passo do UC02.

Este recorte trata apenas da autorização. O pedido do membro e o registro efetivo do empréstimo são etapas distintas. A autorização sozinha não garante que o cadastro seja válido ou que a cópia esteja disponível.

## Rastreabilidade parcial
- Usuario → src/Usuario.java — encapsula o nome e verifica a permissão.
- Membro → src/Membro.java — não confirma retiradas.
- Bibliotecario → src/Bibliotecario.java — pode confirmar retiradas.
- TestePermissoes é um teste externo ao domínio.

## Próxima revisão
No seu diagrama, indique como identificar os empréstimos ativos de um membro. Teste mentalmente o caso de três retiradas e uma devolução. Registre a decisão antes de alterar o código.
