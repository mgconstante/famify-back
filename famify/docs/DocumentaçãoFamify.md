## CENTRO UNIVERSITÁRIO DE OURINHOS

CURSO DE ENGENHARIA DE SOFTWARE

DISCIPLINA: PADRÕES DE DESENVOLVIMENTO WEB

## DOCUMENTAÇÃO TÉCNICA DO SISTEMA FAMIFY

## LUIZ FERNANDO JANUSKA TROVO MAURÍCIO GANDOLFO CONSTANTE NETO NICOLLY MARQUES DE SENE FELIPE BECKER BERTOLDO FELIPE MATEUS TORINI GUILHERME DOS SANTOS

## OURINHOS - SP

## 2026


## RESUMO

O Famify é um sistema desenvolvido com a proposta de facilitar a conexão

entre jogadores da plataforma Steam que possuem interesses em jogos semelhantes, contribuindo para a formação de Grupos Familiares. A proposta surgiu diante das dificuldades encontradas por jogadores para compartilhar jogos e encontrar outros usuários com bibliotecas e interesses compatíveis. O sistema utiliza informações relacionadas à biblioteca de jogos dos usuários e uma lista de desejos, a partir das quais são realizadas comparações por meio de um mecanismo de matchmaking. Dessa forma, pretende-se apresentar recomendações de compatibilidade entre jogadores, auxiliando na identificação de possíveis integrantes para a formação de grupos. A implementação do projeto contempla uma aplicação web, um backend responsável pelo processamento das informações e uma integração com os serviços da Steam para consulta dos jogos associados às contas dos usuários. Esta documentação apresenta a proposta do sistema, seus objetivos, escopo, requisitos, regras de negócio, arquitetura tecnológica e funcionalidades, distinguindo os recursos identificados na implementação daqueles que ainda necessitam de validação ou desenvolvimento.

Palavras-chave: Famify. Engenharia de Software. Steam. Matchmaking.

Desenvolvimento Web. Grupos Familiares.


## 1 INTRODUÇÃO

O crescimento da indústria de jogos digitais ampliou as possibilidades de

interação entre jogadores, permitindo o compartilhamento de experiências por meio de plataformas de distribuição e serviços on-line. Nesse cenário, a Steam destaca-se como uma plataforma que disponibiliza jogos digitais, recursos de interação social e funcionalidades relacionadas ao compartilhamento de jogos entre usuários.

Entretanto, o acesso aos jogos digitais pode representar um desafio para

parte dos jogadores, principalmente em razão dos custos envolvidos na aquisição de determinados títulos. Além disso, encontrar pessoas que possuam interesses semelhantes e bibliotecas de jogos compatíveis pode dificultar a utilização dos recursos de compartilhamento disponibilizados pela plataforma.

Diante desse contexto, surgiu a proposta do Famify, um sistema desenvolvido

com o objetivo de facilitar a identificação de jogadores que possuam interesses em comum, utilizando informações de suas bibliotecas Steam e listas de desejos. Por meio de um mecanismo de matchmaking, a aplicação busca comparar os jogos desejados por um usuário com os jogos disponíveis nas bibliotecas de outros usuários, identificando possíveis compatibilidades.

O projeto é desenvolvido no contexto da disciplina de Padrões de

Desenvolvimento Web, do curso de Engenharia de Software do Centro Universitário de Ourinhos (UNIFIO). Sua implementação envolve o desenvolvimento de uma aplicação web, um serviço de backend e a integração com a plataforma Steam.

Esta documentação tem como finalidade apresentar as características do

Famify, descrevendo sua proposta, seus objetivos, requisitos, regras de negócio, tecnologias utilizadas, estrutura técnica e funcionalidades. Também busca registrar o estado de desenvolvimento do sistema, servindo como referência para os

integrantes responsáveis pela implementação e manutenção do projeto.


- 1.1 CONTEXTUALIZAÇÃO

A utilização de plataformas digitais para aquisição e gerenciamento de jogos

tornou-se parte importante da experiência dos jogadores. Além de disponibilizar títulos digitais, a Steam oferece recursos que permitem aos usuários organizar suas bibliotecas e compartilhar determinados jogos por meio dos Grupos Familiares Steam.

Apesar dessas possibilidades, a formação de grupos pode depender da

identificação de outros usuários que possuam interesses compatíveis. A ausência de mecanismos específicos para localizar pessoas com base nos jogos que desejam jogar pode tornar esse processo menos prático.

O Famify propõe utilizar informações das bibliotecas dos usuários e de suas

listas de desejos para auxiliar nessa identificação. Para isso, o sistema considera a associação de uma conta Steam ao cadastro do usuário, permitindo consultar os jogos vinculados à biblioteca e utilizar essas informações no processo de recomendação.

A proposta também considera a existência de critérios relacionados à

compatibilidade entre jogadores e às limitações dos Grupos Familiares Steam,

buscando tornar a identificação de possíveis integrantes mais organizada.

- 1.2 PROBLEMA

A formação de Grupos Familiares na Steam pode apresentar dificuldades

para usuários que não conhecem outras pessoas com interesses semelhantes ou que possuam jogos compatíveis para compartilhamento.

A falta de uma ferramenta direcionada à identificação desses usuários pode

tornar a busca por possíveis integrantes um processo demorado e pouco eficiente. Além disso, a dificuldade de encontrar jogadores que desejam os mesmos títulos pode limitar as oportunidades de formação de grupos.

Diante dessa situação, estabelece-se o seguinte problema: como facilitar a

identificação de jogadores da Steam que possuam interesses em jogos compatíveis, auxiliando na formação de Grupos Familiares por meio de um sistema de

recomendações?

- 1.3 JUSTIFICATIVA

O desenvolvimento do Famify justifica-se pela necessidade de oferecer uma

alternativa que facilite a identificação de jogadores com interesses semelhantes na

plataforma Steam. A proposta busca tornar mais acessível e organizado o processo


de localização de possíveis integrantes para Grupos Familiares, considerando as bibliotecas de jogos e as preferências individuais dos usuários.

A utilização de um mecanismo de matchmaking permite realizar comparações

entre os jogos desejados por um usuário e aqueles presentes nas bibliotecas de outros participantes. Dessa maneira, o sistema pretende reduzir a dificuldade de encontrar pessoas compatíveis, oferecendo recomendações baseadas em informações relacionadas aos interesses dos jogadores.

Do ponto de vista acadêmico, o projeto também proporciona a aplicação

prática de conhecimentos relacionados à Engenharia de Software e ao Desenvolvimento Web, envolvendo integração com serviços externos, persistência de dados, desenvolvimento de interfaces, implementação de regras de negócio e construção de mecanismos de recomendação.

Assim, o Famify representa uma oportunidade de desenvolver uma solução

tecnológica voltada a uma necessidade identificada no contexto dos jogos digitais, ao mesmo tempo em que permite aplicar conceitos e práticas estudados durante a formação em Engenharia de Software.

## 1.4 OBJETIVOS

## 1.4.1 Objetivo Geral

Desenvolver uma aplicação web que facilite a identificação de jogadores da

Steam com interesses em jogos semelhantes, utilizando informações de suas bibliotecas e listas de desejos para gerar recomendações de compatibilidade e auxiliar na formação de Grupos Familiares.

## 1.4.2 Objetivos Específicos

- Desenvolver uma aplicação web para disponibilizar as funcionalidades do Famify aos usuários.

- Permitir o cadastro de usuários associado às respectivas contas Steam.

- Integrar o sistema aos serviços da Steam para consultar os jogos presentes nas bibliotecas dos usuários.

- Disponibilizar uma funcionalidade para organização de listas de desejos, permitindo registrar os jogos que os usuários desejam jogar.

- Implementar um mecanismo de matchmaking capaz de comparar os interesses dos usuários com as bibliotecas de outros participantes.

- Apresentar recomendações com base nos resultados das comparações realizadas.

- Considerar as regras e limitações relacionadas à formação de Grupos Familiares Steam.


- 2 VISÃO GERAL DO PROJETO

- 2.1 APRESENTAÇÃO DO FAMIFY

O Famify é uma aplicação web cuja proposta consiste em facilitar a busca por

jogadores que possuam interesses compatíveis em jogos disponíveis na plataforma Steam. O sistema utiliza informações relacionadas às contas dos usuários, suas bibliotecas de jogos e suas listas de desejos para identificar possíveis correspondências.

A aplicação foi concebida para atender jogadores que desejam encontrar

outras pessoas interessadas nos mesmos títulos, contribuindo para a formação de grupos destinados ao compartilhamento de jogos por meio dos recursos disponibilizados pela Steam.

Seu funcionamento está relacionado à integração com a Steam, responsável

por fornecer informações sobre os jogos associados às contas dos usuários, e a um mecanismo de matchmaking, que realiza comparações entre os jogos desejados por um participante e os jogos presentes nas bibliotecas de outros usuários.

Dessa forma, o Famify busca centralizar o processo de identificação de

possíveis jogadores compatíveis, apresentando recomendações que auxiliem os

usuários na busca por integrantes para seus Grupos Familiares.

- 2.2 PÚBLICO ALVO

O público-alvo do Famify é composto por usuários da plataforma Steam que

desejam encontrar outros jogadores com interesses semelhantes em jogos digitais, especialmente aqueles que possuem interesse em participar ou formar Grupos Familiares.

A utilização do sistema pressupõe a existência de uma conta Steam, uma vez

que as informações relacionadas à biblioteca de jogos são utilizadas como base

para o funcionamento das recomendações.

- 2.3 ESCOPO DO SISTEMA

O escopo do Famify compreende o desenvolvimento de uma aplicação web

integrada aos serviços da Steam, com funcionalidades relacionadas ao cadastro de usuários, consulta de bibliotecas de jogos, organização de listas de desejos e identificação de compatibilidade entre participantes.

Entre as funcionalidades contempladas na implementação do backend

disponibilizado estão o cadastro de usuários associado a um Steam ID, a importação de jogos da biblioteca, o armazenamento dessas informações e o gerenciamento de listas de desejos.

Também está implementado um mecanismo de recomendação que compara

os jogos desejados por um usuário com os jogos presentes nas bibliotecas de outros


usuários cadastrados, calculando e ordenando os resultados de acordo com o percentual de compatibilidade.

A formação efetiva de grupos, o gerenciamento de convites e o fluxo

completo de entrada em Grupos Familiares deverão ser detalhados após a validação

das funcionalidades correspondentes com a equipe de desenvolvimento.

- 2.4 FUNCIONAMENTO GERAL

O funcionamento proposto para o Famify está relacionado à utilização de

informações provenientes das contas Steam dos usuários. Inicialmente, o participante realiza seu cadastro na aplicação, associando seus dados a um Steam ID. A partir dessa identificação, o backend realiza uma consulta aos serviços da Steam para obter os jogos presentes na biblioteca vinculada à conta.

Após a importação das informações, os jogos são armazenados no sistema e

associados ao respectivo usuário. A aplicação também disponibiliza uma lista de desejos, na qual o participante pode adicionar os títulos que possui interesse em jogar.

Com essas informações, o mecanismo de matchmaking realiza comparações

entre os jogos registrados na lista de desejos do usuário e aqueles encontrados nas bibliotecas de outros participantes. Os resultados são organizados de acordo com o percentual de compatibilidade calculado, permitindo identificar os usuários que apresentam maior correspondência com os interesses informados.

O fluxo de formação e participação em Grupos Familiares será

complementado nesta documentação após a confirmação dos procedimentos

implementados pela equipe responsável pelo desenvolvimento.

- 2.5 FUNCIONALIDADES DO SISTEMA

Com base nas informações disponibilizadas pela equipe de desenvolvimento,

o Famify contempla funcionalidades relacionadas ao gerenciamento de usuários, à integração com a plataforma Steam, à organização de bibliotecas de jogos, às listas de desejos e à identificação de compatibilidade entre participantes.

O gerenciamento de usuários permite realizar cadastros e consultas dos

participantes registrados. Durante o cadastro, o sistema utiliza o Steam ID informado para consultar a biblioteca correspondente por meio da API da Steam. Também são realizadas verificações para evitar o cadastro de nomes de usuário e Steam IDs duplicados.

A integração com a Steam possibilita importar os jogos pertencentes à conta

do usuário. As informações obtidas são armazenadas no banco de dados do sistema e associadas à biblioteca correspondente.

O gerenciamento de listas de desejos permite que cada usuário mantenha

uma relação de jogos que gostaria de possuir. Os títulos podem ser adicionados ou removidos manualmente. O sistema também realiza validações para impedir a inclusão de jogos duplicados ou que já estejam presentes na biblioteca do próprio

usuário.


O mecanismo de compatibilidade compara os jogos registrados na lista de

desejos de um participante com os jogos existentes nas bibliotecas dos demais usuários cadastrados. A partir dessa comparação, são geradas recomendações organizadas em ordem decrescente de percentual de compatibilidade, apresentando primeiro os usuários com maior correspondência.

Essas funcionalidades têm como finalidade auxiliar os participantes na

identificação de outros usuários que possuam jogos de seu interesse, contribuindo para a proposta do Famify de facilitar a descoberta de possíveis integrantes para grupos de compartilhamento.

## 3 LEVANTAMENTO PRELIMINAR DE REQUISITOS

Os requisitos do Famify representam as funcionalidades e condições

necessárias para o funcionamento da aplicação. Nesta etapa, são apresentados requisitos preliminares identificados a partir da proposta do projeto e da análise inicial do código-fonte do backend.

Os requisitos que dependem de confirmação sobre o funcionamento completo

da interface ou de funcionalidades ainda não identificadas na implementação deverão ser revisados durante a evolução da documentação.

## 3.1 REQUISITOS FUNCIONAIS PRELIMINARES

| Identificação | Descrição |
| --- | --- |
| RF01 | O sistema deve permitir o cadastro de usuários |
|   | associado a um Steam ID. |
| RF02 | O sistema deve consultar os jogos vinculados à |
|   | biblioteca Steam do usuário. |
| RF03 | O sistema deve armazenar as informações dos |
| jogos importados. |   |
| RF04 | O sistema deve permitir a criação e manutenção |
|   | de uma lista de desejos. |


RF05

RF06

RF07

RF08

RF09

RF10

RF11

RF12

RF13

RF14

RF15

O sistema deve permitir adicionar jogos à lista de

desejos.

O sistema deve impedir a inclusão duplicada de

um mesmo jogo na lista de desejos.

O sistema deve impedir a inclusão na lista de

desejos de jogos que já estejam na biblioteca do próprio usuário.

O sistema deve comparar os jogos desejados por

um usuário com as bibliotecas de outros usuários cadastrados.

O sistema deve calcular o percentual de

compatibilidade entre os interesses de um usuário e os jogos encontrados nas bibliotecas de outros participantes.

O sistema deve ordenar as recomendações

conforme o percentual de compatibilidade obtido.

O sistema deve permitir que o usuário remova

jogos de sua lista de desejos.

O sistema deve permitir a consulta dos usuários

cadastrados.

O sistema deve permitir a consulta dos jogos

registrados no sistema.

O sistema deve permitir a consulta dos jogos

presentes na biblioteca de determinado usuário.

O sistema deve permitir a consulta das

recomendações de compatibilidade de um usuário.


- 3.2 REQUISITOS NÃO FUNCIONAIS PRELIMINARES

Os requisitos não funcionais representam características de qualidade e

condições técnicas esperadas para a aplicação.

Nesta versão, os seguintes aspectos foram identificados como pontos a

serem especificados e validados:

RNF01 – Integração: o backend deve permitir a comunicação com os

serviços externos da Steam para consulta de informações sobre jogos.

RNF02 – Persistência: o sistema deve armazenar os dados dos

usuários, bibliotecas e listas de desejos em uma estrutura de banco de dados.

RNF03 – Organização: a aplicação deve manter uma estrutura de

código organizada, facilitando a manutenção e a evolução do sistema.

RNF04 – Compatibilidade: a aplicação web deve permitir o acesso às

funcionalidades disponibilizadas pela interface frontend e pelo backend.

Os critérios específicos de desempenho, segurança, disponibilidade,

usabilidade e acessibilidade ainda deverão ser definidos e validados pela equipe.

- 3.3 REGRAS DE NEGÓCIO PRELIMINARES

do Famify.

As regras de negócio estabelecem condições que orientam o funcionamento

Com base na proposta apresentada pelo grupo e na implementação

analisada, foram identificadas as seguintes regras:

mesmo Steam ID.

sua conta.

lista de desejos.

RN01: cada cadastro de usuário deve estar associado a um Steam ID. RN02: não deve ser permitido cadastrar mais de um usuário com o

RN03: cada usuário deve possuir uma biblioteca de jogos associada à

RN04: cada usuário deve possuir uma lista de desejos. RN05: um jogo não pode ser adicionado mais de uma vez à mesma

RN06: um usuário não pode adicionar à própria lista de desejos um

jogo que já esteja presente em sua biblioteca.

RN07: as recomendações devem considerar os jogos registrados na

lista de desejos do usuário e aqueles encontrados nas bibliotecas de outros participantes.

RN08: os resultados devem ser ordenados do maior para o menor

percentual de compatibilidade.

As regras referentes ao limite de integrantes por Grupo Familiar, à

participação simultânea em famílias e aos critérios de formação dos grupos serão

incorporadas após validação da implementação.


12

4 ARQUITETURA E TECNOLOGIAS UTILIZADAS

4.1 ARQUITETURA GERAL DO SISTEMA

O Famify é desenvolvido como uma aplicação web composta por uma

interface frontend e um backend responsável pelo processamento das informações e pela execução das regras de negócio. O backend disponibiliza uma API REST, utilizada para realizar operações relacionadas ao cadastro de usuários, consulta de bibliotecas, gerenciamento de listas de desejos e obtenção de recomendações de compatibilidade.

A comunicação com a plataforma Steam ocorre por meio de sua API, utilizada

para consultar os jogos associados ao Steam ID informado durante o cadastro. As informações obtidas são processadas pelo backend e armazenadas no banco de dados, permitindo que sejam utilizadas posteriormente nas consultas e comparações realizadas pelo sistema.

A organização do backend está dividida em pacotes que separam as

responsabilidades da aplicação. Entre eles, encontram-se os pacotes destinados aos controladores, serviços, entidades, repositórios, objetos de transferência de dados (DTOs), configurações e exceções.

Essa estrutura permite separar o recebimento das requisições HTTP, o

processamento das operações, a representação dos dados e o acesso à persistência.

4.2 TECNOLOGIAS UTILIZADAS

O desenvolvimento do backend do Famify utiliza tecnologias voltadas à

construção de aplicações web, integração com serviços externos e persistência de dados.

As principais tecnologias identificadas no código-fonte são:

Java 21: linguagem de programação utilizada na implementação do

backend.

Spring Boot: framework utilizado para estruturar e executar a

aplicação.

Spring Web: recurso utilizado na criação dos controladores e dos

endpoints da API REST.


- persistência dos dados. Spring Data JPA: tecnologia utilizada para facilitar o acesso e a

- armazenar as informações da aplicação. MySQL: sistema gerenciador de banco de dados utilizado para

- construção do projeto. Maven: ferramenta utilizada para gerenciamento de dependências e

- repetitivo nas classes Java. Lombok: biblioteca utilizada para reduzir a quantidade de código

- autorização dos endpoints. Spring Security: recurso utilizado na configuração de autenticação e

- associados às contas dos usuários. Steam Web API: serviço externo utilizado para consultar os jogos

O projeto também utiliza o recurso RestClient do Spring para realizar

requisições HTTP à API da Steam.

A interface frontend é disponibilizada separadamente do backend. Entretanto,

a documentação técnica disponível não permite confirmar com precisão todas as tecnologias utilizadas em sua implementação.

## 4.3 ORGANIZAÇÃO DOS COMPONENTES DO BACKEND

O backend está organizado em componentes com responsabilidades

específicas, conforme a estrutura identificada no código-fonte.

Controladores (Controllers): responsáveis por receber as requisições HTTP,

encaminhar as operações aos serviços correspondentes e retornar as respostas ao cliente. Entre os controladores identificados estão UsuarioController, BibliotecaController, JogoController, ListaDeDesejosController e RecomendacaoController.

Serviços (Services): concentram as operações e regras de negócio da

aplicação. São responsáveis por executar ações como cadastro de usuários, importação de bibliotecas, gerenciamento de listas de desejos e cálculo das recomendações de compatibilidade.

Entidades (Entities): representam os principais objetos utilizados pelo

sistema e seus dados, como usuários, jogos, bibliotecas e listas de desejos.


Repositórios (Repositories): realizam a comunicação com a camada de

persistência, disponibilizando operações para consultar, cadastrar, atualizar e

remover informações armazenadas no banco de dados.

DTOs (Data Transfer Objects): são utilizados para transportar informações

entre as diferentes partes da aplicação, definindo os dados recebidos ou retornados pelas operações da API.

Configurações e exceções: incluem os componentes responsáveis pelas

configurações gerais do sistema e pelo tratamento de situações excepcionais, como

tentativas de cadastro duplicado.

Essa divisão contribui para a organização do código e facilita a identificação

das responsabilidades de cada componente.

## 4.4 INTEGRAÇÃO COM A STEAM

A integração com a Steam é realizada pelo serviço SteamService,

responsável por estabelecer a comunicação com a API externa.

Durante o cadastro de um usuário, o sistema utiliza o Steam ID informado

para consultar os jogos associados à conta correspondente. Para isso, é utilizada a operação GetOwnedGames, disponibilizada pela Steam Web API.

A consulta solicita informações adicionais dos jogos, incluindo seus

identificadores e nomes. Os dados recebidos são encaminhados ao backend, que realiza o processamento necessário para relacioná-los à biblioteca do usuário e armazená-los no banco de dados.

O projeto também disponibiliza uma operação específica para realizar a

importação manual da biblioteca de um usuário já cadastrado.

A consulta depende da configuração de uma chave de acesso à API da

Steam no ambiente de execução do backend. Portanto, a disponibilidade dessa funcionalidade está relacionada à configuração adequada da integração e ao acesso

às informações da conta consultada.

## 4.5 SEGURANÇA E CONTROLE DE ACESSO

O backend possui uma configuração de segurança implementada com Spring

Security. No código analisado, a aplicação utiliza autenticação HTTP Basic e configuração de gerenciamento de sessão sem estado (stateless).


15

A configuração estabelece a necessidade de autenticação para acessar os

endpoints da aplicação. Além disso, a operação de exclusão de jogos do catálogo,

realizada pelo método DELETE no recurso

/jogos/{jogoId},

está restrita a

usuários com perfil de administrador.

Também foi identificada a utilização do BCrypt como mecanismo de

codificação de senhas na configuração de segurança.

Essas informações descrevem os mecanismos presentes no código

analisado. A validação completa da segurança da aplicação, incluindo o fluxo de

autenticação utilizado pela interface frontend e o tratamento das credenciais dos

usuários cadastrados, depende de testes e confirmação adicionais pela equipe.

5 DOCUMENTAÇÃO DA API REST

5.1 VISÃO GERAL DA API

A API REST do Famify é responsável por estabelecer a comunicação entre a

interface da aplicação e o backend, disponibilizando operações para gerenciamento

dos dados e execução das funcionalidades do sistema. Por meio dos endpoints, o

cliente pode realizar requisições relacionadas ao cadastro de usuários, consulta de

jogos, gerenciamento de bibliotecas, manutenção de listas de desejos e obtenção de

recomendações de compatibilidade.

As operações são organizadas de acordo com os recursos do sistema e

utilizam os métodos HTTP para identificar o tipo de ação solicitada. Os principais

métodos utilizados são GET, POST e DELETE, destinados, respectivamente, à

consulta, criação ou execução de operações e remoção de registros.

5.2 USUÁRIOS

O recurso de usuários disponibiliza operações para consultar os cadastros

existentes e registrar novos participantes no sistema.

Consulta de usuários


- Descrição: retorna a relação de usuários cadastrados no Famify.

## Cadastro de usuário

- Método HTTP: POST

- Endpoint: /usuarios

- Descrição: realiza o cadastro de um novo usuário. Durante esse processo, o sistema utiliza o Steam ID informado para consultar os jogos associados à conta Steam e registrar as informações correspondentes.

O cadastro recebe dados no formato JSON. Um exemplo de estrutura de

requisição é apresentado a seguir:

```
None
{
"nome": "Teste",
"senha": "123",
"steamId": "STEAM_ID_DO_USUARIO",
"email": "teste@email.com"
}
```

Os valores apresentados são ilustrativos e devem ser substituídos pelos

dados correspondentes ao usuário que será cadastrado.

## 5.3 JOGOS

O recurso de jogos permite consultar os títulos registrados no sistema e

realizar a remoção de um jogo específico.

## Consulta de jogos

- Método HTTP: GET

- Endpoint: /jogos

- Descrição: retorna a relação de jogos cadastrados no banco de dados do Famify.


17

Remoção de jogo

- Método HTTP: DELETE

Endpoint: /jogos/{jogoId}

Parâmetro: jogoId – identificador do jogo que será removido.

Descrição: solicita a remoção do jogo correspondente ao identificador

informado.

5.4 BIBLIOTECAS

As bibliotecas armazenam os jogos associados às contas dos usuários. O

Famify disponibiliza operações para consultar os títulos registrados e realizar a

importação manual dos jogos por meio da integração com a Steam.

Consulta de biblioteca

- Método HTTP: GET

Endpoint: /bibliotecas/{usuarioId}

- Parâmetro: usuarioId – identificador do usuário cuja biblioteca será

consultada.

Descrição: retorna os jogos presentes na biblioteca vinculada ao usuário

informado.

Importação de biblioteca

- Método HTTP: POST

Endpoint: /bibliotecas/importar/{usuarioId}

- Parâmetro: usuarioId – identificador do usuário cuja biblioteca será

importada.

Descrição: realiza a importação manual dos jogos associados à conta Steam

vinculada ao usuário.

5.5 LISTAS DE DESEJOS


18

As listas de desejos permitem que cada usuário registre os jogos que gostaria

de possuir ou jogar. O sistema disponibiliza operações para adicionar e remover títulos dessas listas.

## Adição de jogo à lista de desejos

- Método HTTP: POST

Endpoint: /listas-de-desejos/{usuarioId}/jogos/{jogoId}

- Parâmetros:

- usuarioId – identificador do usuário responsável pela lista.

- jogoId – identificador do jogo que será adicionado.

Descrição: adiciona o jogo informado à lista de desejos do usuário

correspondente.

## Remoção de jogo da lista de desejos

- Método HTTP: DELETE

Endpoint: /listas-de-desejos/{usuarioId}/jogos/{jogoId}

- Parâmetros:

- usuarioId – identificador do usuário responsável pela lista.

- jogoId – identificador do jogo que será removido.

- Descrição: remove o jogo informado da lista de desejos do usuário.

As operações relacionadas às listas de desejos devem respeitar as regras de

negócio estabelecidas pelo sistema, como a prevenção de jogos duplicados e a restrição à inclusão de títulos que já estejam presentes na biblioteca do próprio usuário.

## 5.6 RECOMENDAÇÕES DE COMPATIBILIDADE

O recurso de recomendações representa uma das principais funcionalidades

do Famify, pois permite identificar usuários que possuem jogos presentes na lista de desejos de determinado participante.

Consulta de recomendações


19

- Método HTTP: GET

Endpoint: /usuarios/{usuarioId}/recomendacoes

Parâmetro: usuarioId – identificador do usuário para o qual serão

calculadas as recomendações.

Descrição: retorna recomendações de compatibilidade considerando os

jogos registrados na lista de desejos do usuário e os títulos encontrados nas

bibliotecas dos demais participantes.

Os resultados são organizados de acordo com o percentual de

compatibilidade identificado, permitindo apresentar primeiro os usuários que

possuem maior correspondência com os interesses do participante consultado.

5.7 PARÂMETROS E DADOS DE ENTRADA

Os endpoints do Famify utilizam parâmetros de caminho (path parameters)

para identificar os recursos envolvidos nas operações. Esses parâmetros são

representados entre chaves nas rotas, como {usuarioId}, {jogoId} e outros

identificadores.

Nas operações de cadastro, os dados são enviados no corpo da requisição

(request body),

utilizando o formato JSON. Esse formato permite estruturar as

informações necessárias para a execução das operações disponibilizadas pela API.

A identificação dos recursos por meio de seus respectivos IDs permite que o

backend execute operações direcionadas a usuários, jogos e bibliotecas específicas.

5.8 RESPOSTAS E CÓDIGOS HTTP

A API utiliza códigos de status HTTP para indicar o resultado do

processamento das requisições. Com base nos registros de respostas disponíveis

na coleção de testes do Postman, foram identificados os seguintes códigos:

200 – OK: indica que a requisição foi processada com sucesso.

400 – Bad Request: indica que a requisição apresenta dados inválidos ou

malformados.


- 401 – Unauthorized: indica que a requisição foi realizada sem autenticação válida. Esse comportamento foi identificado durante o teste de acesso à rota de consulta de usuários sem o envio das credenciais de autenticação.

- 403 – Forbidden: indica que o usuário está autenticado, mas não possui permissão para executar a operação solicitada. Esse cenário foi identificado durante a tentativa de exclusão de um jogo por um usuário sem perfil de administrador.

- 409 – Conflict: indica um conflito com os dados existentes, como uma tentativa de cadastro utilizando um Steam ID já registrado.

- 500 – Internal Server Error: indica a ocorrência de um erro interno durante o processamento da requisição.

As respostas de erro podem apresentar informações como o código de status,

a descrição do erro, o horário da ocorrência e o caminho da requisição que originou o problema.

A utilização dos códigos HTTP permite identificar os resultados das

operações e auxilia no tratamento das respostas pela interface da aplicação e durante os testes da API.

## 6 TESTES E VALIDAÇÃO DA API

## 6.1 OBJETIVO DOS TESTES

Os testes da API do Famify têm como objetivo verificar o funcionamento dos

endpoints disponibilizados pelo backend, observando as respostas retornadas em operações válidas e em situações que envolvem dados incorretos ou recursos inexistentes.

Para apoiar esse processo, a equipe utiliza o Postman, ferramenta que

permite enviar requisições HTTP, configurar parâmetros, informar dados no corpo das solicitações e verificar as respostas produzidas pela aplicação.

A coleção de testes disponibilizada para o projeto está organizada em grupos

de requisições, contemplando a preparação dos dados necessários, operações válidas e situações de entrada inválida.

## 6.2 FERRAMENTA UTILIZADA


O Postman é utilizado para executar e organizar os testes dos endpoints do

backend. A coleção do Famify contém requisições configuradas para diferentes operações, além de verificações automatizadas que conferem os códigos de resposta HTTP recebidos.

A coleção utiliza variáveis para armazenar informações como o

endereço-base da API, o identificador de um usuário e o identificador de um jogo. Dessa maneira, os resultados de determinadas requisições podem ser utilizados nas operações seguintes, reduzindo a necessidade de informar manualmente os

mesmos dados.

A organização dos testes também contempla respostas previamente

registradas na coleção, permitindo consultar exemplos dos resultados obtidos durante sua execução.

## 6.3 TESTES DE OPERAÇÕES VÁLIDAS

Os testes de operações válidas verificam o comportamento dos endpoints

quando são enviados parâmetros e informações compatíveis com as operações solicitadas.

Entre as operações contempladas na coleção estão:

- Consulta dos usuários cadastrados por meio de GET /usuarios.

- Consulta dos jogos disponíveis no sistema por meio de GET /jogos.

- GET /bibliotecas/{usuarioId}. Consulta dos jogos presentes na biblioteca de um usuário por meio de

- Consulta das recomendações de compatibilidade por meio de GET

/usuarios/{usuarioId}/recomendacoes.

- Cadastro de usuários por meio de POST /usuarios.

- Importação de bibliotecas por meio de POST

/bibliotecas/importar/{usuarioId}.

- Inclusão de jogos nas listas de desejos por meio de POST

/listas-de-desejos/{usuarioId}/jogos/{jogoId}.

- Remoção de jogos das listas de desejos por meio de DELETE

/listas-de-desejos/{usuarioId}/jogos/{jogoId}.


Na coleção analisada, as consultas de usuários e jogos apresentam exemplos

de respostas com código HTTP 200 (OK). A consulta de recomendações também possui um exemplo de resposta bem-sucedida, retornando uma lista vazia quando não existem recomendações para o usuário consultado.

## 6.4 TESTES DE DADOS INVÁLIDOS

Além das operações válidas, a coleção contempla testes destinados a

verificar o comportamento da aplicação diante de informações incorretas ou incompatíveis com as regras do sistema.

Entre os cenários identificados estão:

- Tentativa de cadastrar um usuário utilizando um Steam ID já registrado.

- cadastro. Envio de um documento JSON com estrutura inválida durante o

- solicitação. Envio de uma requisição de cadastro sem conteúdo no corpo da

Na coleção analisada, a tentativa de cadastro com Steam ID duplicado possui

resposta registrada com código HTTP 409 (Conflict). Já as solicitações com JSON malformado ou sem corpo possuem respostas registradas com código HTTP 400 (Bad Request).

Esses testes permitem verificar se a API identifica determinadas situações de

entrada inválida e retorna códigos HTTP correspondentes aos cenários avaliados.

## 6.5 TESTES COM RECURSOS INEXISTENTES

A coleção também apresenta cenários em que são informados identificadores

de usuários ou jogos que não correspondem a registros existentes no sistema.

Entre os exemplos estão a tentativa de importar a biblioteca de um usuário

inexistente e a tentativa de adicionar um jogo à lista de desejos de um usuário não

cadastrado.

Nas respostas registradas na coleção, esses cenários retornaram código

HTTP 500 (Internal Server Error). Esse resultado indica que, nos exemplos documentados, as situações não foram convertidas em respostas específicas de

recurso não encontrado.

Portanto, esse comportamento deve ser considerado um ponto de atenção

para a equipe de desenvolvimento, que poderá avaliar a necessidade de aprimorar o


tratamento das exceções e retornar códigos HTTP mais específicos para recursos inexistentes.

## 6.6 RESULTADOS E OBSERVAÇÕES

A coleção do Postman demonstra que foram preparados cenários para avaliar

operações de consulta, cadastro, gerenciamento de bibliotecas, manutenção de

listas de desejos e recomendações.

Os exemplos de respostas registrados apresentam diferentes resultados,

incluindo códigos HTTP 200, 400, 409 e 500, conforme o cenário executado.

É importante destacar que a existência de uma requisição e de uma resposta

registrada na coleção não representa, isoladamente, a comprovação de que todos os testes foram executados novamente na versão atual do sistema. Dessa forma, os resultados apresentados nesta seção correspondem aos registros disponíveis na coleção analisada e devem ser complementados pela equipe caso sejam realizadas novas execuções.

7 LIMITAÇÕES IDENTIFICADAS E MELHORIAS FUTURAS

## 7.1 LIMITAÇÕES IDENTIFICADAS

A análise da documentação, do código-fonte do backend e da coleção de

testes permitiu identificar funcionalidades implementadas e aspectos que ainda necessitam de validação ou evolução.

Uma das principais limitações está relacionada à formação efetiva dos Grupos

Familiares Steam. Embora o objetivo do Famify seja facilitar a identificação de possíveis integrantes, o backend analisado implementa recomendações entre usuários com base na compatibilidade de jogos, não tendo sido identificados endpoints específicos para criação de grupos, envio de convites ou gerenciamento de participantes.

Também foi identificada a necessidade de aprimorar o tratamento de

situações envolvendo usuários e jogos inexistentes. Nos exemplos registrados na coleção do Postman, determinadas operações retornaram código HTTP 500, indicando a possibilidade de melhorar o tratamento das exceções e a padronização

das respostas da API.


Outro aspecto que depende de validação é o fluxo de autenticação e

autorização integrado à interface frontend. Embora exista uma configuração de segurança no backend, é necessário confirmar como a autenticação é realizada durante a utilização da aplicação pelos usuários.

Além disso, os critérios de desempenho, disponibilidade, usabilidade e

acessibilidade ainda não estão especificados de maneira suficiente para permitir sua

avaliação objetiva.

- 7.2 MELHORIAS FUTURAS

Considerando as funcionalidades propostas para o Famify e os aspectos

identificados durante a análise, são apontadas as seguintes possibilidades de

evolução:

- de Grupos Familiares, caso estejam previstos no escopo final do projeto. Desenvolver ou complementar os recursos de criação e gerenciamento

- de convites para participação em grupos, caso sejam aprovadas pela equipe. Implementar funcionalidades de envio, recebimento e gerenciamento

- por códigos HTTP e mensagens mais específicos para cada situação. Aprimorar o tratamento de exceções, substituindo respostas genéricas

- o frontend e o backend. Revisar e documentar o processo de autenticação e autorização entre

Definir critérios mensuráveis para avaliar o desempenho, a

disponibilidade, a usabilidade e a acessibilidade da aplicação.

- utilização e situações de erro. Ampliar os testes automatizados, contemplando diferentes cenários de

- exemplos de requisições, estruturas de resposta e códigos de erro. Complementar a documentação dos endpoints com parâmetros,

- incorporá-las ao mecanismo de recomendação. Validar as regras relacionadas aos Grupos Familiares Steam antes de

As melhorias apresentadas representam possibilidades de evolução e não

devem ser interpretadas como funcionalidades já implementadas na versão analisada.

## 8 CONSIDERAÇÕES FINAIS


O desenvolvimento do Famify representa a aplicação prática de

conhecimentos relacionados à Engenharia de Software e ao Desenvolvimento Web, reunindo funcionalidades de cadastro de usuários, integração com serviços

externos, persistência de informações e mecanismos de recomendação.

A análise realizada demonstra que o backend disponibiliza recursos para

cadastrar usuários associados a contas Steam, consultar e armazenar jogos de bibliotecas, gerenciar listas de desejos e identificar compatibilidades entre

participantes.

O mecanismo de recomendação constitui uma das principais funcionalidades

do sistema, pois compara os jogos desejados por um usuário com aqueles presentes nas bibliotecas de outros participantes. A partir dessa comparação, o backend calcula percentuais de compatibilidade e organiza os resultados em ordem

decrescente, destacando os usuários que apresentam maior correspondência.

A documentação também permitiu identificar aspectos que necessitam de

validação ou aprimoramento, especialmente em relação ao tratamento de erros, à segurança, aos requisitos não funcionais e aos recursos relacionados à formação

efetiva de Grupos Familiares.

Dessa forma, o Famify apresenta uma estrutura inicial voltada à identificação

de jogadores com interesses compatíveis, contribuindo para a proposta de facilitar a busca por possíveis integrantes para grupos de compartilhamento. A continuidade do desenvolvimento e a validação das funcionalidades pendentes poderão ampliar os recursos disponibilizados e consolidar a aplicação de acordo com os objetivos estabelecidos pelo projeto.
