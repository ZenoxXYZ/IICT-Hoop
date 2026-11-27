# FXGL transition: final Java 25 / FXGL 25 alignment

Reconstructed 28 November 2026 (Asia/Dhaka) from the previous transition
conversation. Workspace: `D:\JAVA GAME PROJECT\IICT-Hoop`; branch:
`chore/fxgl-stack-transition`, based on `289795c4950e586aeb3386aee6a2b4d8e2d788db`.
WS00 was already merged; this task does not repeat repository initialization.
No second repository copy or student gameplay code was created.

Final alignment, later on 28 November: the recovered transition is committed as
e63fc8d. This working tree retains the six pre-existing unstaged changes,
including the requested release-25 compiler and Temurin-25 CI changes, and
updates the framework to stable FXGL 25. The sections below describe the current
configuration; earlier verification remains explicitly historical.

## Stack and compatibility decisions

- Preserve `edu.sust.iict:iict-hoop:0.1.0-SNAPSHOT`, Maven structure, UTF-8,
  Java compilation release 25, JUnit Jupiter 5.13.4, compiler plugin 3.14.1
  and Surefire 3.5.4. The framework dependency is FXGL 25 in compile scope.
- FXGL builds on JavaFX for UI and rendering. FXGL 25 supplies transitive
  JavaFX 25.0.1 base, graphics, controls, fxml and media dependencies. The
  final alignment tree selects one JavaFX version and Windows natives.
  Generic and platform-classified artifacts are expected companions.
- The [official stable FXGL 25 release](https://github.com/AlmasB/FXGL/releases/tag/25)
  sets Java 25 and JavaFX 25.0.1 as its baseline. This matches the installed JDK
  25 and replaces the earlier FXGL 21.1 / JavaFX 21.0.1 choice.
- Before editing the POM, the published [FXGL 25 POM](https://repo.maven.apache.org/maven2/com/github/almasb/fxgl/25/fxgl-25.pom)
  returned HTTP 200 and identified fxgl inheriting group/version from
  com.github.almasb:fxgl-framework:25. Its [published parent](https://repo.maven.apache.org/maven2/com/github/almasb/fxgl-framework/25/fxgl-framework-25.pom)
  specifies source 25 and JavaFX 25.0.1. Maven then resolved the actual libraries.
  The tree also selects Kotlin 2.3.0, Gluon Attach 4.0.24 and Jackson 2.19.4.
  No additional direct dependencies were introduced.
- Maven downloads JavaFX libraries and appropriate host natives. No separate
  JavaFX SDK, extra repository, JavaFX version override, hardcoded classifier
  or module descriptor is added. Linux CI must still verify this exact alignment.

## POM change explained line by line

```xml
<dependency>
    <groupId>com.github.almasb</groupId>
    <artifactId>fxgl</artifactId>
    <version>25</version>
</dependency>
```

1. `dependency` starts one Maven dependency declaration.
2. `groupId` identifies the published framework group.
3. `artifactId` selects the FXGL library and transitive framework components.
4. `version` pins stable 25 rather than selecting a changing snapshot.
5. The closing tag ends the declaration. No scope means compile scope, available
   to project compilation and runtime dependency use.

The pre-existing `maven.compiler.release=25` is preserved: it selects Java 25
language/API and bytecode targets. The pre-existing CI name and `java-version`
remain Temurin 25. Compiler 3.14.1, Surefire 3.5.4 and JUnit 5.13.4 remain intact.

No fictional game main class, launch plugin, packaging plugin or new game module
is configured. Students still own responsibilities, relationships and contracts.
The shared design checkpoint in plan.md remains unfilled and requires both
students' agreement before relevant parallel implementation.

## Historical versus new evidence

On 27 November, the FXGL 21.1 session resolved dependencies, passed the empty
project build and compiled/launched the official unrelated UI sample on JDK 25.
It observed Hello World, closed the window normally and received exit 0.
Those results are historical, recorded separately in review.md.

Earlier on 28 November, FXGL 21.1 recovery repeated Java/Maven version checks and dependency tree
inspection with the new Maven path. The tree and `clean verify` exited 0.
The surviving external sample was freshly rebuilt with release 21, then its
Hello World window was newly observed and closed. `javafx:run` exited 0.
No Java or test source exists in the game repository, so its successful build
does not establish game compilation, tests, gameplay or runnable packaging.

Historical recovery warnings were recorded rather than suppressed:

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

The historical JDK 21, teammate, submission-runtime, gameplay and FXGL Linux CI
checks were UNVERIFIED at recovery. CI is now configured for ubuntu-latest,
Temurin 25 and `mvn -B clean verify`, for PRs into main and pushes to main.
Historical WS00 CI success predates FXGL; it proves no FXGL runtime or gameplay
acceptance. A Java 25 workflow result still needs to be observed. No headless
graphical launch is added to CI.

Final FXGL 25 alignment checks, separately executed later on 28 November:

- Maven 3.10.2 on Temurin 25.0.3 resolved FXGL component modules at 25 and
  selected every JavaFX artifact at 25.0.1. `clean verify` exited 0 at 04:42:20
  Asia/Dhaka. No game/test sources exist; the JAR remains placeholder-only.
- Verbose tree inspection identified Gluon Attach 4.0.24 requests for JavaFX
  graphics 20.0.2, all omitted for conflict with selected 25.0.1. No mixed JavaFX
  versions remain in the selected tree. Debug inspection traced six nonfatal
  duplicate-profile warnings to the omitted upstream JavaFX 20.0.2 metadata.
  No override or exclusion is needed for the observed successful resolution.
- The official tag-25 UISample was downloaded unchanged with LICENSE to a new
  external temporary exercise. One source compiled with release 25 at 04:42:24.
  The actual window showed Hello World; Close ended `javafx:run` with exit 0 at
  04:43:04. Engine output identified FXGL 25 / JavaFX 25.0.1 / Java 25.0.3.
- A JavaFX `System.load` native-access warning occurred. No critical error or
  Unsafe deprecation warning was observed during this run. Native-access options
  can be reviewed when students supply their actual launch configuration;
  no speculative game launcher is introduced here.
- Teammate validation, submission environment, actual game behavior and matching
  Java 25 / FXGL 25 Linux CI remain UNVERIFIED. Prior CI/sample results do not
  establish these checks. review.md records the separate executions.

## Current local tools and JDK 25 setup

Windows 11 amd64; Temurin 25.0.3+9; JAVA_HOME currently points to
`C:\Program Files\Eclipse Adoptium\jdk-25.0.3.9-hotspot`.
This is the required target JDK. No additional JDK installation is needed for
the Java 25 upgrade.

Current Maven executable (use this path, not the former installation):

`D:\JAVA GAME PROJECT\Important packages\apache-maven-3.10.2-bin\apache-maven-3.10.2\bin\mvn.cmd`

Confirm Maven uses Temurin 25 and that the Java compiler release is configured
as 25:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-25.0.3.9-hotspot'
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

Confirm both version outputs say Java 25. In VS Code, use Java: Configure Java
Runtime for the project JDK; the Java extension's own runtime may differ.
Reopen terminals after persistent environment changes. Each student must verify
their own machine rather than share installed JDK/Maven directories.

## Re-run the official external sample

The newly verified FXGL 25 disposable exercise is located at:

`C:\Users\Lenovo\AppData\Local\Temp\fxgl-25-official-ui-c54f30413be440819d8c09fe9f26c59b`

Its source is the unmodified upstream [25 UISample.java](https://github.com/AlmasB/FXGL/blob/25/fxgl-samples/src/main/java/basics/UISample.java),
with upstream LICENSE preserved. Its independent Maven identity is
`example.compatibility:official-fxgl-ui:1.0`, with FXGL 25, release 25,
compiler plugin 3.14.1 and javafx-maven-plugin 0.0.8 configured with the actual
upstream `basics.UISample` entry point. It is not student-authored game code.

After setting `$taskMaven` and the chosen JAVA_HOME as above:

```powershell
$taskProbe = 'C:\Users\Lenovo\AppData\Local\Temp\fxgl-25-official-ui-c54f30413be440819d8c09fe9f26c59b'
Push-Location -LiteralPath $taskProbe
try {
    & $taskMaven -B clean compile
    if ($LASTEXITCODE -eq 0) { & $taskMaven -B javafx:run }
} finally {
    Pop-Location
}
```

Observe Hello World in the window, close it normally, and record JDK, OS,
warnings, exit code and date in review.md. This sample was compiled with release
25 and observed on JDK 25. Full game behavior remains UNVERIFIED until students
implement and exercise it. If no desktop is available, record launch/render/shutdown
UNVERIFIED and stop; do not repeatedly try graphics in headless CI.

To reproduce the same disposable exercise on the teammate's machine, configure
their JDK/Maven paths and run the following outside the game checkout. This
downloads official educational code without creating a second game repository:

```powershell
$taskProbe = Join-Path $env:TEMP ('fxgl-25-official-ui-' + [guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Path "$taskProbe\src\main\java\basics" -Force | Out-Null
$taskUpstream = 'https://raw.githubusercontent.com/AlmasB/FXGL/25'
Invoke-WebRequest "$taskUpstream/fxgl-samples/src/main/java/basics/UISample.java" -OutFile "$taskProbe\src\main\java\basics\UISample.java"
Invoke-WebRequest "$taskUpstream/LICENSE" -OutFile "$taskProbe\LICENSE"
@'
<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  <groupId>example.compatibility</groupId><artifactId>official-fxgl-ui</artifactId><version>1.0</version>
  <properties><maven.compiler.release>25</maven.compiler.release><project.build.sourceEncoding>UTF-8</project.build.sourceEncoding></properties>
  <dependencies><dependency><groupId>com.github.almasb</groupId><artifactId>fxgl</artifactId><version>25</version></dependency></dependencies>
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
Java 11 / FXGL 11.16 settings into this release-25 project.

Review the upgrade diff, configure JDK 25 on both machines, repeat checks,
and complete the student-authored shared design checkpoint before implementation.
WS05 remains the required single-player gate before WS06 multiplayer.

After explicit student approval only, the recommended commands are:

```powershell
git diff --check
git add -- pom.xml .github/workflows/ci.yml README.md plan.md execute.md review.md docs/FXGL-transition.md
git commit -m "chore: align Java 25 and stable FXGL 25"
git push -u origin chore/fxgl-stack-transition
```

These commands are recommendations, not executed actions. Review an authorized
PR's Linux CI before merging; build success does not prove graphical/gameplay
acceptance. This alignment stages, commits, pushes and merges nothing.
