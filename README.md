# Controle no ReMorphed

Mod para Minecraft Forge 1.20.1 que permite usar o menu de transformações do [ReMorphed](https://github.com/ToCraft/remorphed) com um controle, por meio do [Controllable](https://github.com/MrCrayfish/Controllable).

O Controllable só rola as listas padrão do Minecraft. O ReMorphed desenha a própria lista, que só responde à rodinha do mouse. Este mod liga os dois.

## O que faz

- O analógico que não move o cursor (normalmente o direito) rola a lista de formas.
- O direcional traz para a tela a forma escolhida.
- O cursor continua visível enquanto a lista rola.

A velocidade é a de rolagem de listas do Controllable (`listScrollSpeed`).

## Requisitos

| Mod | Versão testada |
|---|---|
| Forge | 1.20.1-47.4.28 |
| Controllable (requer Framework) | 0.21.9 |
| ReMorphed (requer Walkers e CraftedCore) | 4.2 |

Só precisa ser instalado por quem joga com controle; o servidor não precisa dele.

## Problema conhecido

O jogo pode fechar ao abrir o menu, às vezes, porque o ReMorphed monta a lista em segundo plano enquanto o Controllable a lê. Se acontecer, use `"loadMenuAsynchronous": false` em `config/remorphed.json5`.

## Compilar

Requer Java 17. Coloque em `libs/` os mods abaixo, baixados das páginas oficiais, com estes nomes:

- `controllable-0.21.9.jar`
- `framework-0.8.0.jar`

Depois rode `./gradlew build`. O mod sai em `build/libs/`.

## Licença

[PolyForm Noncommercial 1.0.0](LICENSE.md). Em resumo:

- **Pode:** usar, modificar e compartilhar, com ou sem mudanças, para fins não comerciais.
- **Não pode:** vender ou usar comercialmente.
- **Ao compartilhar:** inclua a licença e o aviso de copyright (`Required Notice`).

O resumo é só um guia; o que vale é o texto da licença.

Criado por [Master-osVetnik](https://github.com/Master-osVetnik), com o auxílio do Claude Code. Projeto não oficial, sem vínculo com os autores do Controllable ou do ReMorphed.
