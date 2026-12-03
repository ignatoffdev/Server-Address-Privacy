# Server Address Privacy

Hides the server address in the **Edit Server** and **Direct Connect** screens behind an eye toggle, so a real IP doesn't end up on stream, in a recording or in the narrator's voice.

## Why

Opening a server's settings in Minecraft shows its address in plain text. Direct Connect shows the last address you typed there. If you stream or record, one click on "Edit" or "Direct Connection" is enough to put your server's IP in front of everyone watching. This mod keeps the address masked until you deliberately reveal it.

## How to use

- Open **Multiplayer → select a server → Edit**, or **Multiplayer → Direct Connection**. The address field shows one `*` for every character, and the button next to it shows a closed eye.
- Click the **eye** to show the real address. Click it again to hide it. The text, cursor and selection stay where they were, so you can reveal, fix a typo and hide again.
- You can edit the address while it is hidden. Typing, pasting, selecting and scrolling a long address all work on the asterisks, one `*` per real character.
- The narrator says "address hidden" instead of reading the address while it is masked. With the address shown, narration is the same as in vanilla.
- Every time the screen opens, the address starts hidden. The toggle state is not saved.
- Only the display changes. The saved address and the address you connect to are exactly what you typed.
- **Add Server** uses the same vanilla screen, so it gets the same mask and eye button.

## Compatibility

- Fabric, Minecraft **26.2** and **26.3**, one file for both
- Requires **Fabric API**
- Client only, not needed on servers

## Privacy

No telemetry, no network calls. The mod doesn't write anything to the log.

## Known limitations

- Minecraft itself writes the address to the game log (`latest.log` and the launcher console) when you connect or when a server ping fails. Keep the log and the launcher console out of frame.

## License

MIT. Source code and issue tracker: [GitHub](https://github.com/ignatoffdev/Server-Address-Privacy).
