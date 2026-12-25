# Mini Validator

A small standalone Java validation library built with runtime annotations, reflection, generics, and a pluggable validator registry. It has no Spring or Hibernate Validator dependency.

## Requirements
- Java 17+ and Maven 3.8+ (the project uses Java 17 APIs; Java 25 can run it too).

## Build and run
```bash
mvn test
mvn -q -DskipTests package
java -cp target/classes org.shirkoubian.miniValidator.demo.DemoApplication
```

## Usage
```java
ValidatorRegistry registry = new ValidatorRegistry();
Validator validator = new ValidatorImpl(registry);
ValidationResult result = validator.validate(customer); // Default group
if (!result.isValid()) result.getErrors().forEach(System.out::println);
```

## Constraints
`@NotNull`, `@NotBlank`, `@NotEmpty`, `@Min`, `@Max`, `@Size`, `@Email`, `@Pattern`, `@Positive`, and cascade marker `@Valid`.

Null semantics: `@NotNull`, `@NotBlank`, and `@NotEmpty` reject null. Optional constraints (`@Min`, `@Max`, `@Size`, `@Email`, `@Pattern`, `@Positive`) accept null so they can be combined with `@NotNull`.

`@Min` and `@Max` preserve the original `min` / `max` double attributes for compatibility and also accept a String-valued `value` for exact decimal thresholds, e.g. `@Min(value = "10.25")` or `@Min(min = 10)`.

## Validation groups
Every constraint defaults to `Default.class`. Define marker interfaces and select them at invocation:
```java
interface OnCreate { }

class Customer {
  @NotBlank(groups = OnCreate.class) private String name;
}
validator.validate(customer, OnCreate.class);
```
Groups are propagated through `@Valid` cascades. A requested group also matches constraints declared on its parent group interface.

## Nested validation and generic containers
`@Valid` cascades into objects, `Iterable` values, map values, arrays, and `Optional` values. Nested errors use paths such as `address.city`, `addresses[0].city`, and `contacts[0].email`. The engine checks concrete declared generic element/value types and reports a `TYPE_MISMATCH` when an unchecked insertion violates the declaration. Type variables and wildcards are handled conservatively using their upper bounds.

## Custom constraints
```java

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Even {
    String message() default "must be even"; 
    Class<?>[] groups() default {Default.class};
}

class EvenValidator implements ConstraintValidator<Even> {
  public boolean isValid(Object value, Even annotation) {
    return value == null || ((Number) value).longValue() % 2 == 0;
  }
}

registry.register(Even.class, new EvenValidator());
```
The engine does not need modification. A custom constraint should expose a `message()` method and may expose `groups()`; constraints without groups belong to `Default`.

## Metadata and concurrency
`MetadataProvider` caches immutable field/constraint metadata in `ClassValue`, including inherited non-static fields. `ClassValue` is appropriate for class-associated metadata and avoids a permanent global strong-key map. The validator and registry are safe for concurrent lookups/registration; custom validator implementations should themselves be thread-safe if shared.

## Supported types
- Numeric constraints: all `Number` implementations that have a finite decimal representation, including primitive wrappers, `BigInteger`, and `BigDecimal`.
- `@Size`: `CharSequence`, `Collection`, `Map`, and arrays.
- `@NotEmpty`: `CharSequence`, `Collection`, `Map`, and arrays.
- `@Valid`: ordinary objects, nested `Iterable`s, map values, object arrays, `Optional<T>`, and nested combinations of these.
- Reflection includes inherited instance fields and skips static/synthetic fields.

## Design notes / limitations
- This is a learning/portfolio project, not a drop-in implementation of Jakarta Bean Validation.
- It validates fields, not JavaBean getter methods or record components.
- It does not implement group sequences, group conversion, composed constraints, constructor/method validation, or message bundles.
- For Java modules, private-field access may require the application module to open its package to this library.
- `@Email` uses a practical structural regex; it does not prove that an address exists or implement every RFC edge case.
- Cycles are stopped on the current recursion path. A shared object referenced from two independent properties is validated at each property path.

## Project layout
- `annotations`: constraints and group markers
- `validators`: built-in and custom validator contract
- `validation`: result/error model and registry
- `metadata`: cached reflection metadata and generic type helpers
- `demo`: runnable example including custom constraint registration
- `src/test`: automated tests