# BND Workspace Setup

This directory has been configured as a bnd workspace for creating OSGi bundles and applications. The workspace uses the bnd Gradle plugins to build OSGi bundles with proper versioning, dependency management, and testing support.

## Workspace Structure

```
bug-reports/                      # workspace root
├── cnf/                         # configuration directory
│   ├── build.bnd               # workspace-wide build configuration
│   ├── ext/                    # extension files
│   │   └── central.pmvn        # Maven Central repository config
│   └── cache/                  # bnd cache (auto-generated, in .gitignore)
├── com.example.hello/          # example bnd project
│   ├── bnd.bnd                # project build configuration
│   ├── src/                   # source code
│   └── test/                  # test code
├── build.gradle               # workspace Gradle build
├── settings.gradle            # Gradle settings with bnd plugin
└── gradle/                    # Gradle wrapper
```

## Getting Started

### Prerequisites

- Java 17 or later
- The workspace includes Gradle wrapper, so no separate Gradle installation is needed

### Building

To build all projects in the workspace:

```bash
./gradlew build
```

To build a specific project:

```bash
./gradlew :com.example.hello:build
```

### Testing

To run tests for all projects:

```bash
./gradlew test
```

To run OSGi integration tests:

```bash
./gradlew testOSGi
```

### Available Tasks

The bnd Gradle plugin provides additional tasks beyond the standard Gradle Java tasks:

- `build` - Build the bundle
- `test` - Run JUnit tests
- `testOSGi` - Run OSGi JUnit tests in an OSGi framework
- `resolve` - Resolve bndrun files
- `export` - Export runnable applications
- `baseline` - Check API compatibility
- `release` - Release to repository
- `echo` - Display project information

### Creating New Projects

To create a new bnd project:

1. Create a new directory with your bundle symbolic name (e.g., `com.acme.mybundle`)
2. Create a `bnd.bnd` file with bundle configuration
3. Create `src/` directory for source code
4. Optionally create `test/` directory for tests

Example `bnd.bnd`:

```properties
Bundle-Name: My Bundle
Bundle-Description: Description of my bundle
Bundle-Version: 1.0.0

Export-Package: com.acme.mybundle.api
Private-Package: com.acme.mybundle.impl

-buildpath: \
    osgi.core;version=8.0,\
    osgi.cmpn;version=8.0
```

### Configuration

The workspace is configured through:

- `cnf/build.bnd` - Workspace-wide settings
- `cnf/ext/*.pmvn` - Repository configurations  
- Individual project `bnd.bnd` files - Project-specific settings

### Documentation

- [bnd Documentation](https://bnd.bndtools.org/)
- [OSGi Alliance](https://www.osgi.org/)
- [Gradle bnd Plugin Documentation](https://github.com/bndtools/bnd/blob/master/gradle-plugins/README.md)
