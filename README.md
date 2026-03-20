# Spring AOP Theory

AOP complements OOP

- OOP unit → class
- AOP unit → aspect (custom class containing cross-cuttings)
    - e.g.: txt-mng, logging...

## 2 Ways to Implement

1. Schema based (XML)
2. @AspectJ annotation based

## Vocabulary

- **Aspect** → class module containing c-c logics.
- **JoinPoint** → marked area in code where action needed.
- **Advice** → action.
- **PointCut** → matcher between action and join points.
- **Weaving** → process (runtime).

## Advice Types

1. `@Before`
2. `@After`
3. `@AfterThrowing`
4. `@After` (finally)
5. `@Around`

## Spring AOP vs AspectJ

- **Spring AOP** → only methods.
- **AspectJ** → + field interception.