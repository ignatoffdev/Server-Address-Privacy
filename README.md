<p align="center">
  <img src="src/main/resources/assets/server-address-privacy/icon.png" width="128" height="128" alt="Server Address Privacy logo">
</p>

<h1 align="center">Server Address Privacy</h1>

<p align="center">A Fabric client mod that hides the server address in the Edit Server and Direct Connect screens behind an eye toggle.</p>

<p align="center"><a href="README_RU.md">Русская версия</a></p>

## Why

Minecraft shows a server's address in plain text when you open its settings, and Direct Connect shows the last address you typed. For streamers and content creators that means one click can put a server IP on screen or have the narrator read it out. This mod keeps the address masked until you reveal it yourself.

## Features

- **Masked by default.** The address field shows one `*` per character every time the Edit Server or Direct Connect screen opens.
- **Eye toggle.** The button next to the field shows and hides the real address. Text, cursor and selection are kept when you toggle.
- **Editing while hidden.** Typing, pasting, selecting and scrolling all work on the asterisks, and the cursor maps 1:1 to the real characters.
- **Narrator-safe.** While the address is masked, the narrator says "address hidden" instead of reading it.
- **Display only.** The saved address and the address you connect to are exactly what you typed.
- **No telemetry, no network calls.** The mod doesn't log anything.

The Add Server screen is the same vanilla screen as Edit Server, so it is masked as well.

<!--
## Screenshots

| Hidden | Shown |
|---|---|
| ![Hidden address](docs/screenshot-hidden.png) | ![Shown address](docs/screenshot-shown.png) |
-->

## Compatibility

- Fabric Loader, Minecraft 26.2 and 26.3 (one jar for both)
- Requires [Fabric API](https://modrinth.com/mod/fabric-api)
- Client only

## Installation

1. Download the jar from [Modrinth](https://modrinth.com/mod/serveraddressprivacy) or from [GitHub Releases](https://github.com/ignatoffdev/Server-Address-Privacy/releases).
2. Put it into your `mods` folder together with Fabric API.

## Known limitations

- Minecraft itself writes the server address to `latest.log` and the launcher console when connecting or when a server ping fails. Keep those out of frame.

## Building from source

Requires JDK 25.

```
./gradlew build
```

The mod jar is `build/libs/server-address-privacy-1.1.0+mc26.2-26.3.jar`. The `-sources.jar` next to it contains only the source code.

## License

[MIT](LICENSE)
