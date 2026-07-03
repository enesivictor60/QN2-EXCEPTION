# QN2-Exceptions

Demonstrates exception handling, finally block behaviour, a custom checked exception, and try-with-resources.

## Files
- `FinallyDemo.java` - shows how `finally` overrides returns from `try`/`catch`
- `InsufficientFundsException.java` - custom checked exception
- `BankAccount.java` - uses `InsufficientFundsException` in a `withdraw` method
- `FileReaderDemo.java` - before/after try-with-resources fix

## How to run
```
cd src
javac *.java
java FinallyDemo
java BankAccount
```
