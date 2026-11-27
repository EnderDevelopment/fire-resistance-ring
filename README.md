# Anel Ígneo — Plugin Minecraft

Anel Ígneo é um plugin Minecraft para servidores compatíveis com a API 1.21 que cria um anel de fogo equipável na segunda mão através do comando `/firering`; o item é uma enxada dourada identificada como “Fire Ring” e, quando mantido na segunda mão, reage a interações do jogador.

## Install

1. Baixe o arquivo `.jar` do plugin.
2. Coloque o arquivo na pasta `plugins` do seu servidor Minecraft.
3. Inicie ou reinicie o servidor.
4. Verifique no console se o plugin foi carregado corretamente.

Requisitos:

- Servidor Minecraft compatível com a API 1.21.
- Um software de servidor compatível com plugins Bukkit, Spigot ou Paper.

## Use

1. Entre no servidor com um jogador.
2. Certifique-se de que a segunda mão está vazia.
3. Execute:

   `/firering`

4. O plugin colocará o anel de fogo na segunda mão e exibirá a mensagem “Fire ring equipped!”.
5. Execute `/firering` novamente para remover o item da segunda mão. Se a segunda mão não estiver vazia, o conteúdo atual será substituído.
6. Enquanto o anel estiver na segunda mão, interagir com o mundo agenda uma explosão de potência zero para ocorrer aproximadamente um segundo depois.

O anel é uma enxada dourada com o nome “Fire Ring”, encantamento Fire Aspect I e uma identificação interna própria.

Observação: a implementação atual não concede proteção ou resistência contra fogo. Ela apenas equipa o item e agenda uma explosão de potência zero após uma interação.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/bf13106b-8f86-4ea5-b53d-b0deb85d0302?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=bf13106b-8f86-4ea5-b53d-b0deb85d0302
