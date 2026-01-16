~/DigitalLibrary/AppLibrary/src/
└── main/
    └── java/
        └── com/
            └── digitallibrary/
                └── applibrary/
                    ├── app/
                    │   └── LibraryConsoleApp.java
                    ├── domain/
                    │   └── model/
                    │       └── Book.java
                    ├── features/
                    │   ├── activity/
                    │   │   └── ActivityStack.java
                    │   ├── borrow/
                    │   │   └── BorrowingHistory.java
                    │   ├── catalog/
                    │   │   └── BookCatalog.java
                    │   ├── search/
                    │   │   ├── BookSearch.java
                    │   │   └── SearchField.java
                    │   └── sort/
                    │       ├── BookComparators.java
                    │       ├── BookSorter.java
                    │       ├── SortAlgorithm.java
                    │       └── SortField.java
                    └── util/
                        └── ConsoleIO.java   (optionnel, mais conseillé)
└── test/
    └── java/
        └── com/
            └── digitallibrary/
                └── applibrary/
                    ├── features/
                    │   ├── catalog/
                    │   │   └── BookCatalogTest.java
                    │   ├── search/
                    │   │   └── BookSearchTest.java
                    │   └── sort/
                    │       └── BookSorterTest.java
                    └── TestDataFactory.java


Commandes “universelles”

# AppLibrary — Digital Library (Console)

Projet Java (sans Gradle/Maven) pour gérer une mini-bibliothèque en console :
- Gestion des livres (ajout / suppression / mise à jour) via tableau
- Recherche (linéaire + binaire avec précondition “tableau trié”)
- Tri (bubble / selection / quick) par titre / auteur / année
- Historique des emprunts (liste chaînée)
- Activités récentes (pile)
- Tests JUnit 5

---

## 1) Prérequis (simple utilisateur)

- Java installé (JDK 11+ recommandé, JDK 17 idéal)
- Linux/macOS/WSL (ou Windows avec adaptations)
- `curl` ou `wget` (uniquement si tu veux télécharger JUnit)

Vérifier Java :
```bash
java -version
javac -version

Lancer l’application (console)

cd ~/DigitalLibrary/AppLibrary (chemin a adapter a votre configuration)

mkdir -p out/main
find src/main/java -name "*.java" > sources_main.txt
javac -Xlint:all -Werror -d out/main @sources_main.txt

java -cp out/main com.digitallibrary.applibrary.app.LibraryConsoleApp

Installer JUnit 5 (si absent)

cd ~/DigitalLibrary/AppLibrary
mkdir -p tools

curl -L --fail -o tools/junit-platform-console-standalone-1.10.2.jar \
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar

Vérification :

ls -lh tools/junit-platform-console-standalone-1.10.2.jar

Compiler et exécuter les tests JUnit 5

cd ~/DigitalLibrary/AppLibrary
JUNIT_JAR=tools/junit-platform-console-standalone-1.10.2.jar

mkdir -p out/main out/test
find src/main/java -name "*.java" > sources_main.txt
find src/test/java -name "*.java" > sources_test.txt

javac -Xlint:all -Werror -d out/main @sources_main.txt

javac -Xlint:all -Werror \
  -cp "$JUNIT_JAR:out/main" \
  -d out/test @sources_test.txt

java -jar "$JUNIT_JAR" execute \
  --class-path "out/main:out/test" \
  --scan-class-path

Nettoyage (revenir à un projet clean)

cd ~/DigitalLibrary/AppLibrary
rm -rf out
rm -f sources_main.txt sources_test.txt

Enjoy your projet