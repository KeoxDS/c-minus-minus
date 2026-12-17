# CMinusMinus (`C--`) Compiler

A Java and **ANTLR4** compiler for the **C--** programming language, implementing lexical analysis, parsing, AST construction, semantic analysis, and **32-bit x86 (NASM, `cdecl`)** assembly code generation.

---

## Compiler Pipeline

When run on a `.cminus` source file via `Main.java`, the compiler executes four stages:

1. **Lexical & Syntax Analysis (`CMinusMinusLexer.g4`, `CMinusMinusParser.g4`)**
   Tokenizes and parses the source file using ANTLR4 (`antlr4-runtime-4.13.2.jar`).
2. **AST Construction (`CMinusMinusASTListener`, `src/ast/`)**
   Converts the ANTLR parse tree into a typed Abstract Syntax Tree and prints it with `PrintVisitor`.
3. **Semantic Analysis (`src/semantic/SemanticAnalyzer.java`)**
   Walks the AST using `ASTVisitor` to enforce scoped symbol resolution (`SymbolTable`, `Scope`), declaration rules, type checking, and the required `void main()` entry point.
4. **x86 Code Generation (`src/generate/X86CodeGenerator.java`)**
   Emits 32-bit x86 assembly in **NASM** syntax (`section .bss`, `section .data`, `section .text`) following the `cdecl` calling convention, using `printf` and `scanf` for `cout`/`cin` I/O, and writes the output to `out/asm/<filename>.asm`.

---

## The C-- Language Specification

### Lexical Rules

* **Reserved Words:** `int`, `bool`, `void`, `true`, `false`, `if`, `else`, `while`, `return`, `cin`, `cout`
* **Identifiers:** Sequence of letters, digits, or underscores starting with a letter or `_` (excluding reserved words)
* **Integer Literals:** One or more digits (`[0-9]+`)
* **String Literals:** Double-quoted strings supporting escapes `\'`, `\"`, `\t`, `\n`, and `\\` (unescaped newlines or invalid escapes such as `\a` are illegal)
* **Comments:** Single-line comments starting with `//` or `#` (ignored outside string literals)
* **Symbols:** `{ } ( ) [ ] , = ; + - * / ! && || == != < > <= >= << >>`

### Grammar & Constructs

* **Declarations:** Global/local scalar and fixed-size array declarations (`int arr[10];`), plus function declarations (`int`, `bool`, `void`) with typed parameters
* **Statements:**
  * Input / Output: `cin >> id;`, `cin >> id[exp];`, `cout << exp;`
  * Assignments: `id = exp;`, `id[exp] = exp;`
  * Control Flow: `if (exp) { ... }`, `if (exp) { ... } else { ... }`, `while (exp) { ... }`
  * Functions: `return;`, `return exp;`, `fnCall(...);`

### Operator Precedence & Associativity (lowest to highest)

| Precedence  | Operators                        | Associativity                                        |
|:----------- |:-------------------------------- |:---------------------------------------------------- |
| 1 (lowest)  | `\|\|`                           | Left-associative                                     |
| 2           | `&&`                             | Left-associative                                     |
| 3           | `<`, `<=`, `>`, `>=`, `==`, `!=` | **Non-associative** (e.g., `a <= b == c` is illegal) |
| 4           | `+`, `-`                         | Left-associative                                     |
| 5           | `*`, `/`                         | Left-associative                                     |
| 6 (highest) | `!`, unary `-`                   | Right/Unary                                          |

---

## Project Structure

```text
CMinusMinus/
├── _Outer Assets/
│   └── antlr4-runtime-4.13.2.jar     # ANTLR4 runtime library
├── gen/                              # ANTLR4-generated Lexer, Parser, Listener & Visitor
├── out/
│   ├── asm/                          # Generated x86 NASM assembly outputs (.asm)
│   └── production/                   # Compiled Java classes
├── src/
│   ├── ast/                          # AST node classes, DataType, ASTVisitor, PrintVisitor
│   ├── generate/                     # X86CodeGenerator (NASM x86 / cdecl)
│   ├── semantic/                     # SemanticAnalyzer, SymbolTable, Scope, Symbols, Errors
│   ├── CMinusMinusLexer.g4           # ANTLR4 lexer grammar
│   ├── CMinusMinusParser.g4          # ANTLR4 parser grammar
│   ├── CMinusMinusASTListener.java   # Parse tree -> AST builder
│   ├── CMinusMinusPrintListener.java # Debug parse-tree listener
│   ├── CMinusMinusPrintVisitor.java  # Debug parse-tree visitor
│   └── Main.java                     # Compiler CLI entry point
├── Tests/
│   ├── test-001.cminus
│   ├── test-002.cminus
│   └── test-003.cminus
└── CMinusMinus.iml                   # IntelliJ IDEA module configuration
```

---

## Building & Running

### Option 1: IntelliJ IDEA

1. Open the `CMinusMinus` folder in **IntelliJ IDEA** (configured via `CMinusMinus.iml` with `_Outer Assets/antlr4-runtime-4.13.2.jar`).
2. Run `Main` directly. By default (when no CLI argument is passed), it compiles `Tests/test-001.cminus`.
3. Optionally pass a custom `.cminus` path in **Program arguments** (e.g., `Tests/test-002.cminus`).

### Option 2: Command Line (PowerShell / Terminal)

Compile the generated ANTLR sources and `src/` against the ANTLR4 runtime:

```powershell
javac -cp "_Outer Assets\antlr4-runtime-4.13.2.jar" -d out\production\CMinusMinus gen\*.java src\*.java src\ast\*.java src\semantic\*.java src\generate\*.java
```

Run the compiler on a C-- file (defaults to `Tests/test-001.cminus` if omitted):

```powershell
java -cp "out\production\CMinusMinus;_Outer Assets\antlr4-runtime-4.13.2.jar" Main Tests\test-001.cminus
```

On success, the compiler prints the AST and generated assembly to stdout and writes the `.asm` file to `out\asm\test-001.asm`.

### Assembling the Generated x86 Output (Optional)

On an x86-capable toolchain with **NASM** and 32-bit **GCC** (`libc` for `printf`/`scanf`), the generated `.asm` files can be assembled and linked as:

```bash
nasm -f elf32 out/asm/test-001.asm -o test-001.o
gcc -m32 test-001.o -o test-001
./test-001
```
