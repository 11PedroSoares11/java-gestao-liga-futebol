# Gestão de Liga de Futebol (Java)

Aplicação Java (projeto NetBeans/Ant) para gestão de uma liga de futebol — clubes, jogadores, épocas, calendário, classificações e simulação de jogos — com suporte a importação/exportação em JSON e geração de relatórios em HTML.

## Estrutura do projeto

* `PP_projeto/` — projeto principal (NetBeans/Ant), ficheiros `build.xml`, `manifest.mf`, `nbproject/` e exemplos exportados (`2024_liga portuguesa_Season.json` e relatório HTML de jogo).
  * `src/pp_projeto/` — ponto de entrada (`PP_projeto.java`) e menus da aplicação (`Menus.java`).
  * `src/pp_8230289_8230125/` — interfaces organizadas por domínio (`data`, `event`, `htmlgenerators`, `league`, `match`, `player`, `simulation`, `team`).
* `files/` — dados de exemplo em JSON (`clubs.json` e `players/`).
* `lib/` — dependência local `apicontracts-1.0-SNAPSHOT.jar`.

## Pré-requisitos e dependências

* **JDK** compatível com o projeto configurado no NetBeans (`source.encoding=UTF-8`).
* **`apicontracts-1.0-SNAPSHOT.jar`** — já incluído em `lib/`.
* **`json-20250517.jar`** (`org.json`) — **não incluído no repositório**. O `PP_projeto/nbproject/project.properties` aponta atualmente para caminhos locais fora da pasta do projeto (`../../../Downloads/json-20250517.jar` e `../../json-20250517.jar`).

## Como executar

1. Descarrega o ficheiro `json-20250517.jar` (biblioteca `org.json`) e coloca-o, por exemplo, dentro de `lib/`.
2. Abre a pasta `PP_projeto/` no **NetBeans**.
3. Nas propriedades do projeto (**Libraries**), remove as referências quebradas ao `json-20250517.jar` e adiciona o ficheiro `.jar` na nova localização.
4. Executa o projeto (classe principal: `pp_projeto.PP_projeto`).

*(Alternativamente, depois de corrigir o caminho no `project.properties`, podes compilar e correr com Ant através de `PP_projeto/build.xml`.)*
