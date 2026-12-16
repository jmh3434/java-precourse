# Java Precourse

Lessons I wrote in 2021 for students about to start iOS and Android development. The goal is to get comfortable with the big ideas first, so the language and the tools feel easier later.

It starts with how apps, servers and databases fit together, then moves into object oriented programming, design patterns and algorithms. Each idea starts with something familiar, like a cookie cutter, a coffee order or a weather station.

## Lessons

| # | Lesson | Assignment | Code |
| --- | --- | --- | --- |
| 1 | [Introduction](lessons/01-introduction.md) |  |  |
| 2 | [Front End and Backend Development](lessons/02-front-end-and-backend-development.md) |  |  |
| 3 | [Database](lessons/03-database.md) | Yes |  |
| 4 | [API](lessons/04-api.md) |  |  |
| 5 | [Android Studio for Java Development](lessons/05-android-studio-for-java-development.md) |  |  |
| 6 | [Object Oriented Programming](lessons/06-object-oriented-programming.md) |  |  |
| 7 | [Access Control](lessons/07-access-control.md) |  |  |
| 8 | [Programming Paradigms](lessons/08-programming-paradigms.md) |  |  |
| 9 | [Model View Controller](lessons/09-model-view-controller.md) |  |  |
| 10 | [Delegation Pattern](lessons/10-delegation-pattern.md) | Yes | [Run it](examples/DelegationDemonstration.java) |
| 11 | [Singleton Pattern In Java](lessons/11-singleton-pattern-in-java.md) |  | [Run it](examples/Singleton.java) |
| 12 | [Strategy Pattern](lessons/12-strategy-pattern.md) | Yes | [Run it](examples/StrategyPattern.java) |
| 13 | [Decorator Pattern](lessons/13-decorator-pattern.md) |  | [Run it](examples/Decorator.java) |
| 14 | [Observer-Observable Pattern](lessons/14-observer-observable-pattern.md) |  | [Run it](examples/ObserverPattern.java) |
| 15 | [Algorithms and Big O](lessons/15-algorithms-and-big-o.md) | Yes | [Run it](examples/QuickSort.java) |
| 16 | [Decision Making](lessons/16-decision-making.md) | Yes |  |

## Run the examples

You need Java 17 or newer.

```
java examples/Decorator.java
```

## About this version

I cleaned this up in December 2026 with help from Claude Code. The lessons were split into pages, the diagrams were redrawn, and every example in `examples/` was run. That turned up a few bugs in my original code, like a Singleton that wasn't actually thread safe. Those are fixed now.

The design pattern lessons were inspired by *Head First Java* by Kathy Sierra and Bert Bates.
