# Spring Boot Cake Baker Dependency Injection Demo

A Spring Boot project demonstrating Dependency Injection and Bean Selection using a real-world Cake Baker example.

## Overview

This project simulates a cake baking system where different frosting and syrup implementations can be injected into the CakeBaker class using Spring Dependency Injection.

## Concepts Covered

* Spring IoC Container
* Dependency Injection
* Constructor Injection
* Interface-based Design
* Multiple Bean Implementations
* Bean Selection using `@Qualifier`
* `@Component` Annotation

## Project Structure

### CakeBaker

Main service responsible for preparing a cake.

### Frosting Interface

Defines frosting behavior.

Implementations:

* ChocolateFrosting
* StrawberryFrosting

### Syrup Interface

Defines syrup behavior.

Implementations:

* ChocolateSyrup
* StrawberrySyrup

## Technologies Used

* Java 17
* Spring Boot
* Maven

## Learning Outcomes

* Understanding Dependency Injection in Spring
* Working with multiple implementations of an interface
* Resolving bean ambiguity using `@Qualifier`
* Building loosely coupled applications

## Run the Project

```bash
mvn spring-boot:run
```

## Author

Ankit Shaw
