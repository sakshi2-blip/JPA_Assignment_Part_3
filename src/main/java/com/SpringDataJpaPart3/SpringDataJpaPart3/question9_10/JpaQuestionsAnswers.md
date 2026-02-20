
## Q9: Which method on the session object can be used to remove an object from the cache?

Answer: `evict()` method 
In Hibernate/JPA, the Session object provides the `evict()` method to remove a specific object from the first-level cache (session cache)
Syntax: `session.evict(object)` or `entityManager.detach(object)` in JPA
This is useful when you want to ensure that the next time you fetch the object, it will be loaded fresh from the database

Alternative Methods:
- `clear()` - Removes all objects from the session cache
- `detach()` - JPA equivalent of evict()
- `refresh()` - Reloads the object from database, overwriting cache

example:
// Hibernate Session
session.evict(author);

// JPA EntityManager
entityManager.detach(author);




Q10: What does @Transactional annotation do?

Answer: `@Transactional` ensures that all database operations within a method execute atomically as a single transaction.

Key Features:
1. Atomicity: Either all operations succeed or all fail (rollback)
2. Consistency: Database remains in a valid state
3. Isolation: Changes are isolated from other transactions until commit
4. Durability: Committed changes persist even after system failure

How it works:
- When a method annotated with `@Transactional` is called:
  - Spring starts a transaction before method execution
  - If method completes successfully, transaction commits
  - If an exception occurs, transaction rolls back
  - All database operations share the same transaction context

Common Use Cases:
- Saving multiple related entities together
- Ensuring data consistency across multiple operations
- Implementing business logic that requires atomic operations

Alternative Approaches:
1. Programmatic Transaction Management:
   ```java
   @Autowired
   private TransactionTemplate transactionTemplate;
   
   transactionTemplate.execute(status -> {
       // operations
       return result;
   });
   ```

2. Using EntityManager directly:
   ```java
   @PersistenceContext
   private EntityManager entityManager;
   
   entityManager.getTransaction().begin();
   // operations
   entityManager.getTransaction().commit();
   ```

3. Transaction Propagation:
   - `REQUIRED` (default): Join existing transaction or create new
   - `REQUIRES_NEW`: Always create new transaction
   - `SUPPORTS`: Join if exists, otherwise no transaction
   - `NOT_SUPPORTED`: Suspend current transaction
   - `NEVER`: Throw exception if transaction exists
   - `MANDATORY`: Must have existing transaction

Example:
```java
@Transactional
public void saveAuthorWithBooks(Author author, List<Book> books) {
    authorRepository.save(author);
    bookRepository.saveAll(books);
    // If any save fails, entire operation rolls back
}

