# WelcomeMessage

A lightweight Java plugin for Paper that provides configurable first-join, returning-player, and quit messages with MiniMessage support.

Developed by **CodeWake Studio**.

## Features

- Custom welcome messages for first-time players.
- Custom welcome-back messages for returning players.
- Custom server-wide quit messages.
- Independent toggles for each message.
- MiniMessage support for colors, gradients, and text formatting.
- Built-in `%player%` placeholder.

## Installation

1. Place the compiled plugin JAR in your server's `plugins` folder.
2. Start the server to generate the configuration file.
3. Open `plugins/WelcomeMessage/config.yml`.
4. Customize your messages and restart the server to apply your changes.

## Configuration

```yaml
joinEnabled: true
JoinMessage: "<green>Welcome back to ServerName, <gold>%player%</gold>!"

firstJoinEnabled: true
FirstJoinMessage: "<green>Welcome to ServerName, <gold>%player%</gold>!"

quitEnabled: true
QuitMessage: "<red>Goodbye from ServerName, <gray>%player%</gray>!"
```

Set any toggle to `false` to disable its message. Disabling the quit message also suppresses the default Minecraft quit message.

Welcome messages are sent privately to the joining player. Quit messages are displayed server-wide.

## Placeholders

| Placeholder | Description |
| --- | --- |
| `%player%` | The player's Minecraft username. |

## MiniMessage Formatting

| Format | Example |
| --- | --- |
| Color | `<green>Welcome!</green>` |
| Hex color | `<#55AAFF>Welcome!</#55AAFF>` |
| Bold | `<bold>Welcome!</bold>` |
| Italic | `<italic>Welcome!</italic>` |
| Gradient | `<gradient:#00AAFF:#AA00FF>Welcome!</gradient>` |
| Rainbow | `<rainbow>Welcome!</rainbow>` |

Preview your messages using the [MiniMessage Viewer](https://minimessage.papermc.io/).

## Requirements

- A Paper Minecraft server.
- A Java version compatible with your Paper server and the plugin build.

## Support

Report bugs and submit suggestions through the Issues tab of this repository.

---
**CodeWake Studio**
