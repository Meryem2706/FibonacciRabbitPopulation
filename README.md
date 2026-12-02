# Iterative Fibonacci Population Model

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Topic-Dynamic%20Programming-0969DA?style=for-the-badge)

A **Java** simulation modeling 24-month rabbit population growth using a space-optimized iterative **Fibonacci** sequence.

## Overview
- **O(1) Space Optimization:** Replaces exponential recursion with rolling state variables (`f1`, `f2`) in $O(n)$ time.
- **64-Bit Precision:** Uses `long` integers to prevent overflow across multi-month iterations.

## Run Locally
    javac FibonacciRabbitPopulation.java
    java FibonacciRabbitPopulation
