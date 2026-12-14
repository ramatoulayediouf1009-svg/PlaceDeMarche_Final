# Ouverture dans Visual Studio Code

1. Décompressez `PlaceDeMarche_Final.zip` dans un dossier de travail.
2. Ouvrez ce dossier (celui qui contient `pom.xml`) avec **Fichier > Ouvrir un dossier**.
3. Vérifiez `java -version` (17 ou plus) et `mvn -version`.
4. Créez la base en exécutant `database/schema.sql`, puis `database/data.sql` dans MySQL.
5. Configurez `src/main/resources/config.properties`.
6. Dans le terminal VS Code, lancez `mvn clean test`, puis `mvn javafx:run`.

Si Maven ou le JDK n'est pas reconnu, installez-les et redémarrez VS Code. Les extensions recommandées sont Extension Pack for Java et JavaFX Support.
