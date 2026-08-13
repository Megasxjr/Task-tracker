# Task Tracker CLI

A simple command-line task tracker built in Java. Add, update, delete, and mark tasks as done or in-progress, all persisted to a local JSON file — no external libraries used for JSON handling or the CLI itself.

Built as a self-directed project to practice working with the filesystem, command-line arguments, and hand-rolled JSON serialization/parsing.

## Features

- Add, update, and delete tasks
- Mark a task as in-progress or done
- List all tasks
- List only tasks that are done
- List only tasks that are not done
- List only tasks that are in-progress
- Tasks persist between runs via a `tasks.json` file in the working directory, created automatically if it doesn't exist

## Requirements

- Java (JDK 8 or later)

## Project structure

```
src/
  TaskTracker/
    Task.java
    TaskTracker.java
```

`TaskTracker.java` and `Task.java` live inside a `TaskTracker` package, so compiling and running requires referencing the package path (see below).

## Compiling

From the `src` directory:

```
javac TaskTracker/*.java
```

## Running

From the `src` directory, using the fully-qualified class name:

```
java TaskTracker.TaskTracker <command> [arguments]
```

### Commands

| Command | Example | Description |
|---|---|---|
| `add` | `java TaskTracker.TaskTracker add "buy milk"` | Adds a new task with the given description |
| `delete` | `java TaskTracker.TaskTracker delete 1` | Deletes the task with the given ID |
| `update` | `java TaskTracker.TaskTracker update 1 "buy oat milk"` | Updates the description of the task with the given ID |
| `markDone` | `java TaskTracker.TaskTracker markDone 1` | Marks the task with the given ID as done |
| `markInProgress` | `java TaskTracker.TaskTracker markInProgress 1` | Marks the task with the given ID as in-progress |
| `list` | `java TaskTracker.TaskTracker list` | Lists all tasks |
| `listDone` | `java TaskTracker.TaskTracker listDone` | Lists only tasks marked done |
| `listInProgress` | `java TaskTracker.TaskTracker listInProgress` | Lists only tasks marked in-progress |
| `listNotDone` | `java TaskTracker.TaskTracker listNotDone` | Lists all tasks that aren't done |

## Example session

```
> java TaskTracker.TaskTracker add "buy milk"
Added task: buy milk

> java TaskTracker.TaskTracker add "walk dog"
Added task: walk dog

> java TaskTracker.TaskTracker markDone 0
Marked task with ID: 0 as done

> java TaskTracker.TaskTracker list
ID: 0, Description: buy milk, Status: done
ID: 1, Description: walk dog, Status: todo
```

## How it works

- Tasks are stored in memory as a list of `Task` objects (id, description, status) while the program runs.
- On every run, the existing `tasks.json` file is read and manually parsed back into `Task` objects before the requested command executes.
- Any command that changes the task list (add, delete, update, mark) writes the full, updated list back to `tasks.json` before the program exits.
- JSON is built and parsed manually with string operations (`substring`, `split`) rather than a library, per the project's constraints.

## Known limitations

- Task IDs are generated from the current list size, so deleting a task and then adding a new one can produce a duplicate ID. A dedicated ID counter would fix this in a future version.
