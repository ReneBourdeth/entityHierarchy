# Entity Hierarchy

A Java console program that loads a hierarchy of entities (animals, vehicles, objects...) into a general tree and uses it to answer questions and play guessing games. Final project for CS 241.

## Features

- Builds the tree from a text file with lines like `parent: child, child`
- Lists the subtypes of an entity and finds its most diverse subtype
- Finds the lowest common ancestor of two entities
- Three games: two where the program guesses your entity in up to 7 questions, and a 5-question true/false quiz

## Example

```
List of Subtypes of: car NB = 6
van, limousine, truck, hatchback, city car, roadster,
most diverse subSpecie of car: truck
carnivore
Think of an entity:
Is your entity a inert entity
```

## Tech

Plain Java, no external libraries. Tested with JDK 21.

## Build and run

From the `entityTree` folder, because the program reads `entities_hierarchy.txt` from the current directory:

```
javac -d bin src/entityTree/*.java
java -cp bin entityTree.Main
```

In the games, type `1` for yes and any other number for no.

## Team

Felipe Jorge, Rene Bourdeth, Jeronimo Russo

## My contribution (Rene Bourdeth)

- Wrote the file reader that parses the hierarchy and fills the tree.
- Worked on inserting nodes, so that the tree is built correctly from the file.
- Contributed to the first guessing game.
