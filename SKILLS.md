# Custom Skills for Algorithm Project

## Overview

This document defines **custom slash commands** (skills) that can be used with Cline to interactively explore and analyze your algorithm project (`/home/carl/workspace/algorithm`). These skills leverage the existing Java codebase, LeetCode problems, data structures, and sorting algorithms.

---

## Types

### Command Structure
```java
@Command(name = "/<command-name>", description = "<description>")
public void execute(String[] args) {
    // Skill implementation logic
}
```

**Supported Commands:**
- `/list-sorts` - List all sorting algorithm implementations
- `/find-problem <tag>` - Find LeetCode problems by tag (e.g., "array", "tree")
- `/analyze-datastructure <name>` - Analyze a specific data structure
- `/explain-algorithm <file>` - Explain an algorithm implementation
- `/test-run <class-name>` - Run tests for a specific class

---

## Files

### New Files to Create

#### 1. `SKILLS.md` (This File) ✅ Created
**Path:** `/home/carl/workspace/algorithm/SKILLS.md`  
**Purpose:** Documentation of all available custom skills and their usage examples.

#### 2. `.cline-skills.json` ✅ Created
**Path:** `/home/carl/workspace/algorithm/.cline-skills.json`  
**Purpose:** JSON configuration file defining custom slash commands for Cline to recognize.

```json
{
  "skills": [
    {
      "name": "list-sorts",
      "description": "List all sorting algorithm implementations in the project",
      "aliases": ["sorts", "sorting"],
      "category": "exploration"
    },
    {
      "name": "find-problem",
      "description": "Find LeetCode problems by tag or keyword",
      "aliases": ["leetcode", "problems", "lc"],
      "category": "search"
    },
    {
      "name": "analyze-datastructure",
      "description": "Analyze a specific data structure implementation",
      "aliases": ["datastructure", "ds", "struct"],
      "category": "analysis"
    },
    {
      "name": "explain-algorithm",
      "description": "Explain how an algorithm works with step-by-step breakdown",
      "aliases": ["explain", "algo-explain"],
      "category": "documentation"
    },
    {
      "name": "test-run",
      "description": "Run tests for a specific test class",
      "aliases": ["run-test", "execute-tests"],
      "category": "testing"
    }
  ]
}
---

## Classes (If Building Custom Plugin)

#### 1. `SkillCommandRegistry`
**Path:** `/home/carl/workspace/algorithm/src/main/java/com/algorithm/util/SkillCommandRegistry.java`  
**Purpose:** Central registry for skill commands.

**Key Methods:**
- `registerSkill(String name, SkillHandler handler)`
- `getAvailableSkills()` → List<SkillDefinition>
- `executeSkill(String commandName, String[] args)`

#### 2. `SkillHandler` Interface
```java
public interface SkillHandler {
    void execute(String[] args);
    String getCommandName();
}
```

---

## Dependencies

### No New External Dependencies Required

The skills leverage existing project capabilities:
- Maven build system (for test execution)
- Existing Java files and tests
- File system for exploration

**Optional Enhancement:**
Add `junit-jupiter` if not already present (already in pom.xml ✅).

---

## Testing (If Building Custom Plugin)

### Test Files to Create

#### 1. `SkillCommandRegistryTest.java`
```java
@Test
public void testListSorts() {
    SkillCommandRegistry registry = new SkillCommandRegistry();
    List<String> sorts = registry.listSorts();
    assertTrue(sorts.contains("MergeSort"));
}
```

#### 2. `SkillHandlerTest.java`
- Test all skill handlers with sample arguments
- Verify command name extraction
- Test edge cases (empty args, invalid commands)

---

## Implementation Order

### Phase 1: Documentation ✅ COMPLETE
1. ✅ Create `SKILLS.md` (this document)
2. ✅ Create `.cline-skills.json` configuration file

### Phase 2: Java Utility Classes (Optional - If Building Custom Plugin)
3. Create `SkillHandler.java` interface
4. Create `SkillCommandRegistry.java` class
5. Implement individual skill handlers

### Phase 3: Testing (If Building Custom Plugin)
6. Create test classes for registry and handlers
7. Run tests with Maven

### Phase 4: Integration (If Building VS Code Extension)
8. Package as JAR
9. Configure VS Code extension host
10. Register slash commands in `package.json`

---

## Usage Examples

After setup, you can use these skills in Cline:

```bash
# List all sorting algorithms
/list-sorts

# Find LeetCode problems about trees
/find-problem tree

# Analyze LinkedList implementation
/analyze-datastructure LinkedList

# Explain MergeSort algorithm
/explain-algorithm MergeSort

# Run tests for QuickSortTest
/test-run QuickSortTest
```

---

## Summary

This plan provides a structured approach to creating custom skills for your algorithm project. The documentation (`SKILLS.md`) and configuration (`.cline-skills.json`) files have been created immediately without any Java code changes. If you want to build a full VS Code extension with slash commands, the Java utility classes and tests will need to be implemented as well.

**Important Note:** These custom skills are for **your project documentation**. The actual `/` slash command feature is part of the Cline VS Code extension itself, which would require developing a custom extension to add new slash commands.
```

#### 3. `src/main/java/com/algorithm/util/SkillCommandRegistry.java` (Optional)
**Path:** `/home/carl/workspace/algorithm/src/main/java/com/algorithm/util/SkillCommandRegistry.java`  
**Purpose:** Utility class for skill command registration (if building custom VS Code extension).

---

## Functions (If Building Custom Plugin)

#### 1. `listSorts()` - List Sorting Algorithms
```java
public void listSorts() {
    // Returns: CountingSort, HeapSort, QuickSort, MergeSort
}
```

#### 2. `findProblem(String tag)` - Find LeetCode Problems
```java
public void findProblem(String tag) {
    // Searches main/java for files matching tag patterns
}
```

#### 3. `analyzeDataStructure(String name)` - Analyze Data Structure
```java
public void analyzeDataStructure(String name) {
    // Provides structure overview, methods, and complexity analysis
}
```
