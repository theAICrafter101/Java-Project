# Java Project

This repository contains a Java searching and sorting testbed. Its entry point is
`Main`, which provides a console menu for running search algorithms, sorting
algorithms, and a sorting performance benchmark.

## Requirements

- IntelliJ IDEA (Community Edition is sufficient)
- JDK 11 or later
- Git, if you plan to clone the repository

This is a plain Java project: it does not use Maven or Gradle and has no external
library dependencies.

## Get the project from GitHub

### Clone from IntelliJ IDEA

1. Start IntelliJ IDEA. From the welcome screen, choose **Get from VCS**. If a
   project is already open, choose **File > New > Project from Version Control**.
2. Select **Git** and enter the repository URL:

   ```text
   https://github.com/theAICrafter101/Java-Project.git
   ```

3. Choose a local directory for the project and click **Clone**.
4. If IntelliJ asks whether to trust or open the project, confirm.
5. Continue with [Configure and run in IntelliJ IDEA](#configure-and-run-in-intellij-idea).

### Clone from a terminal

Install Git, then run:

```bash
git clone https://github.com/theAICrafter101/Java-Project.git
cd Java-Project
```

In IntelliJ IDEA, choose **File > Open**, select the cloned `Java-Project`
directory, and open it as a project. Do not select only the `src` directory.
Continue with [Configure and run in IntelliJ IDEA](#configure-and-run-in-intellij-idea).

### Download a ZIP from GitHub

1. Open the [Java-Project repository](https://github.com/theAICrafter101/Java-Project)
   in a browser.
2. Click **Code > Download ZIP**, then extract the downloaded archive.
3. In IntelliJ IDEA, choose **File > Open** and select the extracted
   `Java-Project` folder.

The ZIP option does not include Git history and is not connected to the remote
repository. Use one of the clone options if you want to fetch updates or
contribute changes.

## Configure and run in IntelliJ IDEA

1. Make sure a JDK is installed. If you do not have one, install JDK 11 or later
   from a JDK distribution such as [Eclipse Temurin](https://adoptium.net/).
2. In IntelliJ IDEA, open **File > Project Structure** (or press
   **Ctrl+Alt+Shift+S** on Windows/Linux, **Cmd+;** on macOS).
3. Under **Project**, set **Project SDK** to the installed JDK. If it is not
   listed, use **Add SDK > JDK** and select the JDK installation directory.
   Set the language level to the SDK default or Java 11.
4. In the Project tool window, confirm the repository's `src` directory is
   recognized as a source directory. If it is not, right-click `src` and select
   **Mark Directory as > Sources Root**.
5. Open `src/Main.java`. Click the green run icon beside `main`, or right-click
   the file and choose **Run 'Main.main()'**.
6. Use the console menu to choose an operation. Enter `q` to exit.

If IntelliJ does not offer a run action, confirm that the project SDK is set and
that `src` is marked as a source root, then reopen `Main.java`.

## Build and run from a terminal (optional)

From the repository root, compile the Java sources and run the application:

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

On Windows Command Prompt, the equivalent compile command is:

```bat
mkdir out
javac -d out src\*.java
java -cp out Main
```

## Project layout

```text
src/
  Main.java                 Console application entry point
  SearchAlgorithms.java     Searching implementations
  SortAlgorithms.java       Sorting implementations
  ComparableItem.java       Comparable value used by the algorithms
  PerformanceBenchmark.java Sorting benchmark
```
