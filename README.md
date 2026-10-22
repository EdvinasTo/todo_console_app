# TODO programėlė (Kotlin, TUI)

Konsolinė TODO programa, leidžianti pridėti, pažymėti atliktas, ištrinti ir filtruoti užduotis. Papildomai palaikomi prioritetai (`!high`, `!medium`, `!low`), spalvos ir automatinis rūšiavimas.

## Paleidimas

```bash
./gradlew run
```

Jei Windows konsolėje lietuviškos raidės rodomos neteisingai, PowerShell terminale paleisk šias komandas ir bandyk dar kartą:

```powershell
chcp 65001
[Console]::InputEncoding = [System.Text.UTF8Encoding]::new()
[Console]::OutputEncoding = [System.Text.UTF8Encoding]::new()
$env:JAVA_TOOL_OPTIONS = "-Dfile.encoding=UTF-8"
./gradlew run
```

## Testai

```bash
./gradlew test
```

Uždarius programą, rodomas užduočių sąrašas, atliktų veiksmų skaičius ir programos veikimo trukmė.