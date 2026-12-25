package com.nucleus.playgroundservice.service;

import com.nucleus.playgroundservice.dto.*;
import com.nucleus.playgroundservice.model.*;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LanguageCatalogService {

    private final Map<String, LanguageConfigDto> catalog = new ConcurrentHashMap<>();

    @PostConstruct
    public void initCatalog() {
        // C++
        register(LanguageConfigDto.builder()
                .id("cpp").name("C++ 23").version("GCC 14.1").monacoLanguage("cpp")
                .defaultFileName("solution.cpp").extension(".cpp").category(LanguageCategory.POPULAR)
                .pistonLanguage("cpp").pistonVersion("10.2.0").judge0Id(54).iconColor("#00599C")
                .templateCode("#include <iostream>\n#include <vector>\n#include <string>\n\nusing namespace std;\n\nint main() {\n    ios_base::sync_with_stdio(false);\n    cin.tie(NULL);\n    string s;\n    if (cin >> s) {\n        cout << \"Hello, \" << s << \"!\" << \"\\n\";\n    } else {\n        cout << \"Hello, Competitive Programmer from Nucleus!\" << \"\\n\";\n    }\n    return 0;\n}")
                .build());

        // Python
        register(LanguageConfigDto.builder()
                .id("python").name("Python 3").version("Python 3.12.3").monacoLanguage("python")
                .defaultFileName("main.py").extension(".py").category(LanguageCategory.POPULAR)
                .pistonLanguage("python").pistonVersion("3.10.0").judge0Id(71).iconColor("#3572A5")
                .templateCode("import sys\n\ndef solve():\n    data = sys.stdin.read().split()\n    if data:\n        print(f\"Hello, {data[0]}!\")\n    else:\n        print(\"Hello, Competitive Programmer from Nucleus!\")\n\nif __name__ == \"__main__\":\n    solve()")
                .build());

        // Java
        register(LanguageConfigDto.builder()
                .id("java").name("Java 21").version("OpenJDK 21 LTS").monacoLanguage("java")
                .defaultFileName("Main.java").extension(".java").category(LanguageCategory.POPULAR)
                .pistonLanguage("java").pistonVersion("15.0.2").judge0Id(62).iconColor("#B07219")
                .templateCode("import java.io.BufferedReader;\nimport java.io.InputStreamReader;\nimport java.io.PrintWriter;\n\npublic class Main {\n    public static void main(String[] args) throws Exception {\n        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));\n        PrintWriter out = new PrintWriter(System.out);\n        String line = reader.readLine();\n        if (line != null && !line.trim().isEmpty()) {\n            out.println(\"Hello, \" + line.trim() + \"!\");\n        } else {\n            out.println(\"Hello, Competitive Programmer from Nucleus!\");\n        }\n        out.flush();\n    }\n}")
                .build());

                // Java 8
        register(LanguageConfigDto.builder()
                .id("java8").name("Java 8").version("OpenJDK 8").monacoLanguage("java")
                .defaultFileName("Main.java").extension(".java").category(LanguageCategory.POPULAR)
                .pistonLanguage("java").pistonVersion("1.8.0").judge0Id(62).iconColor("#B07219")
                .templateCode("import java.io.BufferedReader;\nimport java.io.InputStreamReader;\nimport java.io.PrintWriter;\n\npublic class Main {\n    public static void main(String[] args) throws Exception {\n        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));\n        PrintWriter out = new PrintWriter(System.out);\n        String line = reader.readLine();\n        if (line != null && !line.trim().isEmpty()) {\n            out.println(\"Hello, \" + line.trim() + \"!\");\n        } else {\n            out.println(\"Hello, Competitive Programmer from Nucleus!\");\n        }\n        out.flush();\n    }\n}")
                .build());

        // Java 12
        register(LanguageConfigDto.builder()
                .id("java12").name("Java 12").version("OpenJDK 12").monacoLanguage("java")
                .defaultFileName("Main.java").extension(".java").category(LanguageCategory.JVM)
                .pistonLanguage("java").pistonVersion("12.0.1").judge0Id(62).iconColor("#B07219")
                .templateCode("import java.io.BufferedReader;\nimport java.io.InputStreamReader;\nimport java.io.PrintWriter;\n\npublic class Main {\n    public static void main(String[] args) throws Exception {\n        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));\n        PrintWriter out = new PrintWriter(System.out);\n        String line = reader.readLine();\n        if (line != null && !line.trim().isEmpty()) {\n            out.println(\"Hello, \" + line.trim() + \"!\");\n        } else {\n            out.println(\"Hello, Competitive Programmer from Nucleus!\");\n        }\n        out.flush();\n    }\n}")
                .build());

        // Java 17
        register(LanguageConfigDto.builder()
                .id("java17").name("Java 17").version("OpenJDK 17 LTS").monacoLanguage("java")
                .defaultFileName("Main.java").extension(".java").category(LanguageCategory.POPULAR)
                .pistonLanguage("java").pistonVersion("17.0.1").judge0Id(91).iconColor("#B07219")
                .templateCode("import java.io.BufferedReader;\nimport java.io.InputStreamReader;\nimport java.io.PrintWriter;\n\npublic class Main {\n    public static void main(String[] args) throws Exception {\n        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));\n        PrintWriter out = new PrintWriter(System.out);\n        String line = reader.readLine();\n        if (line != null && !line.trim().isEmpty()) {\n            out.println(\"Hello, \" + line.trim() + \"!\");\n        } else {\n            out.println(\"Hello, Competitive Programmer from Nucleus!\");\n        }\n        out.flush();\n    }\n}")
                .build());

        // Java 23
        register(LanguageConfigDto.builder()
                .id("java23").name("Java 23").version("OpenJDK 23").monacoLanguage("java")
                .defaultFileName("Main.java").extension(".java").category(LanguageCategory.JVM)
                .pistonLanguage("java").pistonVersion("23.0.0").judge0Id(91).iconColor("#B07219")
                .templateCode("import java.io.BufferedReader;\nimport java.io.InputStreamReader;\nimport java.io.PrintWriter;\n\npublic class Main {\n    public static void main(String[] args) throws Exception {\n        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));\n        PrintWriter out = new PrintWriter(System.out);\n        String line = reader.readLine();\n        if (line != null && !line.trim().isEmpty()) {\n            out.println(\"Hello, \" + line.trim() + \"!\");\n        } else {\n            out.println(\"Hello, Competitive Programmer from Nucleus!\");\n        }\n        out.flush();\n    }\n}")
                .build());

        // Java 24
        register(LanguageConfigDto.builder()
                .id("java24").name("Java 24").version("OpenJDK 24").monacoLanguage("java")
                .defaultFileName("Main.java").extension(".java").category(LanguageCategory.JVM)
                .pistonLanguage("java").pistonVersion("24.0.0").judge0Id(91).iconColor("#B07219")
                .templateCode("import java.io.BufferedReader;\nimport java.io.InputStreamReader;\nimport java.io.PrintWriter;\n\npublic class Main {\n    public static void main(String[] args) throws Exception {\n        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));\n        PrintWriter out = new PrintWriter(System.out);\n        String line = reader.readLine();\n        if (line != null && !line.trim().isEmpty()) {\n            out.println(\"Hello, \" + line.trim() + \"!\");\n        } else {\n            out.println(\"Hello, Competitive Programmer from Nucleus!\");\n        }\n        out.flush();\n    }\n}")
                .build());


        // C
        register(LanguageConfigDto.builder()
                .id("c").name("C").version("C17 (GCC 14.1)").monacoLanguage("c")
                .defaultFileName("solution.c").extension(".c").category(LanguageCategory.SYSTEMS)
                .pistonLanguage("c").pistonVersion("10.2.0").judge0Id(50).iconColor("#555555")
                .templateCode("#include <stdio.h>\n\nint main() {\n    char input[256];\n    if (scanf(\"%255s\", input) == 1) {\n        printf(\"Hello, %s!\\n\", input);\n    } else {\n        printf(\"Hello, Competitive Programmer from Nucleus!\\n\");\n    }\n    return 0;\n}")
                .build());

        // Rust
        register(LanguageConfigDto.builder()
                .id("rust").name("Rust").version("Rust 1.78.0").monacoLanguage("rust")
                .defaultFileName("main.rs").extension(".rs").category(LanguageCategory.POPULAR)
                .pistonLanguage("rust").pistonVersion("1.68.2").judge0Id(73).iconColor("#DEA584")
                .templateCode("use std::io::{self, BufRead};\n\nfn main() {\n    let stdin = io::stdin();\n    let mut lines = stdin.lock().lines();\n    if let Some(Ok(line)) = lines.next() {\n        let trimmed = line.trim();\n        if !trimmed.is_empty() {\n            println!(\"Hello, {}!\", trimmed);\n            return;\n        }\n    }\n    println!(\"Hello, Competitive Programmer from Nucleus!\");\n}")
                .build());

        // Go
        register(LanguageConfigDto.builder()
                .id("go").name("Go").version("Go 1.22.3").monacoLanguage("go")
                .defaultFileName("main.go").extension(".go").category(LanguageCategory.POPULAR)
                .pistonLanguage("go").pistonVersion("1.16.2").judge0Id(60).iconColor("#00ADD8")
                .templateCode("package main\n\nimport (\n\t\"bufio\"\n\t\"fmt\"\n\t\"os\"\n\t\"strings\"\n)\n\nfunc main() {\n\tscanner := bufio.NewScanner(os.Stdin)\n\tif scanner.Scan() {\n\t\ttext := strings.TrimSpace(scanner.Text())\n\t\tif text != \"\" {\n\t\t\tfmt.Printf(\"Hello, %s!\\n\", text)\n\t\t\treturn\n\t\t}\n\t}\n\tfmt.Println(\"Hello, Competitive Programmer from Nucleus!\")\n}")
                .build());

        // JavaScript
        register(LanguageConfigDto.builder()
                .id("javascript").name("JavaScript").version("Node.js 20 LTS").monacoLanguage("javascript")
                .defaultFileName("index.js").extension(".js").category(LanguageCategory.WEB)
                .pistonLanguage("javascript").pistonVersion("18.15.0").judge0Id(63).iconColor("#F7DF1E")
                .templateCode("const fs = require('fs');\nconst input = fs.readFileSync(0, 'utf-8').trim();\nif (input) {\n    console.log(`Hello, ${input}!`);\n} else {\n    console.log(\"Hello, Competitive Programmer from Nucleus!\");\n}")
                .build());

        // TypeScript
        register(LanguageConfigDto.builder()
                .id("typescript").name("TypeScript").version("TypeScript 5.4").monacoLanguage("typescript")
                .defaultFileName("index.ts").extension(".ts").category(LanguageCategory.WEB)
                .pistonLanguage("typescript").pistonVersion("5.0.3").judge0Id(74).iconColor("#3178C6")
                .templateCode("import * as fs from 'fs';\nconst input: string = fs.readFileSync(0, 'utf-8').trim();\nif (input) {\n    console.log(`Hello, ${input}!`);\n} else {\n    console.log(\"Hello, Competitive Programmer from Nucleus!\");\n}")
                .build());

        // C#
        register(LanguageConfigDto.builder()
                .id("csharp").name("C#").version(".NET 8.0").monacoLanguage("csharp")
                .defaultFileName("Program.cs").extension(".cs").category(LanguageCategory.POPULAR)
                .pistonLanguage("csharp").pistonVersion("6.12.0").judge0Id(51).iconColor("#178600")
                .templateCode("using System;\n\npublic class Program {\n    public static void Main() {\n        string input = Console.ReadLine();\n        if (!string.IsNullOrWhiteSpace(input)) {\n            Console.WriteLine($\"Hello, {input.Trim()}!\");\n        } else {\n            Console.WriteLine(\"Hello, Competitive Programmer from Nucleus!\");\n        }\n    }\n}")
                .build());

        // Kotlin
        register(LanguageConfigDto.builder()
                .id("kotlin").name("Kotlin").version("Kotlin 2.0").monacoLanguage("kotlin")
                .defaultFileName("Main.kt").extension(".kt").category(LanguageCategory.JVM)
                .pistonLanguage("kotlin").pistonVersion("1.8.20").judge0Id(78).iconColor("#A97BFF")
                .templateCode("import java.util.Scanner\n\nfun main() {\n    val scanner = Scanner(System.`in`)\n    if (scanner.hasNextLine()) {\n        val input = scanner.nextLine().trim()\n        if (input.isNotEmpty()) {\n            println(\"Hello, $input!\")\n            return\n        }\n    }\n    println(\"Hello, Competitive Programmer from Nucleus!\")\n}")
                .build());

        // Swift
        register(LanguageConfigDto.builder()
                .id("swift").name("Swift").version("Swift 5.10").monacoLanguage("swift")
                .defaultFileName("main.swift").extension(".swift").category(LanguageCategory.POPULAR)
                .pistonLanguage("swift").pistonVersion("5.3.3").judge0Id(83).iconColor("#F05138")
                .templateCode("import Foundation\n\nif let line = readLine(), !line.trimmingCharacters(in: .whitespacesAndNewlines).isEmpty {\n    print(\"Hello, \\(line.trimmingCharacters(in: .whitespacesAndNewlines))!\")\n} else {\n    print(\"Hello, Competitive Programmer from Nucleus!\")\n}")
                .build());

        // Ruby
        register(LanguageConfigDto.builder()
                .id("ruby").name("Ruby").version("Ruby 3.3").monacoLanguage("ruby")
                .defaultFileName("main.rb").extension(".rb").category(LanguageCategory.SCRIPTING)
                .pistonLanguage("ruby").pistonVersion("3.0.1").judge0Id(72).iconColor("#701516")
                .templateCode("input = gets\nif input && !input.strip.empty?\n  puts \"Hello, #{input.strip}!\"\nelse\n  puts \"Hello, Competitive Programmer from Nucleus!\"\nend")
                .build());

        // PHP
        register(LanguageConfigDto.builder()
                .id("php").name("PHP").version("PHP 8.3").monacoLanguage("php")
                .defaultFileName("main.php").extension(".php").category(LanguageCategory.WEB)
                .pistonLanguage("php").pistonVersion("8.2.3").judge0Id(68).iconColor("#4F5D95")
                .templateCode("<?php\n$input = trim(fgets(STDIN));\nif (!empty($input)) {\n    echo \"Hello, \" . $input . \"!\\n\";\n} else {\n    echo \"Hello, Competitive Programmer from Nucleus!\\n\";\n}\n?>")
                .build());

        // Scala
        register(LanguageConfigDto.builder()
                .id("scala").name("Scala").version("Scala 3.4").monacoLanguage("scala")
                .defaultFileName("Main.scala").extension(".scala").category(LanguageCategory.JVM)
                .pistonLanguage("scala").pistonVersion("3.2.2").judge0Id(81).iconColor("#DC322F")
                .templateCode("import scala.io.StdIn\n\nobject Main {\n  def main(args: Array[String]): Unit = {\n    val input = StdIn.readLine()\n    if (input != null && input.trim.nonEmpty) {\n      println(s\"Hello, ${input.trim}!\")\n    } else {\n      println(\"Hello, Competitive Programmer from Nucleus!\")\n    }\n  }\n}")
                .build());

        // Haskell
        register(LanguageConfigDto.builder()
                .id("haskell").name("Haskell").version("GHC 9.8").monacoLanguage("haskell")
                .defaultFileName("Main.hs").extension(".hs").category(LanguageCategory.FUNCTIONAL)
                .pistonLanguage("haskell").pistonVersion("9.0.1").judge0Id(61).iconColor("#5E5086")
                .templateCode("module Main where\n\nimport System.IO\n\nmain :: IO ()\nmain = do\n    eof <- isEOF\n    if eof\n        then putStrLn \"Hello, Competitive Programmer from Nucleus!\"\n        else do\n            input <- getLine\n            putStrLn (\"Hello, \" ++ input ++ \"!\")")
                .build());

        // Dart
        register(LanguageConfigDto.builder()
                .id("dart").name("Dart").version("Dart 3.4").monacoLanguage("dart")
                .defaultFileName("main.dart").extension(".dart").category(LanguageCategory.POPULAR)
                .pistonLanguage("dart").pistonVersion("2.19.6").judge0Id(90).iconColor("#00B4AB")
                .templateCode("import 'dart:io';\n\nvoid main() {\n  String? line = stdin.readLineSync();\n  if (line != null && line.trim().isNotEmpty) {\n    print('Hello, ${line.trim()}!');\n  } else {\n    print('Hello, Competitive Programmer from Nucleus!');\n  }\n}")
                .build());

        // R
        register(LanguageConfigDto.builder()
                .id("r").name("R").version("R 4.4").monacoLanguage("r")
                .defaultFileName("main.r").extension(".r").category(LanguageCategory.SCRIPTING)
                .pistonLanguage("r").pistonVersion("4.1.1").judge0Id(80).iconColor("#198CE7")
                .templateCode("input <- readLines('stdin', warn = FALSE)\nif (length(input) > 0 && nchar(trimws(input[1])) > 0) {\n  cat(paste0(\"Hello, \", trimws(input[1]), \"!\\n\"))\n} else {\n  cat(\"Hello, Competitive Programmer from Nucleus!\\n\")\n}")
                .build());

        // Julia
        register(LanguageConfigDto.builder()
                .id("julia").name("Julia").version("Julia 1.10").monacoLanguage("julia")
                .defaultFileName("main.jl").extension(".jl").category(LanguageCategory.FUNCTIONAL)
                .pistonLanguage("julia").pistonVersion("1.8.5").judge0Id(91).iconColor("#A270BA")
                .templateCode("if !eof(stdin)\n    line = strip(readline(stdin))\n    if !isempty(line)\n        println(\"Hello, $line!\")\n        exit()\n    end\nend\nprintln(\"Hello, Competitive Programmer from Nucleus!\")")
                .build());

        // Elixir
        register(LanguageConfigDto.builder()
                .id("elixir").name("Elixir").version("Elixir 1.16").monacoLanguage("elixir")
                .defaultFileName("main.exs").extension(".exs").category(LanguageCategory.FUNCTIONAL)
                .pistonLanguage("elixir").pistonVersion("1.11.3").judge0Id(57).iconColor("#6E4A7E")
                .templateCode("input = IO.read(:stdio, :line)\ncase input do\n  :eof -> IO.puts(\"Hello, Competitive Programmer from Nucleus!\")\n  text -> IO.puts(\"Hello, #{String.trim(text)}!\")\nend")
                .build());

        // Erlang
        register(LanguageConfigDto.builder()
                .id("erlang").name("Erlang").version("OTP 26").monacoLanguage("erlang")
                .defaultFileName("main.erl").extension(".erl").category(LanguageCategory.FUNCTIONAL)
                .pistonLanguage("erlang").pistonVersion("23.0.0").judge0Id(58).iconColor("#B83998")
                .templateCode("-module(main).\n-export([start/0]).\n\nstart() ->\n    case io:get_line(\"\") of\n        eof -> io:format(\"Hello, Competitive Programmer from Nucleus!~n\");\n        Line -> io:format(\"Hello, ~s!~n\", [string:trim(Line)])\n    end.")
                .build());

        // Clojure
        register(LanguageConfigDto.builder()
                .id("clojure").name("Clojure").version("Clojure 1.11").monacoLanguage("clojure")
                .defaultFileName("main.clj").extension(".clj").category(LanguageCategory.JVM)
                .pistonLanguage("clojure").pistonVersion("1.10.3").judge0Id(86).iconColor("#5881D8")
                .templateCode("(ns main (:require [clojure.string :as str]))\n(defn -main [& args]\n  (let [input (read-line)]\n    (if (and input (not (str/blank? input)))\n      (println (str \"Hello, \" (str/trim input) \"!\"))\n      (println \"Hello, Competitive Programmer from Nucleus!\"))))\n(-main)")
                .build());

        // Lua
        register(LanguageConfigDto.builder()
                .id("lua").name("Lua").version("Lua 5.4").monacoLanguage("lua")
                .defaultFileName("main.lua").extension(".lua").category(LanguageCategory.SCRIPTING)
                .pistonLanguage("lua").pistonVersion("5.4.4").judge0Id(64).iconColor("#000080")
                .templateCode("local input = io.read()\nif input and input:match(\"%S\") then\n    print(string.format(\"Hello, %s!\", input:match(\"^%s*(.-)%s*$\")))\nelse\n    print(\"Hello, Competitive Programmer from Nucleus!\")\nend")
                .build());

        // Perl
        register(LanguageConfigDto.builder()
                .id("perl").name("Perl").version("Perl 5.38").monacoLanguage("perl")
                .defaultFileName("main.pl").extension(".pl").category(LanguageCategory.SCRIPTING)
                .pistonLanguage("perl").pistonVersion("5.36.0").judge0Id(85).iconColor("#0298C3")
                .templateCode("use strict;\nuse warnings;\nmy $input = <STDIN>;\nif (defined $input) {\n    chomp($input);\n    $input =~ s/^\\s+|\\s+$//g;\n    if (length($input) > 0) {\n        print \"Hello, $input!\\n\";\n        exit 0;\n    }\n}\nprint \"Hello, Competitive Programmer from Nucleus!\\n\";")
                .build());

        // Zig
        register(LanguageConfigDto.builder()
                .id("zig").name("Zig").version("Zig 0.13").monacoLanguage("zig")
                .defaultFileName("main.zig").extension(".zig").category(LanguageCategory.SYSTEMS)
                .pistonLanguage("zig").pistonVersion("0.10.1").judge0Id(89).iconColor("#EC915C")
                .templateCode("const std = @import(\"std\");\npub fn main() !void {\n    const stdin = std.io.getStdIn().reader();\n    const stdout = std.io.getStdOut().writer();\n    var buffer: [256]u8 = undefined;\n    if (try stdin.readUntilDelimiterOrEof(&buffer, '\\n')) |line| {\n        const trimmed = std.mem.trim(u8, line, \" \\r\\t\");\n        if (trimmed.len > 0) {\n            try stdout.print(\"Hello, {s}!\\n\", .{trimmed});\n            return;\n        }\n    }\n    try stdout.print(\"Hello, Competitive Programmer from Nucleus!\\n\", .{});\n}")
                .build());

        // Nim
        register(LanguageConfigDto.builder()
                .id("nim").name("Nim").version("Nim 2.0").monacoLanguage("nim")
                .defaultFileName("main.nim").extension(".nim").category(LanguageCategory.SYSTEMS)
                .pistonLanguage("nim").pistonVersion("1.6.12").judge0Id(88).iconColor("#FFE953")
                .templateCode("import strutils\ntry:\n  let input = stdin.readLine().strip()\n  if input.len > 0:\n    echo \"Hello, \", input, \"!\"\n  else:\n    echo \"Hello, Competitive Programmer from Nucleus!\"\nexcept EOFError:\n  echo \"Hello, Competitive Programmer from Nucleus!\"")
                .build());

        // D
        register(LanguageConfigDto.builder()
                .id("d").name("D").version("DMD 2.108").monacoLanguage("d")
                .defaultFileName("main.d").extension(".d").category(LanguageCategory.SYSTEMS)
                .pistonLanguage("d").pistonVersion("2.102.2").judge0Id(56).iconColor("#BA595E")
                .templateCode("import std.stdio;\nimport std.string;\nvoid main() {\n    string input = readln();\n    if (input !is null && input.strip().length > 0) {\n        writeln(\"Hello, \", input.strip(), \"!\");\n    } else {\n        writeln(\"Hello, Competitive Programmer from Nucleus!\");\n    }\n}")
                .build());

        // OCaml
        register(LanguageConfigDto.builder()
                .id("ocaml").name("OCaml").version("OCaml 5.1").monacoLanguage("ocaml")
                .defaultFileName("main.ml").extension(".ml").category(LanguageCategory.FUNCTIONAL)
                .pistonLanguage("ocaml").pistonVersion("4.12.0").judge0Id(65).iconColor("#EE6A56")
                .templateCode("let () =\n  try\n    let input = String.trim (read_line ()) in\n    if String.length input > 0 then\n      Printf.printf \"Hello, %s!\\n\" input\n    else\n      Printf.printf \"Hello, Competitive Programmer from Nucleus!\\n\"\n  with End_of_file ->\n    Printf.printf \"Hello, Competitive Programmer from Nucleus!\\n\"")
                .build());

        // F#
        register(LanguageConfigDto.builder()
                .id("fsharp").name("F#").version(".NET 8.0").monacoLanguage("fsharp")
                .defaultFileName("Program.fs").extension(".fs").category(LanguageCategory.FUNCTIONAL)
                .pistonLanguage("fsharp").pistonVersion("5.0.0").judge0Id(87).iconColor("#B845FC")
                .templateCode("open System\n[<EntryPoint>]\nlet main argv =\n    let input = Console.ReadLine()\n    if not (String.IsNullOrWhiteSpace(input)) then\n        printfn \"Hello, %s!\" (input.Trim())\n    else\n        printfn \"Hello, Competitive Programmer from Nucleus!\"\n    0")
                .build());

        // Crystal
        register(LanguageConfigDto.builder()
                .id("crystal").name("Crystal").version("Crystal 1.12").monacoLanguage("crystal")
                .defaultFileName("main.cr").extension(".cr").category(LanguageCategory.SYSTEMS)
                .pistonLanguage("crystal").pistonVersion("1.7.3").judge0Id(92).iconColor("#000100")
                .templateCode("input = gets\nif input && !input.strip.empty?\n  puts \"Hello, #{input.strip}!\"\nelse\n  puts \"Hello, Competitive Programmer from Nucleus!\"\nend")
                .build());

        // Fortran
        register(LanguageConfigDto.builder()
                .id("fortran").name("Fortran").version("GFortran 14").monacoLanguage("fortran")
                .defaultFileName("main.f90").extension(".f90").category(LanguageCategory.SYSTEMS)
                .pistonLanguage("fortran").pistonVersion("10.2.0").judge0Id(59).iconColor("#734F96")
                .templateCode("PROGRAM NucleusCP\n    IMPLICIT NONE\n    CHARACTER(LEN=100) :: name\n    INTEGER :: io_stat\n    READ(*, '(A)', IOSTAT=io_stat) name\n    IF (io_stat == 0 .AND. LEN_TRIM(name) > 0) THEN\n        WRITE(*, '(A, A, A)') 'Hello, ', TRIM(name), '!'\n    ELSE\n        WRITE(*, '(A)') 'Hello, Competitive Programmer from Nucleus!'\n    END IF\nEND PROGRAM NucleusCP")
                .build());

        // Pascal
        register(LanguageConfigDto.builder()
                .id("pascal").name("Pascal").version("Free Pascal 3.2").monacoLanguage("pascal")
                .defaultFileName("main.pas").extension(".pas").category(LanguageCategory.LEGACY)
                .pistonLanguage("pascal").pistonVersion("3.2.2").judge0Id(67).iconColor("#E3F171")
                .templateCode("program NucleusCP;\nuses sysutils;\nvar input: string;\nbegin\n  if not SeekEOF then begin\n    ReadLn(input);\n    if Length(Trim(input)) > 0 then WriteLn('Hello, ', Trim(input), '!')\n    else WriteLn('Hello, Competitive Programmer from Nucleus!');\n  end else WriteLn('Hello, Competitive Programmer from Nucleus!');\nend.")
                .build());

        // Groovy
        register(LanguageConfigDto.builder()
                .id("groovy").name("Groovy").version("Groovy 4.0").monacoLanguage("groovy")
                .defaultFileName("main.groovy").extension(".groovy").category(LanguageCategory.JVM)
                .pistonLanguage("groovy").pistonVersion("3.0.7").judge0Id(84).iconColor("#4298B8")
                .templateCode("def reader = new BufferedReader(new InputStreamReader(System.in))\ndef line = reader.readLine()\nif (line && line.trim()) {\n    println \"Hello, ${line.trim()}!\"\n} else {\n    println \"Hello, Competitive Programmer from Nucleus!\"\n}")
                .build());

        // Bash
        register(LanguageConfigDto.builder()
                .id("bash").name("Bash").version("Bash 5.2").monacoLanguage("shell")
                .defaultFileName("script.sh").extension(".sh").category(LanguageCategory.SCRIPTING)
                .pistonLanguage("bash").pistonVersion("5.2.0").judge0Id(46).iconColor("#89E051")
                .templateCode("#!/usr/bin/env bash\nread -r input\nif [ -n \"$input\" ]; then\n    echo \"Hello, $input!\"\nelse\n    echo \"Hello, Competitive Programmer from Nucleus!\"\nfi")
                .build());

        // Assembly (NASM)
        register(LanguageConfigDto.builder()
                .id("nasm").name("Assembly (NASM x86_64)").version("NASM 2.16").monacoLanguage("nasm")
                .defaultFileName("main.asm").extension(".asm").category(LanguageCategory.SYSTEMS)
                .pistonLanguage("nasm64").pistonVersion("2.15.5").judge0Id(45).iconColor("#6E4C13")
                .templateCode("section .data\n    msg db \"Hello, Competitive Programmer from Nucleus!\", 10\n    len equ $ - msg\nsection .text\n    global _start\n_start:\n    mov rax, 1\n    mov rdi, 1\n    mov rsi, msg\n    mov rdx, len\n    syscall\n    mov rax, 60\n    xor rdi, rdi\n    syscall")
                .build());

        // COBOL
        register(LanguageConfigDto.builder()
                .id("cobol").name("COBOL").version("GnuCOBOL 3.2").monacoLanguage("cobol")
                .defaultFileName("main.cbl").extension(".cbl").category(LanguageCategory.LEGACY)
                .pistonLanguage("cobol").pistonVersion("3.1.2").judge0Id(77).iconColor("#005A9C")
                .templateCode("       IDENTIFICATION DIVISION.\n       PROGRAM-ID. NUCLEUS-CP.\n       DATA DIVISION.\n       WORKING-STORAGE SECTION.\n       01 USER-NAME PIC X(50) VALUE SPACES.\n       PROCEDURE DIVISION.\n           ACCEPT USER-NAME.\n           IF USER-NAME = SPACES\n               DISPLAY \"Hello, Competitive Programmer from Nucleus!\"\n           ELSE\n               DISPLAY \"Hello, \" FUNCTION TRIM(USER-NAME) \"!\"\n           END-IF.\n           STOP RUN.")
                .build());

        // Racket
        register(LanguageConfigDto.builder()
                .id("racket").name("Racket").version("Racket 8.12").monacoLanguage("scheme")
                .defaultFileName("main.rkt").extension(".rkt").category(LanguageCategory.FUNCTIONAL)
                .pistonLanguage("racket").pistonVersion("7.9.0").judge0Id(93).iconColor("#3E5C9A")
                .templateCode("#lang racket\n(require racket/string)\n\n(define (main)\n  (define line (read-line))\n  (if (and line (not (string=? (string-trim line) \"\")))\n      (printf \"Hello, ~a!\\n\" (string-trim line))\n      (printf \"Hello, Competitive Programmer from Nucleus!\\n\")))\n\n(main)")
                .build());
    }

    private void register(LanguageConfigDto config) {
        catalog.put(config.getId().toLowerCase(), config);
    }

    public List<LanguageConfigDto> getAllLanguages() {
        return new ArrayList<>(catalog.values());
    }

    public Optional<LanguageConfigDto> getLanguageById(String languageId) {
        if (languageId == null) return Optional.empty();
        return Optional.ofNullable(catalog.get(languageId.toLowerCase()));
    }
}