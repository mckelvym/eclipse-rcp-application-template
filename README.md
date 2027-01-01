# Eclipse RCP Application Template

## About

Eclipse RCP application template with a model-view-presenter structure, preferences and logging.

## Context

This repository has three Eclipse projects:

- [`template.app`](template.app): the template plug-in.
- [`guava`](guava): Guava 11.0.2 as a plug-in.
- [`org.apache.log4j`](org.apache.log4j): log4j 1.2.16 as a plug-in.

The template starts from the structure of [File Rename GUI](https://github.com/mckelvym/file-rename-gui) and adds items that a new application can use.

## Template

![The Application Template window](doc/eclipse-rcp-application-template.png)

The template has these parts:

- A model-view-presenter structure: [`models`](template.app/src/template/models), [`views`](template.app/src/template/views), [`presenters`](template.app/src/template/presenters) and [`managers`](template.app/src/template/managers). `TemplateView` has a button **Add files...** and a table that shows the paths of dropped files.
- [`constants/IConstants`](template.app/src/template/constants/IConstants.java): the plug-in ID, the version, the path of the log settings, tests for macOS and Linux, and the text of the file dialogs.
- [`preferences`](template.app/src/template/preferences): a preference key for the last folder of a file dialog.
- [`Activator`](template.app/src/template/Activator.java): it configures log4j from [`log4j.properties`](template.app/log4j.properties) if the file is in the plug-in. If not, it uses the basic log4j settings.
- A **File** menu with **Exit**, and a [`CHANGELOG.txt`](template.app/CHANGELOG.txt).

## Run the template on macOS

These steps use macOS on Apple silicon and the latest release of the [Eclipse platform](https://download.eclipse.org/eclipse/downloads/). Step 2 finds the latest release. Step 4 finds the Java version that this release needs.

Before you start, clone this repository. Do all the steps in the same terminal window.

1. Make an empty folder and go to it:

   ```sh
   mkdir template-run
   cd template-run
   ```

2. Find the name of the latest Eclipse release:

   ```sh
   ECLIPSE_BUILD=$(curl -s https://download.eclipse.org/eclipse/downloads/data.json | grep -oE 'R-[0-9.]+-[0-9]{12}' | head -1)
   ECLIPSE_VERSION=$(echo "$ECLIPSE_BUILD" | cut -d- -f2)
   echo "$ECLIPSE_BUILD"
   ```

3. Download the Eclipse platform and extract it:

   ```sh
   curl -L -O "https://download.eclipse.org/eclipse/downloads/drops4/$ECLIPSE_BUILD/eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   tar -xzf "eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   ```

4. Find the Java version that Eclipse needs, and find a JDK for it:

   ```sh
   ECLIPSE="$PWD/Eclipse.app/Contents/Eclipse"
   JAVA_VERSION=$(grep -o 'requiredJavaVersion=[0-9]*' "$ECLIPSE/eclipse.ini" | cut -d= -f2)
   JDK_HOME=$(/usr/libexec/java_home -v "$JAVA_VERSION+")
   JDK_VERSION=$("$JDK_HOME/bin/java" -XshowSettings:properties -version 2>&1 | awk -F' = ' '/java.specification.version/ {print $2}')
   echo "Eclipse needs Java $JAVA_VERSION. The JDK is version $JDK_VERSION: $JDK_HOME"
   ```

   The JDK version must be equal to or more than the Java version. If it is less, install a JDK of the necessary version, for example from [Amazon Corretto](https://aws.amazon.com/corretto/) or [Eclipse Temurin](https://adoptium.net/temurin/releases/). Then do this step again. If no applicable JDK is installed, `java_home` gives a different JDK and shows no error. If you extracted the JDK from a `.tar.gz` file, set `JDK_HOME` to its `Contents/Home` folder after this step.

5. Set `REPO` to the path of your clone:

   ```sh
   REPO=~/eclipse-rcp-application-template
   ```
6. Copy the bundles that the plug-in needs to the `dropins` folder of Eclipse:

   ```sh
   mkdir -p "$ECLIPSE/dropins"
   cp -R "$REPO/guava" "$REPO/org.apache.log4j" "$ECLIPSE/dropins/"
   ```

7. Compile the plug-in:

   ```sh
   PLUGIN="$REPO/template.app"
   ECLIPSE_JARS=$(find "$ECLIPSE/plugins" -name '*.jar' | tr '\n' ':')
   mkdir -p build/classes
   "$JDK_HOME/bin/javac" -nowarn -cp "$ECLIPSE_JARS:$(find "$REPO/guava" -name '*.jar' | tr '\n' ':'):$(find "$REPO/org.apache.log4j" -name '*.jar' | tr '\n' ':')" -d build/classes $(find "$PLUGIN/src" -name '*.java')
   ```

8. Make the plug-in jar and copy it to the `dropins` folder of Eclipse:

   ```sh
   (cd "$PLUGIN" && cp -R plugin.xml META-INF icons splash.bmp "$OLDPWD/build/classes/")
   (cd build/classes && "$JDK_HOME/bin/jar" cfm ../template.app_1.0.0.jar META-INF/MANIFEST.MF .)
   mkdir -p "$ECLIPSE/dropins"
   cp build/template.app_1.0.0.jar "$ECLIPSE/dropins/"
   ```

   The files in the jar are the files that `build.properties` of the plug-in names.

9. Start the template application:

   ```sh
   Eclipse.app/Contents/MacOS/eclipse -vm "$JDK_HOME/lib/libjli.dylib" -application template.app.application -product template.app.product -data "$PWD/workspace"
   ```

   Use the two options `-application` and `-product`. Without `-application`, Eclipse starts its own workbench.

10. If the window does not come to the front, click **Eclipse** in the Dock.

These steps were tested on macOS 26.7 with Eclipse 4.42 and Temurin JDK 25.0.5.

Known limitations:

- The product in `plugin.xml` names the application `template.application`, but the ID of the application is `template.app.application`. Thus step 9 gives the application ID with `-application`.
- The button **Add files...** does nothing.
- `build.properties` does not include `log4j.properties`, so the application uses the basic log4j settings.

## Credits

- The images in [`template.app/icons`](template.app/icons) and `splash.bmp` are from the Eclipse RCP application templates, under the Eclipse Public License.
