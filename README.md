# File Cabinet Solution

Implementation of a coding task for a recruitment process.  
The goal was to implement a simple structure of **folders** and **multi-folders**, and then provide a class `FileCabinet` that allows searching and counting elements in this structure.

---

## Task Description

We were given the following interfaces:

```java
interface Cabinet {
    Optional<Folder> findFolderByName(String name);
    List<Folder> findFoldersBySize(String size);
    int count();
}

interface Folder {
    String getName();
    String getSize();
}

interface MultiFolder extends Folder {
    List<Folder> getFolders();
}
```

And the class:

```java
public class FileCabinet implements Cabinet {
    private List<Folder> folders;
}
```

### Requirements
- Implement the methods in `FileCabinet`:
    - `findFolderByName(String name)`
    - `findFoldersBySize(String size)`
    - `count()`
- Avoid code duplication by keeping the logic inside `FileCabinet`.
- Take into account `MultiFolder`.

---

## Design Decisions

- The key part of the solution is the private method `flattenFolders(List<Folder>)`,  
  which recursively traverses the structure and returns a **flattened list of all folders**.

- Each public method (`findFolderByName`, `findFoldersBySize`, `count`) uses this method,  
  so the logic is centralized and there is no code duplication.

- Flattening is performed **on demand** inside each method (instead of once in the constructor).  
  This guarantees that the result is always up-to-date, even if the folder structure changes later.

---

## Running the Tests

The project uses **JUnit 5** for unit testing.  
To run the tests:

```bash
mvn test
```

---

## Author

👤 Michał Romak  
📧 m.romak.poczta@gmail.com
