# Huntera Multi-Login

App Android (WebView) para rodar até 4 contas do https://huntera.com.br/
ao mesmo tempo no celular, cada uma com login salvo e isolado das outras.

## Como funciona o isolamento de conta

O WebView do Android guarda cookies/localStorage por *processo* (cada
processo do app tem seu próprio diretório de dados de WebView). Então:

- `MainActivity` roda no processo principal e só mostra os 4 botões.
- Cada conta abre uma Activity (`ProfileActivity`, `ProfileActivity2`,
  `ProfileActivity3`, `ProfileActivity4`) declarada no `AndroidManifest.xml`
  com um `android:process` diferente (`:acc1`, `:acc2`, `:acc3`, `:acc4`).
- `HunteraApp` (a classe `Application`) roda uma vez por processo e, assim
  que o processo sobe, chama `WebView.setDataDirectorySuffix(<nome do processo>)`
  **antes** de qualquer WebView ser criada — isso dá a cada conta seu
  próprio cookie jar / localStorage / IndexedDB, totalmente separado.
- Resultado prático: você loga a Conta 1, fecha o app, abre de novo e ela
  continua logada — e a Conta 2 nunca vê os cookies da Conta 1.

## Otimizações de leveza

- WebView nativo do sistema (não embute um Chromium próprio, como fariam
  soluções tipo Electron) — é o motor mais leve possível no Android.
- Só a conta que está em primeiro plano fica ativa; ao sair de uma tela,
  `onPause()` pausa o WebView e os timers de JS daquela conta.
- `destroy()` libera a WebView completamente quando a Activity fecha.
- User-Agent de desktop + `useWideViewPort`/`loadWithOverviewMode` para o
  Huntera (feito pra tela de PC) renderizar certo e caber na tela do
  celular, em vez de abrir uma versão mobile truncada.

## Build sem instalar nada (APK pronto via GitHub Actions)

O projeto já vem com `.github/workflows/build-apk.yml`. Se você não quiser
instalar Android Studio/SDK na sua máquina:

1. Crie um repositório no GitHub (pode ser privado) e suba esta pasta nele
   (`git init`, `git add .`, `git commit -m "huntera multi-login"`,
   `git remote add origin <seu-repo>`, `git push -u origin main`).
2. Vá na aba **Actions** do repositório — o workflow "Build Huntera
   Multi-Login APK" roda sozinho a cada push (ou clique em "Run workflow"
   pra disparar na hora).
3. Quando terminar (ícone verde), abra a run e baixe o artefato
   **huntera-multi-login-debug-apk** — é um zip com o `app-debug.apk`
   dentro, pronto pra instalar no celular.
4. No celular, ative "instalar de fontes desconhecidas" pra esse APK
   (é normal, já que é um build de debug não assinado pela Play Store).

## Build local (alternativa)

Pré-requisitos: Android Studio (Hedgehog+) ou `gradle` + Android SDK
(API 34) instalados.

```bash
# pela linha de comando, dentro da pasta do projeto:
./gradlew assembleDebug
# APK gerado em: app/build/outputs/apk/debug/app-debug.apk
```

Ou abra a pasta no Android Studio e rode em um dispositivo/emulador
(botão Run ▶). Não há wrapper do gradle incluído neste zip — se não for
usar o Android Studio, rode `gradle wrapper` uma vez primeiro para gerar
`gradlew`.

## Ajustes que você provavelmente vai querer fazer

- **Ícone do app**: não incluí nenhum (`mipmap/ic_launcher`); adicione o
  seu em Android Studio (botão direito em `res` → New → Image Asset).
- **Nomes das contas**: hoje são fixos ("Conta 1"..."Conta 4") — dá pra
  trocar por um campo de texto editável salvo em `SharedPreferences`.
- **Mais de 4 contas**: cada conta a mais precisa de uma nova Activity +
  entrada no Manifest com um `android:process` novo (o padrão de código
  é sempre o mesmo, só copiar).
