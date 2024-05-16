# Bug Reports

This reproduces the bug for https://youtrack.jetbrains.com/issue/SCL-22551/Impossible-to-evaluate-expressions-when-remote-debugging-sbt.

## Steps to Reproduce

1. Start sbt:

   ```shell
   sbt --jvm-debug 5005
   ```

1. Download the sbt build dependency source files:

   ```sbt
   updateSbtClassifiers
   ```

1. Open IntelliJ IDEA
1. Import as BSP project
1. Create a new Remote JVM Debug configuration
1. Run the debug configuration
1. Put a breakpoint in [build.sbt]() on line #7.

   > 🐛 Bug 1 - The breakpoint cannot be hit. It says:
   > 
   > > Breakpoint does not belong to any class

1. Ctrl + Click on `asJson` to go through to the implementation (`io.circe.syntax.EncoderOps#asJson`)

   > 🐛 Bug 2 - There are no sources attached despite having retrieved them in an earlier step.

1. Click "Choose Sources..."
1. Select `circe-core_2.12-0.14.1-sources.jar`
1. Click "Yes" when asked to attach as sources.

   > 🐛 Bug 3 - Why does it say that IDEA cannot determine what kind of files the chosen items contain?

1. Put a breakpoint in `io.circe.syntax.EncoderOps#asJson` which contains:

   ```scala
       final def asJson(implicit encoder: Encoder[A]): Json = encoder(value)
   ```

1. In sbt run:

   ```sbt
   foo
   ```
   
1. The debugger should stop on the breakpoint
1. Evaluate the Scala expression:

   ```scala
   value.map(_.trim)
   ```

   > 🐛 Bug 4 - It fails with:
   > 
   > > Error during classes definition:
   > >  org.jetbrains.plugins.scala.project.package$ScalaSdkNotConfiguredException: No Scala SDK configured for module: bug-reports-build: org.jetbrains.plugins.scala.project.package$ScalaSdkNotConfiguredException : No Scala SDK configured for module: bug-reports-build
   > 
   > The `bug-reports-build` module should have a Scala 2.12 SDK added to it, but it doesn't.
   > Adding one manually makes no difference.

1. Evaluate the Java expression:

   ```java
   value.map(x -> x.trim())
   ```

   > 🐛 Bug 5 - It fails with:
   >
   > > Lambdas evaluation is not supported
   >
   > The `bug-reports-build` has the language level set to 21, so it definitely should support lambdas.
