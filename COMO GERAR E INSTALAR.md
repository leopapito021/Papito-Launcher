# Papito Launcher: como gerar e instalar

Tela inicial personalizada para a central +Vision 8970CP (Android), com assistente de voz em português.

## O que o launcher faz

- Tela inicial com o Papito, relógio, 8 ícones grandes e barra de música.
- **Botão "Fala, Papito!"** (ou toque no próprio personagem) para dar comandos de voz:
  - "abre o Waze", "abre o YouTube", "liga o rádio", "abre as configurações"
  - "toca Legião Urbana", "toca Raça Negra no Spotify", "coloca Henrique e Juliano no YouTube"
  - "pausa", "próxima", "volta", "continua"
  - "aumenta o volume", "abaixa o som", "mudo"
  - "me leva pra casa", "navegar para Shopping Ibirapuera", "como chegar no aeroporto"
  - "ligar para Maria" (abre o telefone do Bluetooth)
  - "que horas são", "bom dia", "valeu"
- O assistente responde falando.
- **Segure qualquer ícone** para escolher qual app ele abre (cada central chinesa usa nomes diferentes para o rádio, o Bluetooth etc.).
- Botão de grade (ao lado do microfone) mostra todos os apps.

## Parte 1: gerar o APK (pelo GitHub, de graça)

1. Crie uma conta em **github.com**, se ainda não tiver.
2. Clique em **+** (canto superior direito) > **New repository**.
   Nome: `papito-launcher`. Deixe como **Private** e clique em **Create repository**.
3. Na página do repositório, clique em **uploading an existing file**.
4. Descompacte o `PapitoLauncher.zip` no computador, abra a pasta `PapitoLauncher`,
   selecione **tudo o que está dentro dela** e arraste para a página do GitHub. Depois clique em **Commit changes**.
   > A pasta `.github` é oculta no Mac. Se ela não subir, veja o passo extra no fim deste guia.
5. Vá na aba **Actions**. Vai aparecer "Gerar APK" rodando (bolinha amarela). Espere uns 3 a 5 minutos até ficar verde ✅.
6. Clique na execução verde e, lá embaixo, em **Artifacts**, baixe o **PapitoLauncher-apk**.
   Ele vem num .zip: descompacte e você terá o arquivo **app-debug.apk**.

## Parte 2: instalar na central

1. Copie o `app-debug.apk` para um pendrive e conecte na central.
2. Abra o gerenciador de arquivos da central, toque no APK e instale.
   Se pedir, permita **instalar apps de fontes desconhecidas**.
3. Aperte o botão **Home**. Quando perguntar qual tela inicial usar, escolha **Papito Launcher** > **Sempre**.
   - Se não perguntar: Configurações > Apps > Apps padrão > **App de tela inicial** > Papito Launcher.
   - Em algumas centrais essa opção fica nas configurações de fábrica (senha 8888, 1234 ou 0000), em "Launcher" ou "Tela inicial".
4. Primeiro uso:
   - Toque em **Fala, Papito!** e permita o **microfone**.
   - Toque na **barra de música** e ative o "Papito Launcher (barra de música)" para mostrar a música e a capa.
   - Toque em cada ícone. Se algum abrir o app errado (ou perguntar), escolha o certo. Para trocar depois, é só segurar o ícone.

## Requisitos da voz

- **Internet na central** (roteador do celular ou Wi-Fi). O reconhecimento é o do Google.
- **App Google** instalado e atualizado pela Play Store. Para a voz responder, o **Speech Services by Google** (Serviços de voz do Google) também precisa estar instalado.
- Microfone da central ligado. Se a central tiver um microfone externo, deixe-o perto do motorista.
- Para "toca X no Spotify", o Spotify precisa estar instalado e logado.

## Passo extra: se a pasta .github não subiu

No GitHub, aba **Actions** > **set up a workflow yourself**. Apague o que aparecer, cole o conteúdo do arquivo
`.github/workflows/gerar-apk.yml` (abra com o Bloco de Notas) e clique em **Commit changes**. O APK começa a ser gerado na hora.

## Alternativa: Android Studio

Se preferir, abra a pasta `PapitoLauncher` no Android Studio e use **Build > Build APK(s)**.
