# FXGL transition: recovered configuration and handoff

Reconstructed 28 November 2026 (Asia/Dhaka) from the previous transition
conversation. Workspace: `D:\JAVA GAME PROJECT\IICT-Hoop`; branch:
`chore/fxgl-stack-transition`, based on `289795c4950e586aeb3386aee6a2b4d8e2d788db`.
WS00 was already merged; this task does not repeat repository initialization.
No second repository copy or student gameplay code was created.

## Stack and compatibility decisions

- Preserve `edu.sust.iict:iict-hoop:0.1.0-SNAPSHOT`, Maven structure, UTF-8,
  Java compilation release 21, JUnit Jupiter 5.13.4, compiler plugin 3.14.1
  and Surefire 3.5.4. The only POM addition is FXGL 21.1 in compile scope.
- FXGL builds on JavaFX for UI and rendering. FXGL 21.1 supplies transitive
  JavaFX 21.0.1 base, graphics, controls, fxml and media dependencies. The
  recovery dependency tree selected one JavaFX version and Windows natives.
  Generic and platform-classified artifacts are expected companions.
- The [official FXGL table](https://github.com/AlmasB/FXGL/wiki) maps 21.1 to
  Java 21-24. Prefer Temurin 21 to match CI. A limited successful sample on
  JDK 25 does not establish comprehensive JDK 25 compatibility.
- The [21.1 release](https://github.com/AlmasB/FXGL/releases/tag/21.1) and
  [versioned README](https://github.com/AlmasB/FXGL/blob/21.1/README.md) identify
  the release and its Maven coordinates and Windows/Linux support. Maven Central
  publishes the [FXGL POM](https://repo.maven.apache.org/maven2/com/github/almasb/fxgl/21.1/fxgl-21.1.pom)
  and [parent POM](https://repo.maven.apache.org/maven2/com/github/almasb/fxgl-framework/21.1/fxgl-framework-21.1.pom).
  The resolved tree also includes Kotlin 1.8.10, Gluon Attach 4.0.17 and
  Jackson 2.14.2; no additional direct dependencies were introduced.
- Maven downloads JavaFX libraries and appropriate host natives. No separate
  JavaFX SDK, extra repository, JavaFX version override, hardcoded classifier
  or module descriptor is added. Linux CI must still verify the recovered POM.

## POM change explained line by line

```xml
<dependency>
    <groupId>com.github.almasb</groupId>
    <artifactId>fxgl</artifactId>
    <version>21.1</version>
</dependency>
```

1. `dependency` starts one Maven dependency declaration.
2. `groupId` identifies the published framework group.
3. `artifactId` selects the FXGL library and transitive framework components.
4. `version` pins 21.1 rather than selecting a changing snapshot.
5. The closing tag ends the declaration. No scope means compile scope, available
   to project compilation and runtime dependency use.

No fictional game main class, launch plugin, packaging plugin or new game module
is configured. Students still own responsibilities, relationships and contracts.
The shared design checkpoint in plan.md remains unfilled and requires both
students' agreement before relevant parallel implementation.

## Historical versus new evidence

On 27 November, the previous session resolved dependencies, passed the empty
project build and compiled/launched the official unrelated UI sample on JDK 25.
It observed Hello World, closed the window normally and received exit 0.
Those results are historical, recorded separately in review.md.

On 28 November, recovery repeated Java/Maven version checks and dependency tree
inspection with the new Maven path. The tree and `clean verify` exited 0.
The surviving external sample was freshly rebuilt with release 21, then its
Hello World window was newly observed and closed. `javafx:run` exited 0.
No Java or test source exists in the game repository, so its successful build
does not establish game compilation, tests, gameplay or runnable packaging.

New warnings were recorded rather than suppressed:

- Maven 3.10.2 reported six duplicate upstream profile IDs in
  `org.openjfx:javafx:21.0.1`, confirmed by `-X dependency:tree`. Profiles are
  linux-x86_64, linux-aarch64, macosx-x86_64, macosx-aarch64, windows-x86_64
  and windows-x86. Resolution/build still succeeded. No cache edits or
  speculative JavaFX upgrades were made.
- The Gluon repository's `.meta/prefixes.txt` lacked checksums for metadata
  integrity validation during resolution. Resolution succeeded; this message
  concerns repository metadata, not a claimed failed library download.
- On JDK 25, JavaFX warned about native access through System.load and
  deprecated Unsafe.allocateMemory. No critical sample error was observed.

Local JDK 21 execution, teammate checks, submission runtime, gameplay acceptance
and FXGL Linux CI remain UNVERIFIED. The existing CI is unchanged: ubuntu-latest,
Temurin 21, `mvn -B clean verify`, PRs into main and pushes to main. Historical
WS00 CI success predates FXGL. No headless graphical launch is added to CI.

## Current local tools and JDK 21 setup

Windows 11 amd64; Temurin 25.0.3+9; JAVA_HOME currently points to
`C:\Program Files\Eclipse Adoptium\jdk-25.0.3.9-hotspot`.
No JDK 21 was found in inspected Program Files Adoptium/Java or user .jdks
locations. This is not an exhaustive disk search. No installation or persistent
environment change was performed by this recovery.

Current Maven executable (use this path, not the former installation):

`D:\JAVA GAME PROJECT\Important packages\apache-maven-3.10.2-bin\apache-maven-3.10.2\bin\mvn.cmd`

Install Temurin 21 alongside 25 via the [Windows MSI instructions](https://adoptium.net/installation/windows/)
or [archive instructions](https://adoptium.net/installation/archives/). MSI can
configure JAVA_HOME/PATH; an extracted archive can be selected for a session.
Replace the placeholder path below with the actual JDK 21 directory:

```powershell
$env:JAVA_HOME = 'C:\path\to\your\jdk-21'
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
$taskMaven = 'D:\JAVA GAME PROJECT\Important packages\apache-maven-3.10.2-bin\apache-maven-3.10.2\bin\mvn.cmd'
Set-Location -LiteralPath 'D:\JAVA GAME PROJECT\IICT-Hoop'
java -version
& $taskMaven -version
& $taskMaven -B dependency:tree
& $taskMaven -B clean verify
git diff --check
git status
```

Confirm both version outputs say Java 21. In VS Code, use Java: Configure Java
Runtime for the project JDK; the Java extension's own runtime may differ.
Reopen terminals after persistent environment changes. Each student must verify
their own machine rather than share installed JDK/Maven directories.

## Re-run the official external sample

The surviving disposable exercise is located at:

`C:\Users\Lenovo\AppData\Local\Temp\fxgl-21.1-official-ui-7a2027e8193a47d38bc8faf26955f985`

Its source is the unmodified upstream [21.1 UISample.java](https://github.com/AlmasB/FXGL/blob/21.1/fxgl-samples/src/main/java/basics/UISample.java),
with upstream LICENSE preserved. Its independent Maven identity is
`example.compatibility:official-fxgl-ui:1.0`, with FXGL 21.1, release 21,
compiler plugin 3.14.1 and javafx-maven-plugin 0.0.8 configured with the actual
upstream `basics.UISample` entry point. It is not student-authored game code.

After setting `$taskMaven` and the chosen JAVA_HOME as above:

```powershell
$taskProbe = 'C:\Users\Lenovo\AppData\Local\Temp\fxgl-21.1-official-ui-7a2027e8193a47d38bc8faf26955f985'
Push-Location -LiteralPath $taskProbe
try {
    & $taskMaven -B clean compile
    if ($LASTEXITCODE -eq 0) { & $taskMaven -B javafx:run }
} finally {
    Pop-Location
}
```

Observe Hello World in the window, close it normally, and record JDK, OS,
warnings, exit code and date in review.md. JDK 21 execution remains UNVERIFIED
until actually repeated. If no desktop is available, record launch/render/shutdown
UNVERIFIED and stop; do not repeatedly try graphics in headless CI.

To reproduce the same disposable exercise on the teammate's machine, configure
their JDK/Maven paths and run the following outside the game checkout. This
downloads official educational code without creating a second game repository:

```powershell
$taskProbe = Join-Path $env:TEMP ('fxgl-21.1-official-ui-' + [guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Path "$taskProbe\src\main\java\basics" -Force | Out-Null
$taskUpstream = 'https://raw.githubusercontent.com/AlmasB/FXGL/21.1'
Invoke-WebRequest "$taskUpstream/fxgl-samples/src/main/java/basics/UISample.java" -OutFile "$taskProbe\src\main\java\basics\UISample.java"
Invoke-WebRequest "$taskUpstream/LICENSE" -OutFile "$taskProbe\LICENSE"
@'
<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  <groupId>example.compatibility</groupId><artifactId>official-fxgl-ui</artifactId><version>1.0</version>
  <properties><maven.compiler.release>21</maven.compiler.release><project.build.sourceEncoding>UTF-8</project.build.sourceEncoding></properties>
  <dependencies><dependency><groupId>com.github.almasb</groupId><artifactId>fxgl</artifactId><version>21.1</version></dependency></dependencies>
  <build><plugins>
    <plugin><groupId>org.apache.maven.plugins</groupId><artifactId>maven-compiler-plugin</artifactId><version>3.14.1</version></plugin>
    <plugin><groupId>org.openjfx</groupId><artifactId>javafx-maven-plugin</artifactId><version>0.0.8</version><configuration><mainClass>basics.UISample</mainClass></configuration></plugin>
  </plugins></build>
</project>
'@ | Set-Content -LiteralPath "$taskProbe\pom.xml" -Encoding utf8
Push-Location -LiteralPath $taskProbe
try {
    & $taskMaven -B clean compile
    if ($LASTEXITCODE -eq 0) { & $taskMaven -B javafx:run }
} finally {
    Pop-Location
}
```

Do not copy this sample into game source directories or represent it as student
implementation. Temporary files may disappear; this recipe preserves repeatability.

## Launch, packaging and next commands

The [OpenJFX Maven plugin](https://github.com/openjfx/javafx-maven-plugin)
supports modular/non-modular projects and arranges runtime module/class paths
for `javafx:run`. Version 0.0.8 worked for the external sample. Configure a game
launch only after students supply and approve their real entry point.

Current `mvn package` output has no game main class or bundled runtime libraries;
`java -jar` is not a playable-game command. Once student code exists, WS09 can
choose a JAR with runtime dependencies and a launch script, or a runtime image
through `javafx:jlink` if students choose modules and dependencies are linkable.
Native installers require target-OS builds and checking. No distribution option
is configured/verified yet. Do not copy the old FXGL-MavenGradle template's
Java 11 / FXGL 11.16 settings into this release-21 project.

Review the six-file diff, configure JDK 21 on both machines, repeat checks,
and complete the student-authored shared design checkpoint before implementation.
WS05 remains the required single-player gate before WS06 multiplayer.

After explicit student approval only, the recommended commands are:

```powershell
git diff --check
git add -- pom.xml README.md plan.md execute.md review.md docs/FXGL-transition.md
git commit -m "chore: restore FXGL transition and balanced workstreams"
git push -u origin chore/fxgl-stack-transition
```

These commands are recommendations, not executed actions. Review an authorized
PR's Linux CI before merging; build success does not prove graphical/gameplay
acceptance. This recovery stages, commits, pushes and merges nothing.
