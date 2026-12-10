# Java Algorithms, Comparators & Utilities

Clean, dependency-free **Java 11+** implementations covering sorting algorithms, custom object comparators, text search utilities, and a headless/Swing Basic COCOMO software cost estimator.

## Modules

| Module | Package / Class | What It Implements | Complexity / Notes |
| :--- | :--- | :--- | :--- |
| **Heap Sort** | `com.wajid.algorithms.HeapSort` | Generic max-heap in-place sorting for `Comparable` types and custom `Comparator`s | `O(n log n)` time, `O(log n)` stack |
| **Insertion Sort** | `com.wajid.algorithms.InsertionSort` | Stable in-place sorting for `int[]` and generic reference arrays | `O(n^2)` worst, `O(n)` nearly sorted, `O(1)` space |
| **Object Comparators** | `com.wajid.comparator.Person`, `PersonComparators` | Immutable `Person` value class + case-insensitive full-name, age, and composite comparators | Type-safe, null-checked |
| **Word Counter** | `com.wajid.text.WordCounter` | Whole-token occurrence counting (`Pattern.quote` safe for tokens like `C++`), frequency maps, and file counting CLI | Safe regex escaping + boundary guards |
| **COCOMO Estimator** | `com.wajid.cocomo.CocomoModel`, `CocomoApp` | Basic COCOMO effort, development time, and staffing model with both Swing GUI and headless `--kloc` CLI | Decoupled math + validated inputs |

## Repository Structure

```text
java_repo/
├── .github/workflows/ci.yml
├── .gitignore
├── LICENSE
├── README.md
├── src/com/wajid/
│   ├── MainDemo.java
│   ├── algorithms/
│   │   ├── HeapSort.java
│   │   └── InsertionSort.java
│   ├── cocomo/
│   │   ├── CocomoApp.java
│   │   └── CocomoModel.java
│   ├── comparator/
│   │   ├── Person.java
│   │   └── PersonComparators.java
│   └── text/
│       └── WordCounter.java
└── tests/
    └── TestSuite.java
```

## Quick Start

### Linux / macOS
```sh
mkdir -p out
javac -Xlint:all -Werror -d out $(find src tests -name "*.java")

# Run tests
java -ea -cp out TestSuite

# Run all-module CLI demo
java -cp out com.wajid.MainDemo

# Run COCOMO in headless CLI mode or launch the Swing UI
java -cp out com.wajid.cocomo.CocomoApp --kloc 32 --mode organic
java -cp out com.wajid.cocomo.CocomoApp

# Count a word in text or a file
java -cp out com.wajid.text.WordCounter --text "Java and java work with C++" --word java
```

### Windows PowerShell
```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem -Path src, tests -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -Xlint:all -Werror -d out $files
java -ea -cp out TestSuite
java -cp out com.wajid.MainDemo
```

## License

This repository is licensed under the [Apache 2.0 License](LICENSE).
