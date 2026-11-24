## Documentação da API REST – Famify

## 1. Visão geral

A API REST do Famify é responsável por estabelecer a comunicação entre a interface da aplicação e o backend, disponibilizando operações para gerenciamento dos dados e execução das funcionalidades do sistema.

Por meio dos endpoints, o cliente pode realizar requisições relacionadas ao cadastro de usuários, consulta de jogos, gerenciamento de bibliotecas, manutenção de listas de desejos e obtenção de recomendações de compatibilidade.

A API utiliza os métodos HTTP GET, POST e DELETE para identificar o tipo de operação solicitada.

## 2. Endpoints disponíveis

## 2.1 Usuários

O recurso de usuários disponibiliza operações para consultar os cadastros existentes e registrar novos participantes no sistema.

## Consultar usuários

- Método: GET

- Endpoint: /usuarios

- Descrição: retorna a relação de usuários cadastrados no Famify.

- Autenticação: necessária, conforme configuração de segurança do backend.

## Cadastrar usuário

- Método: POST

- Endpoint: /usuarios

- Descrição: realiza o cadastro de um novo usuário. Durante esse processo, o

sistema utiliza o Steam ID informado para consultar os jogos associados à conta Steam e registrar as informações correspondentes.

## Exemplo de requisição:

```
None
{
"nome": "Teste",
"senha": "123",
"steamId": "STEAM_ID_DO_USUARIO",
"email": "teste@email.com"
```


Os valores apresentados são ilustrativos e devem ser substituídos pelos dados correspondentes ao usuário que será cadastrado.

## 2.2 Jogos

O recurso de jogos permite consultar os títulos registrados no sistema e realizar a remoção de um jogo específico.

## Consultar jogos

- Método: GET

- Endpoint: /jogos

Descrição: retorna a relação de jogos cadastrados no banco de dados do Famify.

## Remover jogo

- Método: DELETE

- Endpoint: /jogos/{jogoId}

- Parâmetro: jogoId — identificador do jogo que será removido.

- Descrição: solicita a remoção do jogo correspondente ao identificador informado.

- Permissão: operação restrita a usuários com perfil de administrador.

## 2.3 Bibliotecas

As bibliotecas armazenam os jogos associados às contas dos usuários. O Famify disponibiliza operações para consultar os títulos registrados e realizar a importação manual dos jogos por meio da integração com a Steam.

## Consultar biblioteca

- Método: GET

- Endpoint: /bibliotecas/{usuarioId}

- Parâmetro: usuarioId — identificador do usuário cuja biblioteca será consultada.

- Descrição: retorna os jogos presentes na biblioteca vinculada ao usuário informado.

## Importar biblioteca

- Método: POST

- Endpoint: /bibliotecas/importar/{usuarioId}

- Parâmetro: usuarioId — identificador do usuário cuja biblioteca será importada.

- vinculada ao usuário. Descrição: realiza a importação manual dos jogos associados à conta Steam

## 2.4 Listas de desejos


As listas de desejos permitem que cada usuário registre os jogos que gostaria de possuir ou jogar. O sistema disponibiliza operações para adicionar e remover títulos dessas listas.

## Adicionar jogo à lista de desejos

- Método: POST

- Endpoint: /listas-de-desejos/{usuarioId}/jogos/{jogoId}

- Parâmetros:

- usuarioId — identificador do usuário responsável pela lista.

- jogoId — identificador do jogo que será adicionado.

- Descrição: adiciona o jogo informado à lista de desejos do usuário correspondente.

## Remover jogo da lista de desejos

- Método: DELETE

- Endpoint: /listas-de-desejos/{usuarioId}/jogos/{jogoId}

- Parâmetros:

- usuarioId — identificador do usuário responsável pela lista.

- jogoId — identificador do jogo que será removido.

- Descrição: remove o jogo informado da lista de desejos do usuário.

As operações relacionadas às listas de desejos devem respeitar as regras de negócio do sistema, como a prevenção de jogos duplicados e a restrição à inclusão de títulos que já estejam presentes na biblioteca do próprio usuário.

## 2.5 Recomendações de compatibilidade

O recurso de recomendações permite identificar usuários que possuem jogos presentes na lista de desejos de determinado participante.

## Consultar recomendações

- Método: GET

- Endpoint: /usuarios/{usuarioId}/recomendacoes

- recomendações. Parâmetro: usuarioId — identificador do usuário para o qual serão calculadas as

- registrados na lista de desejos do usuário e os títulos encontrados nas bibliotecas dos demais participantes. Descrição: retorna recomendações de compatibilidade considerando os jogos

Os resultados são organizados de acordo com o percentual de compatibilidade identificado, apresentando primeiro os usuários que possuem maior correspondência com os interesses do participante consultado.

## 3. Parâmetros e dados de entrada


Os endpoints do Famify utilizam parâmetros de caminho (path parameters) para identificar os recursos envolvidos nas operações.

Os parâmetros são representados entre chaves nas rotas, como:

- {usuarioId} — identifica o usuário envolvido na operação.

- {jogoId} — identifica o jogo envolvido na operação.

Nas operações de cadastro, os dados são enviados no corpo da requisição (request body), utilizando o formato JSON.

## 4. Autenticação e autorização

O backend possui configuração de segurança implementada com Spring Security. No código analisado, a aplicação utiliza autenticação HTTP Basic e gerenciamento de sessão sem estado (stateless).

A configuração estabelece a necessidade de autenticação para acessar os endpoints da aplicação. Além disso, a operação de exclusão de jogos, realizada pelo método DELETE no endpoint /jogos/{jogoId}, está restrita a usuários com perfil de administrador.

Também foi identificada a utilização do BCrypt como mecanismo de codificação de senhas. A validação completa do fluxo de autenticação entre o frontend e o backend depende de

confirmação adicional pela equipe de desenvolvimento.

## 5. Códigos de resposta HTTP

A API utiliza códigos de status HTTP para indicar o resultado do processamento das requisições. Com base nos registros de respostas disponíveis na coleção de testes do Postman, foram identificados os seguintes códigos:

| Códig |   |
| --- | --- |
| Descrição | Significado |
| o |   |
| 200 OK | A requisição foi processada com sucesso. |
| 400 Bad Request A requisição apresenta dados inválidos ou malformados. |   |
| 401 Unauthorized A requisição foi realizada sem autenticação válida. |   |
|   | O usuário está autenticado, mas não possui permissão para |
| 403 Forbidden |   |
|   | executar a operação solicitada. |
|   | Ocorreu um conflito com dados existentes, como uma tentativa |
| 409 Conflict |   |
|   | de cadastro utilizando um Steam ID já registrado. |
| Internal Server | Ocorreu um erro interno durante o processamento da |
| 500 |   |
| Error requisição. |   |

## 5.1 Cenários de erro identificados nos testes

## 401 – Unauthorized


Identificado durante o teste de acesso à rota GET /usuarios sem o envio das credenciais de autenticação.

## 403 – Forbidden

Identificado durante a tentativa de exclusão de um jogo por um usuário sem perfil de administrador, utilizando o endpoint DELETE /jogos/{jogoId}.

## 400 – Bad Request

Identificado em tentativas de cadastro com JSON malformado ou sem conteúdo no corpo da requisição.

## 409 – Conflict

Identificado durante a tentativa de cadastrar um usuário utilizando um Steam ID já registrado.

## 500 – Internal Server Error

Identificado em determinados cenários envolvendo recursos inexistentes, como tentativas de realizar operações com usuários ou jogos não encontrados.

## 6. Testes da API

Os testes da API do Famify são organizados por meio do Postman, ferramenta utilizada para enviar requisições HTTP, configurar parâmetros, informar dados no corpo das solicitações e verificar as respostas produzidas pelo backend.

A coleção de testes contempla operações de consulta, cadastro, importação de bibliotecas, gerenciamento de listas de desejos e recomendações de compatibilidade.

Entre os cenários registrados estão:

- Consulta de usuários cadastrados;

- Consulta de jogos disponíveis;

- Consulta de bibliotecas;

- Consulta de recomendações;

- Cadastro de usuários;

- Importação de bibliotecas;

- Adição e remoção de jogos das listas de desejos;

- Tentativa de cadastro com Steam ID duplicado;

- Envio de JSON inválido ou sem conteúdo;

- Acesso a endpoint sem autenticação;

- Tentativa de executar operação sem a permissão necessária;

- Operações envolvendo identificadores de recursos inexistentes.

A coleção apresenta exemplos de respostas com os códigos HTTP 200, 400, 401, 403, 409 e 500.


Os resultados descritos correspondem aos registros disponíveis na coleção analisada e não representam, isoladamente, a confirmação de que todos os testes foram executados novamente na versão atual do sistema.

## 7. Observações e limitações

A documentação apresenta os endpoints identificados na implementação do backend

e os cenários registrados na coleção do Postman.

Algumas funcionalidades relacionadas à proposta geral do Famify ainda dependem de validação ou desenvolvimento, especialmente a criação e o gerenciamento efetivo de Grupos Familiares Steam.

Também foi identificada a necessidade de aprimorar o tratamento de situações envolvendo usuários e jogos inexistentes, uma vez que determinados cenários registrados retornaram o código HTTP 500.

A equipe poderá complementar esta documentação conforme a evolução do sistema, incluindo exemplos completos de respostas, novos endpoints e informações adicionais sobre autenticação e autorização.
