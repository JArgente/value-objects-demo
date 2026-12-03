# Value objects in Java: live demo

A 7-minute demo for the talk “Value objects in Java: today and with Valhalla”. The same code runs on JDK 27 (Java today) and on an early-access JDK with value classes (JEP 401, preview), using a portfolio of scores as the example.

## Setup (do this the day before)

1. Install two JDKs:
   - JDK 27 GA.
   - An early-access build with value classes, from [jdk.java.net/valhalla](https://jdk.java.net/valhalla/) (or a JDK 28 EA build that includes JEP 401).
2. Point the switch script at them, for example in `~/.zshrc`:

   ```sh
   export JDK27_HOME=/path/to/jdk-27
   export JDK_EA_HOME=/path/to/jdk-ea
   ```

3. Build with the early-access JDK. `java.release` must match its feature version, as shown by `java -version` (default: 28):

   ```sh
   source scripts/use-jdk.sh ea
   mvn -q package                     # or: mvn -q package -Djava.release=<N>
   ```

4. Run the benchmark once and keep the output (it takes several minutes):

   ```sh
   scripts/run-benchmark.sh           # saved to results/benchmark-<date>.txt
   ```

5. Record a short video of acts 1 to 3 as a plan B.

## Act 1: the quiz (2 min)

```sh
source scripts/use-jdk.sh 27
jshell jshell/01-quiz.jsh

source scripts/use-jdk.sh ea
jshell --enable-preview jshell/01-quiz.jsh
```

| Comparison | JDK 27 | EA with preview |
| --- | --- | --- |
| `Integer 0 == Integer 0` | `true` (cache) | `true` |
| `Integer 2026 == Integer 2026` | `false` | `true` |
| `new String("0") == new String("0")` | `false` | `false` (String keeps identity) |

Live, open a bare `jshell` and type each comparison, letting the room vote before pressing Enter. The file is the backup.

## Act 2: our own value object (2 min)

```sh
jshell --enable-preview jshell/02-value-record.jsh
```

Shows that two equal `Score` values are `==`, that `Objects.hasIdentity` returns `false`, and that validation still works. Then type `synchronized (new Score(80)) { }` live: it does not compile, because `synchronized` needs a type with identity.

## Act 3: performance and the 64-bit catch (3 min)

Four variants of the same data, 10 million holdings each:

| Class | Fields | Expectation |
| --- | --- | --- |
| `IdentityScore` | `int` | Baseline: an array of pointers to heap objects |
| `ValueScore` | `int` | 32 bits + null flag fit in 64: flattening candidate |
| `IdentityPercentage` | `double` | Baseline for the double case |
| `ValuePercentage` | `double` | 64 bits + null flag do not fit: not expected to be flattened |

Memory per holding, live (takes seconds):

```sh
scripts/run-footprint.sh
```

Speed, from the results you saved before the talk. If you want to show it running, use the short version:

```sh
scripts/run-benchmark.sh --quick
```

The arrays are shuffled after creation so that identity objects are scattered in memory, as in a long-lived service. Without the shuffle, objects allocated one after another sit next to each other and hide most of the cost of following pointers.

**The message:** `ValuePercentage` looks almost identical to `ValueScore` in the code, but should not get the same benefit. `value` is not a performance keyword: use it because the class is a value, and measure.

## Caveats

- The expectations above follow JEP 401 and the current flattening limit. Actual numbers depend on the early-access build, the hardware and the optimisations the JVM decides to apply. Run everything before the talk and adjust the message to what you see: if the results differ from the expectations, that also supports “always measure”.
- `Footprint` is an approximation based on heap usage before and after building the array.
- Value classes are a preview feature: syntax and behaviour may change between early-access builds. This project has not been compiled against a specific build, so expect to fix small details on the first run.

## Further reading

- [JEP 401: Value Objects (Preview)](https://openjdk.org/jeps/401)
- [Value classes on the Valhalla project page](https://openjdk.org/projects/valhalla/value-objects)
