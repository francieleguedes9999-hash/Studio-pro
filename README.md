# Studio Pro — Fase 1 (versão 0.1.0)

Editor de vídeo para Android (Kotlin, Jetpack Compose, Media3 1.5.1). Android 10 ou superior.

**Situação:** o APK ainda não foi compilado nem testado em aparelho. A primeira compilação é a do GitHub Actions.

## Gerar o APK pelo celular
1. No navegador, entre em github.com e crie um repositório (pode ser privado).
2. No repositório: **Add file → Upload files**, envie o `StudioPro.zip` (sem extrair) e confirme em **Commit changes**.
3. **Add file → Create new file**. No nome, digite `.github/workflows/build.yml`, cole o conteúdo do arquivo `build.yml` e confirme.
4. Abra a aba **Actions** e espere "Gerar APK" terminar.
5. Se ficar verde: na página do repositório, abra **Releases** e baixe `StudioPro.apk`.
6. Se ficar vermelho: abra a execução, baixe `log-do-erro` e envie ao Claude.

## Instalar
Toque no APK baixado, permita "instalar apps desconhecidos" para o navegador e confirme.

## Implementado (falta testar no aparelho)
- Importar vídeos, imagens e áudios
- Pré-visualização e reprodução; timeline com cursor, arraste e zoom
- Cortar (início/fim aqui ou controle deslizante), dividir, excluir, reordenar
- Duração de imagens
- Várias faixas de áudio sobrepostas, com volume por item e por clipe
- Textos e legendas manuais: cor, fonte, tamanho, posição, fundo, duração
- Formatos 9:16, 16:9, 1:1 e 4:5
- Desfazer/refazer e salvamento automático
- Exportação MP4 (H.264/H.265), 720p/1080p/4K conforme o aparelho, taxa de bits, progresso, cancelamento e galeria

## Ainda não implementado
Várias faixas de vídeo, imagem sobre o vídeo, transições, filtros, brilho/contraste/saturação/temperatura,
velocidade, zoom e enquadramento, gravação de narração, animações de legenda, legendas automáticas,
remoção de fundo, detecção de cenas e sugestões de corte.

## Limitações conhecidas
- Um projeto por vez.
- Pode haver uma pequena pausa na pré-visualização entre um clipe e outro.
- A exportação exige o app aberto.
- Volume vai de 0 a 100%.
- Se o arquivo original for apagado do aparelho, o clipe deixa de abrir.

## Observação
`app/studiopro.keystore` é uma chave de uso pessoal para que as atualizações instalem por cima.
Não use essa chave para publicar em loja.
