# LFGame

Historisches Android-Spiel in Java. Das Android-Studio-Projekt liegt in `LFGame/`. Seine Gradle-Konfiguration verwendet das Android SDK 30 und Android Gradle Plugin 4.1.2.

## Codeprüfung

GitHub Actions analysiert den Java-Quellcode mit CodeQL bei Pull Requests gegen `master`, nach Pushes auf `master` und einmal pro Woche. Die Analyse verwendet den Java-Modus ohne Build. Die Ergebnisse stehen in GitHub unter **Security → Code scanning**. Ein APK-Build und die Veröffentlichung erfolgen separat.
