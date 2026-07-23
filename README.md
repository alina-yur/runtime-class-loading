# Runtime class loading

Loads classes excluded from the native build class path using `URLClassLoader`
and `Class.forName`.

## Build

Requires GraalVM 25.1+.

```shell
mkdir -p runtime-classes
javac RuntimeClassLoading.java
javac -d runtime-classes runtime-classes/Message1.java runtime-classes/Message2.java runtime-classes/Message3.java

native-image \
  -H:+UnlockExperimentalVMOptions \
  -H:+RuntimeClassLoading \
  -H:-UnlockExperimentalVMOptions \
  -o runtime-class-loading \
  RuntimeClassLoading
```

`RuntimeClassLoading.class` is on the native build class path. The message classes are only
available under `runtime-classes/`.

## Run

```shell
./runtime-class-loading Message1
./runtime-class-loading Message2
./runtime-class-loading Message3
```

```text
Message 1 was loaded at runtime.
Message 2 was selected with Class.forName().
Message 3 was loaded from the runtime class directory.
```

## Baseline

Without `-H:+RuntimeClassLoading`:

```shell
native-image -o runtime-class-loading-baseline RuntimeClassLoading
./runtime-class-loading-baseline Message1
```

The second command fails with `ClassNotFoundException`.
