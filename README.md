# ShopSphere: Inventory Console (Week 1)

A Java console app that manages a product catalog and tracks stock in memory.

## Features
- Add and list products
- Increase and decrease stock; stock can never go negative
- Low stock alert
- Input validation: bad input shows a message instead of crashing

## Requirements
JDK 17 or later

## Compile and run
    javac -d out src/*.java
    java -cp out Main

## Design
| Class | Responsibility |
|-------|----------------|
| `Product` | Product data and stock rules |
| `Inventory` | Stores and searches products |
| `Main` | Menu, input and output |

Prices use `BigDecimal` to avoid floating-point rounding errors.
Data is held in memory and is lost when the program exits.
