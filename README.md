# Sweep line in Kotlin

Accumulate occupancy deltas in timestamp order. Grouping simultaneous events lets back-to-back meetings reuse a room.

## Big O complexity

O(n log(n+1)) worst-case time and O(n) auxiliary space.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
2
```
