# ChronoPro – application Android

Projet Android Studio qui embarque ton fichier `ChronoPro.html` (inchangé, dans `app/src/main/assets/index.html`) dans une WebView.

## Générer l'APK
1. Installe **Android Studio** (version récente, JDK 17 inclus).
2. `File > Open` → choisis ce dossier. Attends la fin de la synchro Gradle (internet requis : il télécharge aussi Tailwind, Lucide et ExcelJS dans `assets/libs/` pour un fonctionnement 100 % hors-ligne).
3. Téléphone branché en mode développeur → bouton ▶ **Run**, ou `Build > Build Bundle(s) / APK(s) > Build APK(s)`.
4. Pour distribuer : `Build > Generate Signed Bundle / APK`.

## Ce que fait l'appli
- Stockage local conservé (localStorage + IndexedDB) – la sauvegarde `.json` de ChronoPro reste utile avant désinstallation.
- Export Excel et copie `.json` → enregistrés dans le dossier **Téléchargements**.
- Restauration `.json` via le sélecteur de fichiers Android.
- Bouton GPS : demande l'autorisation de localisation.
- Android 10 minimum (minSdk 29).

## Avec GitHub (sans Android Studio)
1. Crée un dépôt GitHub et envoie-y **tout le contenu** de ce dossier (dossier `.github` compris).
2. Onglet **Actions** → workflow **Build APK** (il se lance à chaque push, ou via *Run workflow*).
3. Une fois terminé (~3-5 min), ouvre l'exécution et télécharge l'artefact **ChronoPro-apk** (zip contenant `app-debug.apk`).
4. Installe l'APK sur le téléphone (autoriser les sources inconnues).
