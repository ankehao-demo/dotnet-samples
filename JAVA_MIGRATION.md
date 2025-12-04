# VB.NET to Java Migration Guide

This document describes the migration of VB.NET sample projects to Java equivalents.

## Overview

Five VB.NET projects have been migrated to Java 17, using Maven for build management and JUnit 5 for testing. The migrations preserve the original functionality while adapting to Java idioms and frameworks.

## Migrated Projects

### 1. Cyrillic to Latin Transliteration

**Location**: `core/encoding/cyrillic-to-latin/java/`

**Original**: VB.NET console application using custom EncoderFallback for character transliteration.

**Java Implementation**: Uses a static transliteration method with HashMap for character mapping.

**Key Mappings**:

- `EncoderFallback` -> Custom `CharsetEncoder` extension
- `Dictionary(Of Char, String)` -> `Map<Character, String>`
- `ChrW()` -> Unicode escape sequences (`'\u0410'`)

**Build and Run**:

```bash
cd core/encoding/cyrillic-to-latin/java
mvn compile
mvn exec:java -Dexec.mainClass="encoding.ConsoleModule" -Dexec.args="input.txt output.txt"
```

### 2. MEF Simple Calculator

**Location**: `mef/simple-calculator/java/`

**Original**: VB.NET application using Managed Extensibility Framework (MEF) for plugin architecture.

**Java Implementation**: Uses Java ServiceLoader for plugin discovery, providing similar extensibility.

**Key Mappings**:

- `System.ComponentModel.Composition` -> `java.util.ServiceLoader`
- `Export` attribute -> ServiceLoader provider configuration
- `ImportMany` -> `ServiceLoader.load()`
- VB.NET Module -> Java static class

**Build and Run**:

```bash
cd mef/simple-calculator/java
mvn compile
mvn exec:java -Dexec.mainClass="calculator.Program"
```

### 3. Orleans VB Hello World

**Location**: `orleans/VBHelloWorld/java/`

**Original**: VB.NET distributed application using Orleans actor framework.

**Java Implementation**: Simplified actor-like pattern using CompletableFuture and a grain factory.

**Key Mappings**:

- `Orleans.IGrainWithIntegerKey` -> Custom `IHelloGrain` interface
- `Task(Of String)` -> `CompletableFuture<String>`
- Orleans grain activation -> `GrainFactory.getGrain(key)`
- `Inherits Grain` -> Simple class implementation

**Build and Run**:

```bash
cd orleans/VBHelloWorld/java
mvn compile
mvn exec:java -Dexec.mainClass="orleans.Program"
```

### 4. Windows Forms Sudoku Game

**Location**: `windowsforms/Sudoku/java/`

**Original**: VB.NET Windows Forms application with DataGridView for the Sudoku grid.

**Java Implementation**: JavaFX application with GridPane and TextField controls.

**Key Mappings**:

- `System.Windows.Forms.Form` -> `javafx.application.Application`
- `DataGridView` -> `GridPane` with `TextField` cells
- `WithEvents`/`Handles` -> Lambda event handlers
- `ComboBox` -> `javafx.scene.control.ComboBox`
- VB.NET Events -> Java `Consumer<T>` callbacks

**Build and Run**:

```bash
cd windowsforms/Sudoku/java
mvn compile
mvn javafx:run
```

### 5. Async and Await Examples

**Location**: `async/async-and-await/java/`

**Original**: VB.NET WPF applications demonstrating sync, serial async, and parallel async patterns.

**Java Implementation**: JavaFX applications using CompletableFuture for async operations.

**Key Mappings**:

- `Async`/`Await` -> `CompletableFuture` with `thenCompose`/`thenApply`
- `Task.WhenAll` -> `CompletableFuture.allOf()`
- `HttpClient` -> `java.net.http.HttpClient`
- `Dispatcher.BeginInvoke` -> `Platform.runLater()`
- WPF Window -> JavaFX Stage/Scene

**Build and Run**:

```bash
cd async/async-and-await/java
mvn compile
mvn javafx:run -Djavafx.mainClass=async.ParallelAsyncApp
```

## VB.NET to Java Language Mapping Reference

| VB.NET | Java |
|--------|------|
| `Module` | `public final class` with static methods |
| `Sub` | `void` method |
| `Function` | Method with return type |
| `Dim x As Integer` | `int x` |
| `List(Of T)` | `List<T>` or `ArrayList<T>` |
| `Dictionary(Of K, V)` | `Map<K, V>` or `HashMap<K, V>` |
| `WithEvents` | Event listener registration |
| `Handles` | Lambda or method reference |
| `RaiseEvent` | Invoke callback/listener |
| `Implements` | `implements` |
| `Inherits` | `extends` |
| `Overrides` | `@Override` |
| `Overloads` | Method overloading (implicit) |
| `ByVal` | Default (pass by value) |
| `ByRef` | Use wrapper or return value |
| `Nothing` | `null` |
| `AndAlso` | `&&` |
| `OrElse` | `\|\|` |
| `Mod` | `%` |
| `ChrW(code)` | `(char) code` |
| `String.IsNullOrEmpty` | `str == null \|\| str.isEmpty()` |
| `vbCrLf` | `System.lineSeparator()` or `"\n"` |

## Framework Mapping Reference

| .NET Framework | Java Equivalent |
|----------------|-----------------|
| Windows Forms | Swing or JavaFX |
| WPF | JavaFX |
| MEF | Java ServiceLoader or Spring DI |
| Orleans | Akka or custom actor pattern |
| System.Net.Http | java.net.http.HttpClient |
| Task/async/await | CompletableFuture |
| LINQ | Streams API |

## Build Requirements

- Java 17+ LTS (with JavaFX for GUI applications)
- Maven 3.8+

## Testing

All projects include JUnit 5 tests. Run tests with:

```bash
mvn test
```

## Notes

1. **GUI Applications**: The Windows Forms and WPF applications have been migrated to JavaFX, which provides cross-platform GUI support.

2. **Async Patterns**: VB.NET's `Async`/`Await` maps naturally to Java's `CompletableFuture` API, though the syntax is more verbose.

3. **Plugin Architecture**: MEF's attribute-based composition is replaced with Java's ServiceLoader, which requires explicit service provider configuration files.

4. **Actor Model**: Orleans' virtual actor model is simplified to a basic factory pattern. For production use, consider Akka or similar frameworks.
