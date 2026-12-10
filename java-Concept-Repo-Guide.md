# java-Concept: Complete Repository Guide


## 2. Repository layout

```
java-Concept/
├── README.md                                   # one line: "# java-Practice"
├── MultiDimentionalArray.java                  # 1-D / 2-D / jagged arrays (mostly commented variants)
├── CSE406_Java_Collections_Streams_Filters_LPU.pdf   # 90-slide lecture deck (1.5 MB)
├── negative_and_floating/
│   └── notes.pdf                               # 9 pages of handwritten (scanned) Java-basics notes
├── .vscode/
│   ├── launch.json                             # run configs: programme4, problem5, jdbc1
│   └── settings.json                           # java.project.sourcePaths + referenced MySQL jar
└── class/                                      # <- almost all code lives here
    ├── class1.java  class2.java  Class3.java   # Streams: reduce / filter / grouping
    ├── Main.java                               # Employee stream demo (max by rating)
    ├── MovieRatingAnalysis.java                # 7-part stream exercise on a Movie list
    ├── TrafficSignal.java                      # Swing radio-button traffic light
    ├── TimeandDate/                            # java.time exercises + Digital Clock GUI
    ├── concurrency/                            # Runnable / Callable / ExecutorService
    ├── layout/                                 # AWT/Swing layouts, events, dialogs ("problem1–9")
    ├── unit-2/                                 # JFrame basics, Font & Color
    ├── unit3/                                  # java.nio.file: Path, Files, reading/writing
    │   └── abc/                                #   sample dir tree used by readFile.java
    ├── jdbc/                                   # JDBC connection, properties file, CRUD form
    ├── locale/                                 # Locale + ResourceBundle (i18n)
    ├── project/                                # Tic-Tac-Toe (Swing) + number-guessing game
    └── lib/mysql-connector-j-26.7.0.jar
```

Several `.class` files sit next to their sources (`Main.class`, `Employee.class`, `Movie.class`, `Student.class`, …), the output of local compiles.

---

## 3. Learning timeline (from commit history)

The commit log reads like a syllabus in order:

| Date (2026) | Topic | Commit message (lightly cleaned) |
|---|---|---|
| 8 Aug | Setup + primitives | "first commit", "how java stores negative and floating point" |
| 10–14 Aug | **Streams** | "Stream", "Understanding Stream", "intermediate method and Terminal method", "pdf added java stream full details" |
| 14 Aug | Arrays | "Understanding the 2d array in java" |
| 14 Aug | Collectors | "grouping and partitioning by" |
| 15–26 Aug | **Swing/AWT GUI** | frames → layouts → Font/Color → mouse & button events → ActionListener in a separate class → dialog boxes + MouseAdapter |
| 28 Aug | **Files / NIO** (Unit 3) | "Complete unit-3", "file creation deletion path using java" |
| 1–4 Sep | File streams | "CA Problem", "Studying Files and reading writing the file using stream", "write file using stream" |
| 11 Sep | `Optional`, CA1 | "Java Practice optional Integer", "CA1 of java", change JDBC password to `root` |
| 16 Sep | **JDBC** | "jdbc basics" |
| 23 Sep | **Project** | "implemented tic tac toe game" |
| 28 Oct | **java.time** | "Learning Date and time in java" |
| 26 Nov–2 Dec | **Concurrency** | "Learning Concurrency in java", "concurrency using callable interface" |
| 4–10 Dec | **Locale / ResourceBundle** | four commits on i18n |

---

## 4. Module-by-module walkthrough

### 4.1 Root: `MultiDimentionalArray.java`
Demonstrates three array styles, most of it kept as commented-out alternatives:
- `new int[3][3]` with element-by-element assignment.
- **Jagged arrays**: `new int[3][]` then each row allocated with a different length (1, 2, 3), producing a triangle.
- 1-D initializer `{101,102,103}`.
- The *live* code is a 2-D array literal printed with nested `for` loops (`marks.length` for rows, `marks[row].length` for columns).

**Concept:** an N-D array in Java is an array of arrays; row lengths can differ.

---

### 4.2 Streams & collections (`class/` top level)

| File | What it does | Key APIs |
|---|---|---|
| `class1.java` | Sum, max, string concatenation and average using `reduce`; second approach to average via `mapToInt(...).average().orElse(0)` | `reduce(identity, accumulator)`, `Integer.MIN_VALUE` as max identity, `OptionalDouble.orElse` |
| `class2.java` | Mostly a commented cookbook: filter evens, `mapToInt().sum()/max()/average()`, `findFirst` + `Optional`, `anyMatch`, `limit`, `skip`, `sorted` (natural and `Comparator.reverseOrder()`), second-largest via `sorted(reverse).skip(1).limit(1)` | `Collectors.toCollection(ArrayList::new)`, `Optional.orElse` |
| `Class3.java` | `Student(name, department)`; groups students by department. Includes a note on why overriding `toString()` matters (default prints `ClassName@hash`). Commented: `partitioningBy` even/odd | `Collectors.groupingBy` |
| `Main.java` | 10 `Employee` records (id, name, branch, salary, rating). Live code finds highest rated via `max(Comparator)`. Commented: filter by rating/branch, map to names, sort by salary descending | `max`, `Double.compare`, `orElse(null)` |
| `MovieRatingAnalysis.java` | Seven-part exercise over 10 movies: filter ≥ 8.0, sort descending, max rating, **sum via `reduce`**, average, **`partitioningBy`** (> 7.0), **`groupingBy`** genre | see bug note in §7 |

**Pattern across these files:** the author writes one problem, solves it, then comments it out and starts the next in the same file. The files are effectively *running notebooks*.

---

### 4.3 `TimeandDate/` (java.time)

| File | Task | Notes |
|---|---|---|
| `basic.java` | Formatting / parsing dates with `DateTimeFormatter` (`dd-MMMM-yy`, `MM-dd-yyyy` → `dd-MMM-yyyy`) | **Entirely commented out**; includes pasted chat lines |
| `localdatetime.java` | `LocalDate` + `LocalTime` → `LocalDateTime` | hints at `plusDays`, `plusHours` |
| `programme1.java` | Read `HH:mm`, print `hh:mm:ss a` | Output is 12-hour with AM/PM |
| `programme2.java` | `Duration.between` two `LocalTime`s | uses `toHoursPart()` / `toMinutesPart()` |
| `programme3.java` | Exam date: over / today / yet to come | `isBefore`, `isAfter`, `isEqual` |
| `programme4.java` | Exam reporting time = start − 30 min | `minusMinutes` |
| `programme5.java` | Day-of-week / day-of-month / day-of-year / month for 2026-10-30 | other variants commented; class is named `lpu` |
| `programme6.java` | Constructor vs instance-initializer vs static-block order demo | fully commented out |
| `programme7.java` | "Next Sunday" from today | arithmetic on `getDayOfWeek().getValue()` |
| `Birthday.java` | Days until next birthday from `MM-DD` input | `ChronoUnit.DAYS.between`; rolls to next year if already passed |
| `leapyear.java` | Leap-year check | hard-coded to 2024-01-01; input code commented |
| `Main.java` | Counts Saturdays + Sundays between two dates by looping day by day | `DayOfWeek.getValue()` is 6/7 for weekend |
| `DigitalClockGUI.java` | Swing digital clock (red-on-black, 50 pt Arial) refreshed every second with `javax.swing.Timer` | A console version is commented above it |

**Concepts covered:** `LocalDate/Time/DateTime`, parsing with patterns, `Duration` vs `Period`/`ChronoUnit`, comparison, day arithmetic, Swing `Timer` for periodic UI updates.

---

### 4.4 `concurrency/`

| File | Demonstrates |
|---|---|
| `programme1.java` | Two `Runnable` classes (`A` prints 1–50, `B` prints a–z) started on two `Thread`s, the classic **interleaved output** demo |
| `programme2.java` | Same idea with **lambdas** (`new Thread(() -> task1())`) |
| `programme3.java` | `Thread.currentThread()`, `getName()`, `threadId()` (Java 19+) |
| `ThreadLifeCycle.java.java` | (double extension) commented `Thread.getState()` walk-through: NEW → RUNNABLE → TIMED_WAITING → TERMINATED; plus notes comparing `Runnable.run()` vs `Callable<V>.call()` |
| `Main.java` | `Callable<Integer>` (`X` returns 10+20) submitted to a **single-thread executor**; `future.get()` |
| `concurrency.java` | `Callable<String>` that **reverses a name**; a 3-thread `ExecutorService` handles 5 user-entered names; results collected from `Future`s. *(Contains its own `Main` class.)* |
| `Lpu.java` | Intended: factorial of 1–5 with `Callable<Integer>` on a thread pool. **Does not compile** (see §7) |
| `concurrency2.java` | Empty placeholder |

**Concepts:** `Runnable` vs `Callable`, `Thread` vs `ExecutorService`, `Future.get()` blocking, `shutdown()`, thread states.

---

### 4.5 `layout/`: AWT & Swing (the largest folder)

**Layout managers**
- `FlowLayoutExample`, `BorderLayoutExample`, `GridLayoutExample`: the *same* "Student Form" (Name/Age/Course + Submit/Clear) built three ways, using AWT `Frame`, `Label`, `TextField`, `Button`. `BorderLayoutExample` nests `Panel`s into NORTH/CENTER/SOUTH/EAST.
- `PanelInsideBorderLayout`: two coloured `JPanel`s (red, yellow) in a `GridLayout(2,1)`.

**Event-handling "problems"**

| File | Event concept |
|---|---|
| `problem` | `ActionListener` + `JOptionPane.showMessageDialog`: circle area from radius |
| `problem2` | `MouseListener`: entered/exited/pressed/released/clicked |
| `problem3` | `ActionListener` implemented in a **separate class** (`abc`) |
| `problem4` | `KeyListener`: pressed/released/typed |
| `problem5` | `MouseAdapter` via anonymous class (avoids implementing all 5 methods) |
| `problem6` | `JOptionPane` confirm dialogs (`YES_NO_CANCEL_OPTION`), with notes on message-type icons |
| `problem7` | `MouseMotionListener`: live X/Y on move/drag |
| `problem8` | `ItemListener` with `JRadioButton` + `ButtonGroup` (checkbox variant commented) |
| `problem9` | `ItemListener` on a `JComboBox<String>` |

**Stubs / leftovers:** `FlowLayout.java` (an empty `record` that *shadows* `java.awt.FlowLayout` inside this folder, which is risky), `JCheckbox.java`, `impliments.java`, `localeExpample.java` (all empty), `tempCodeRunnerFile.java` (VS Code Code Runner scratch file).

**Also here:** `Messages_en/fr/hi.properties` (welcome / login / logout strings for the bundle demos; see §4.9).

---

### 4.6 `unit-2/`: Swing fundamentals
- `Frame.java`: `JFrame` subclass with `setLayout(null)` (absolute positioning), title, size, location. Components are declared but never added. The alternative (composition: `new JFrame(...)`) is shown in comments. Note the class is named `Frame`, which shadows `java.awt.Frame`.
- `FontColorExample.java`: `Color(171,172,90)` as label background / button foreground, `Font("Ariel", ITALIC, 26)` (typo: the family is **Arial**; Java silently falls back to a default font).

### 4.7 `unit3/`: Files & NIO
- `first.java`: `Paths.get`, `Files.exists/createDirectory/createFile`, `getFileName/getParent/getRoot`, relative → absolute (`toAbsolutePath`), `isRegularFile`/`isDirectory`, `Files.delete` vs `deleteIfExists`. Uses a hard-coded Windows path `E:\fs`.
- `writeFile.java`: `Files.write(path, List<String>)` creates `student.txt` with four lines (committed output: `student.txt`).
- `readFile.java`: a cookbook of **file streams**: `Files.lines` with try-with-resources, `filter(startsWith("A"))`, `count`, `Files.list` vs `Files.walk` (recursive), filter regular files vs directories, map to `getFileName()`, filter by extension. **All of it is currently commented out**, which is why the file no longer compiles (§7).
- `abc/`: sample tree (`file1.pdf`, `file2.docx`, `file3.ppt`, `file4.txt`, `subfolder/suction.pdf`) used as the directory to list/walk.

### 4.8 `jdbc/`

| File | Purpose |
|---|---|
| `jdbc1.java` | Minimal connect: load `com.mysql.cj.jdbc.Driver`, `DriverManager.getConnection(url,user,password)` to `localhost:3306/lpudatabase` |
| `LPU.java` | "Specifying JDBC driver information **externally**": reads `driver/url/user/password` from `xyz.properties` via `Properties.load`. **Does not compile** (stray `*` on line 1) |
| `xyz.properties` | The external config (see security note §8) |
| `formData.java` | Swing form (Roll No / Name / Mark) backed by a MySQL `student` table in `studentdb1`: creates the table if missing and seeds 3 rows. **Only "Retrieve" is implemented**; Save/Update/Delete handlers are empty |

### 4.9 `locale/` (Internationalization)
- `programe1.java`: loads `ResourceBundle.getBundle("messages", new Locale("hi"))` and prints welcome/login/logout.
- `programme2.java`: menu (1 = Hindi, 2 = English, 3 = French) chooses the `Locale`.
- Bundles: `Messages_en`, `Messages_fr`, `Messages_hi` for "Welcome to our banking application / Please login to continue / You have successfully logged out", in English, French, Hindi (Devanagari).
- The latest commits describe extending this to switch the language of web-page content; that code is not in the repo.

### 4.10 `project/`
- **`ButtonMatrix.java`: Tic-Tac-Toe** (Swing). 3×3 `JButton` grid in a `GridLayout` with a 100 px padded border; a counter decides X/O (even → X); ignores clicks on filled cells; `checkWinner()` tests 3 rows, 3 columns, 2 diagonals; shows a `JOptionPane` for win/draw and disables the board. This is the most complete program in the repo.
- **`LPU.java`: Number-guessing game** (console): random 1–100, 7 attempts, score starts at 700 and drops 100 per attempt, "Too High/Low", replay prompt.

### 4.11 `TrafficSignal.java`
Swing app with three `JRadioButton`s (Red/Yellow/Green) in a `ButtonGroup`, a Reset button, and one `ActionListener` using `e.getSource()` to change a big label to **STOP / READY / GO** in the matching colour.

### 4.12 `negative_and_floating/notes.pdf`: handwritten notes (9 pages)
Scanned, dark-background notes (images only, no text layer). From the pages I viewed (at low resolution) they cover **Java basics**, not just the folder name's topic:
1. Variables as labelled "containers" in memory (`firstNum → 2`).
2. Identifiers, the `public class Demo { public static void main(String[] args) }` shell, **statically typed**, data-type tree: *primitive* (integers `byte/short/int/long`, reals `float/double`, `char`, `boolean`) vs non-primitive.
3. Integers: ranges (e.g. `byte` −128…127), binary place values, `2ⁿ − 1`, "every number is signed in Java".
4. Real numbers: `float` (single precision) vs `double` (double precision), with a width/range table.
5. `char`: Unicode, 16-bit, ASCII mapping (`'a'` ↔ 65).
6. `boolean`.
7. Declaration vs definition vs initialization, literals, 32-bit `int`, keywords (68 reserved words; `goto` and `const` reserved but unused).
8. Comments (`//`, `/* */`).

### 4.13 `CSE406_Java_Collections_Streams_Filters_LPU.pdf`: lecture deck (90 slides)
24 sections. This deck is the theory behind the `class/` stream programs:

| # | Section | # | Section |
|---|---|---|---|
| 1 | Introduction to Collections (arrays vs collections, hierarchy) | 13 | Stream pipeline (source → intermediate → terminal) |
| 2 | What is a Collection? (first `ArrayList` program) | 14 | Intermediate ops: `filter`, `map`, `sorted`, `distinct`, `limit`, `skip` |
| 3 | Why Java 8 introduced Streams | 15 | Terminal ops: `forEach`, `collect`, `count`, `reduce`, `findFirst`, match |
| 4 | **Builder pattern** and method chaining (`StringBuilder`) | 16 | Parallel streams |
| 5 | Introduction to Streams (Collection vs Stream) | 17 | Decomposing/merging work (**Fork/Join**) |
| 6 | Lambda expressions | 18–19 | Reduction (sum, max/min, product, concat) |
| 7 | Four ways to iterate (for, for-each, `Iterator`, lambda `forEach`) | 20 | Real-world pipeline: student marks (filter ≥ 40, +5 bonus, sort, sum) |
| 8 | The `Stream` interface; `stream()` vs `parallelStream()`; lifecycle | 21 | Sequential vs parallel performance |
| 9 | `filter()` and `Predicate` | 22 | Common interview questions |
| 10 | Chaining multiple filters | 23 | Summary mind map |
| 11 | Method chaining | 24 | 15 + practice programs |
| 12 | `map()` | | |

Highlights worth keeping:
- **Collection vs Stream:** a collection *stores* data; a stream *processes* data and can be consumed **only once**.
- **filter vs map:** `filter` (Predicate) selects; `map` (Function) transforms.
- **Lazy evaluation:** intermediate operations don't run until a terminal operation is called.
- **reduce vs collect:** `reduce` yields one combined value; `collect` builds a container.
- **When to go parallel:** large data, expensive per-element work, order irrelevant, multiple cores; *measure first*.
- **Best practices:** keep lambdas short, avoid side effects, don't over-use parallel, prefer method references.

---

## 5. Concept → where to find it

| Concept | Files |
|---|---|
| `reduce` | `class1.java`, `MovieRatingAnalysis.java` |
| `filter`, `map`, `sorted`, `limit`, `skip`, `findFirst`, `anyMatch` | `class2.java`, `Main.java`, `MovieRatingAnalysis.java` |
| `Collectors.groupingBy` / `partitioningBy` | `Class3.java`, `MovieRatingAnalysis.java` |
| `Optional` | `class2.java` (`orElse`, danger of `get()` on empty) |
| `toString()` override | `Class3.java`, `Main.java`, `MovieRatingAnalysis.java` |
| Arrays, jagged arrays | `MultiDimentionalArray.java` |
| `java.time` | `TimeandDate/*` |
| `Runnable`, `Thread` | `concurrency/programme1–3` |
| `Callable`, `Future`, `ExecutorService` | `concurrency/Main.java`, `concurrency.java` |
| Thread states | `concurrency/ThreadLifeCycle.java.java` |
| Initializer / static block order | `TimeandDate/programme6.java` (commented) |
| AWT vs Swing | `layout/*Example.java` (AWT), `problem*` (Swing) |
| Layout managers | `FlowLayout`, `BorderLayout`, `GridLayout`, absolute (`setLayout(null)`) |
| Listeners & adapters | `problem2–9`, `TrafficSignal.java`, `ButtonMatrix.java` |
| Dialogs (`JOptionPane`) | `problem.java`, `problem6.java`, `ButtonMatrix.java` |
| NIO `Path`/`Files` | `unit3/*` |
| JDBC (driver, connection, Statement) | `jdbc/*` |
| Externalized config | `jdbc/LPU.java`, `xyz.properties` |
| i18n / `ResourceBundle` | `locale/*`, `layout/Messages_*.properties` |
| Game logic / 2-D grids | `project/ButtonMatrix.java` |

---

## 6. How to run things

Prerequisites: **JDK 17+** (the committed `.class` files are Java 24 bytecode, so recompile with your own JDK instead of running them).

```bash
# any single-file program in the default package
cd class
javac Main.java && java Main

# programs in sub-folders: compile and run from that folder
cd class/TimeandDate
javac Birthday.java && java Birthday

# GUI apps (need a desktop/display)
cd class/project
javac ButtonMatrix.java && java ButtonMatrix

# JDBC (needs MySQL running, a DB named lpudatabase, and the connector JAR)
cd class/jdbc
javac jdbc1.java
java -cp ".:../lib/mysql-connector-j-26.7.0.jar" jdbc1      # use ';' instead of ':' on Windows

# Locale demos: the bundle must be on the classpath
cd class/locale
javac programme2.java && java -cp . programme2
```

Notes:
- **Run each folder separately.** Several folders define classes with the same name (`Main`, `programme1`, `Lpu`), which collide if you compile folders together. Even *inside* `concurrency/`, `concurrency.java` and `Main.java` both define `Main`, so compiling both together fails with "duplicate class: Main".
- `unit3/first.java` writes to `E:\fs`, a Windows-only path.

---

## 7. Code health (verified by compiling every file)

### 7.1 Compile results: 54 of 58 files compile on JDK 21

| File | Result | Cause |
|---|---|---|
| `concurrency/Lpu.java` | ❌ | No `import` for `Callable`/`ExecutorService`/`List`…; constructor is `lpu(int)` but the class is `Lpu` (Java is case-sensitive) → "invalid method declaration; return type required". Also declares another `Main`. |
| `jdbc/LPU.java` | ❌ | First line begins with a stray `*` (`*//Specifying…`) |
| `layout/tempCodeRunnerFile.java` | ❌ | A fragment (3 statements) saved by the VS Code Code Runner extension; safe to delete |
| `unit3/readFile.java` | ❌ | The whole `try` body is commented out, so `catch (IOException e)` is unreachable → compile error |

### 7.2 Bugs and gotchas worth knowing

1. **`MovieRatingAnalysis` (step 4) mutates your data.** The "sum with `reduce`" lambda does `m1.rating = m1.rating + m2.rating; return m1;`, so the first movie's rating is overwritten with the running total. The sum comes out right only because the stream is sequential, and the movie data is left corrupted for any later step. It breaks the "avoid side effects" rule from the author's own slide 78, and would be wrong with `parallelStream()`. Safer: `movies.stream().mapToDouble(m -> m.rating).sum()` (and `.average()`).
2. **`jdbc/formData.java`:**
   - Builds SQL by **string concatenation** (`"… where roll='" + r + "'"`), which is a textbook **SQL-injection** pattern. Use `PreparedStatement` with `?` placeholders.
   - `catch(Exception ef){}` swallows every error silently.
   - Save/Update/Delete handlers are empty.
   - `setVisible(true)` is called before the components are added, and there is no `EXIT_ON_CLOSE`.
3. **`layout/problem6.java`:** the button `b1` is created and given a listener but **never `add()`ed to the frame**, so there is nothing to click.
4. **`layout/problem4.java`:** the `keyTyped` handler sets the label to "Mouse Released …" and the initial label says "Mouse Event" (copy-paste leftovers). `KeyListener` on a `JFrame` only fires while the frame has keyboard focus.
5. **AWT `Frame` examples** (`FlowLayoutExample`, `BorderLayoutExample`, `GridLayoutExample`) have no `WindowListener`, so the window's **close button does nothing**. Many Swing `JFrame`s don't set `EXIT_ON_CLOSE`, so the JVM keeps running after the window is closed.
6. **`TimeandDate/Birthday.java`:** entering `02-29` in a non-leap year throws `DateTimeException`.
7. **`TimeandDate/programme1.java`:** the task says output `HH:MM:SS` but it prints `hh:mm:ss a` (12-hour + AM/PM). It is a mismatch, not a crash.
8. **`unit3/first.java`:** `Files.createDirectory("MYFolder")` throws `FileAlreadyExistsException` on the **second run**. It also calls `Files.delete(f)` then `Files.deleteIfExists(f)`, which is demonstrative but redundant.
9. **Resource-bundle name case:** code asks for bundle `"messages"` but the files are `Messages_xx.properties`. That works on Windows/macOS (case-insensitive) but fails with `MissingResourceException` on Linux. There is also no base `messages.properties` fallback.
10. **Deprecations:** `new Locale("hi")` is deprecated since Java 19; use `Locale.forLanguageTag("hi")` or `Locale.of("hi")` (Java 19+).
11. **Name shadowing:** `layout/FlowLayout.java` (an empty record) and `unit-2/Frame.java` shadow `java.awt.FlowLayout` and `java.awt.Frame`. Rename them to avoid confusion.
12. **Comment inaccuracy (`concurrency/programme2.java`):** it says "Thread class is a functional interface"; it is **`Runnable`** that is the functional interface.
13. **Typos in identifiers/labels:** `MultiDimentionalArray`, `impliments`, `programe1`, `localeExpample`, `Font("Ariel")` (should be "Arial"), "Retive".

### 7.3 Repo hygiene
- No `.gitignore`: compiled `.class` files, the 2.5 MB JAR, and `tempCodeRunnerFile.java` are tracked.
- `.vscode/settings.json` and `launch.json` reference `${workspaceFolder}/lib/mysql-connector-j-26.7.0.jar`, but the JAR actually lives in **`class/lib/`**, so the path is wrong. `sourcePaths` also omits `concurrency`, `locale`, and `project`.
- One-line README. The folder `negative_and_floating` actually contains general Java-basics notes, and the main code folder is named `class`, which isn't descriptive.
- File/class name mismatches (`LPU.java` → `class Lpu`, `programme5.java` → `class lpu`, `formData.java` → `class lpu`) work only because those classes are non-public.

---

## 8. ⚠️ Security and privacy findings

1. **Database credentials are committed.** `class/jdbc/xyz.properties` contains a plaintext MySQL `root` password, and `jdbc/formData.java` and `jdbc/jdbc1.java` hard-code passwords too. The history also includes a commit titled "Change JDBC password to 'root'", so earlier values remain in git history. If any of these were ever used on a real database or reused elsewhere, **change them now**. Removing the file is not enough because history keeps it. For future work, load secrets from environment variables or an untracked config file and add it to `.gitignore`. Also avoid connecting as `root` from application code.
2. **Personal data in comments.** `TimeandDate/basic.java` contains pasted chat-message lines with a **phone number** in comments. Consider removing it.
3. **SQL injection** pattern in `formData.java` (see §7.2).

---

## 9. Suggested next steps for the author

**Quick wins (≈30 min)**
- Fix the 4 non-compiling files (or delete the scratch file).
- Add a `.gitignore` (`*.class`, `*.jar` or `lib/`, `.vscode/`, `tempCodeRunnerFile.java`).
- Rotate/remove credentials; switch `formData.java` to `PreparedStatement`.
- Expand the README with a topic index (§5 is a ready draft).

**Structure**
- Convert to a Maven/Gradle project with packages per topic (`streams`, `datetime`, `concurrency`, `swing`, `nio`, `jdbc`, `i18n`). That ends the duplicate `Main`/`programme1` clashes and gives you `mvn exec:java`.
- Prefer one `main` per topic, or move commented "alternative solutions" into separate small methods.
- Add JUnit tests for the pure logic (`checkWinner`, `Birthday`, stream results).

**Learning follow-ups the repo hints at**
- Finish the CRUD form (Save/Update/Delete) with `PreparedStatement` and try-with-resources.
- Replace `Thread`/`Callable` demos with `CompletableFuture`; try `ExecutorService.invokeAll`.
- Move Swing work onto the Event Dispatch Thread (`SwingUtilities.invokeLater`).
- Use `java.text`/`NumberFormat`/`MessageFormat` with the locale demos.
- Replace the `Scanner` input demos with robust parsing (handle `InputMismatchException`, invalid dates).

---

## 10. Quick-reference cheat sheets (distilled from the repo)

### Streams
```java
list.stream()                          // source
    .filter(n -> n % 2 == 0)           // intermediate: keep
    .map(n -> n * n)                   // intermediate: transform
    .sorted(Comparator.reverseOrder()) // intermediate
    .skip(1).limit(3)                  // intermediate: slice
    .collect(Collectors.toList());     // terminal
```
| Need | Use |
|---|---|
| One combined value | `reduce(identity, (a,b)->…)` or `mapToInt(..).sum()/max()/average()` |
| Group into buckets | `Collectors.groupingBy(f)` → `Map<K, List<T>>` |
| Split true/false | `Collectors.partitioningBy(pred)` |
| First match safely | `findFirst().orElse(default)` (avoid bare `get()`) |
| Yes/no questions | `anyMatch`, `allMatch`, `noneMatch` |

### `java.time`
`LocalDate.now()/of()/parse()` · `LocalTime` · `LocalDateTime.of(d,t)` · `DateTimeFormatter.ofPattern("dd-MMM-yyyy")` · `Duration.between(t1,t2)` (time) · `ChronoUnit.DAYS.between(a,b)` (dates) · `plusDays/minusMinutes` · `getDayOfWeek()`.

### Concurrency
| | `Runnable` | `Callable<V>` |
|---|---|---|
| Method | `void run()` | `V call() throws Exception` |
| Result | none | via `Future<V>.get()` (blocks) |
| Run with | `new Thread(r).start()` | `executor.submit(c)` |

Always `executor.shutdown()`.

### Swing event cheat sheet
`ActionListener` (buttons) · `MouseListener` / `MouseAdapter` / `MouseMotionListener` · `KeyListener` · `ItemListener` (checkbox, radio, combo) · `JOptionPane.showMessageDialog / showConfirmDialog` · layouts: `FlowLayout`, `BorderLayout` (default for `JFrame`), `GridLayout`, `null` (manual).

### NIO.2 files
`Paths.get(..)` · `Files.exists / createFile / createDirectory / delete / deleteIfExists / write / lines / list / walk` · always close `Files.lines/list/walk` streams (try-with-resources).

### JDBC flow
Load driver → `DriverManager.getConnection(url,user,pwd)` → `createStatement()` / `prepareStatement()` → `executeQuery/executeUpdate` → iterate `ResultSet` → close all (use try-with-resources).

### i18n
`ResourceBundle.getBundle("Messages", locale)` + `Messages_<lang>.properties` + `rb.getString("key")`.

---

## 11. Limitations of this review
- GitHub's website blocked automated access to folder pages, so I explored via a full `git clone`; the file list and history are complete.
- The handwritten notes were read from low-resolution renders of scanned images; individual formulas and values may be imperfectly transcribed.
- I compiled files but did not run GUI programs, hit a database, or execute the interactive console programs.
- "Coursework" is inferred from file names and the deck title (CSE406 / LPU). The repo itself does not state it.
