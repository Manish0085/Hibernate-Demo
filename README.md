# 1️⃣ What is Hibernate?

- Hibernate is a Java framework that helps you store Java objects in a database **without writing a lot of raw SQL**.
- Think of Hibernate as:
  - A translator between your Java code and the database.
  - You tell Hibernate: *"Here’s my object, please store it."*
  - Hibernate figures out the SQL to insert, update, delete, or fetch it.
- It’s an **ORM** (Object-Relational Mapping) tool:
  - **ORM** = Mapping between Java classes and database tables.

---

# 2️⃣ Core Hibernate Components

### a) Configuration
- This is like a settings file for Hibernate.
- Contains DB connection details (URL, username, password).
- Tells Hibernate which entity classes to manage.
- Usually loaded from `hibernate.cfg.xml` or programmatically.

```java
Configuration cfg = new Configuration()
        .configure() // Reads hibernate.cfg.xml
        .addAnnotatedClass(Product.class);
```
### b) SessionFactory
- Think of **SessionFactory** as a database connection factory.
- It’s heavyweight — you create it **once** and reuse it.
- Reads the configuration and prepares everything for database operations.
- Thread-safe.

```java
SessionFactory factory = cfg.buildSessionFactory();
```
### c) Session
- `Session` = one short-lived conversation with the database.
- Used to save, fetch, update, or delete objects.
- **Not thread-safe** (use one per transaction).
- Obtained from the `SessionFactory`.

**Example:**
```java
Session session = factory.openSession();
```
### d) Transaction
- A `Transaction` is like a shopping cart:
  - You collect changes (insert/update/delete) in it.
  - When you commit, all changes are applied to the DB at once.
  - If something fails, you can roll back to undo all changes.
- Always use transactions for database operations to ensure consistency.

**Example:**
```java
Transaction tx = session.beginTransaction();
session.persist(myObject);
tx.commit();
```
### e) Entity
- An `Entity` is just a Java class mapped to a database table.
- Each field in the class corresponds to a column in the table.
- Must be annotated with `@Entity`.
- Usually also has an `@Id` annotation for the primary key.

---

## 3️⃣ Important Hibernate Built-in Methods

- **persist(object)** → Saves a new object into the database without returning anything.  
- **save(object)** → Saves a new object and returns the generated primary key (ID).  
- **find(Class, id)** → Fetches an object by its primary key, returns `null` if not found.  
- **get(Class, id)** → Similar to `find()`, but works slightly differently internally; returns `null` if not found.  
- **load(Class, id)** → Fetches an object lazily, throws an exception if it does not exist.  
- **remove(object)** → Deletes the given object from the database.  
- **merge(object)** → Updates an existing object or inserts it if it doesn’t exist.  
- **createQuery("HQL")** → Executes an HQL (Hibernate Query Language) query.  
- **refresh(object)** → Reloads the object’s data from the database, overriding any in-memory changes.  

---

## 4️⃣ Hibernate Workflow

1. **Load Configuration** → Read database connection settings and entity mappings from `hibernate.cfg.xml` or programmatically.  
2. **Create SessionFactory** → Build a single, reusable `SessionFactory` from the configuration.  
3. **Open Session** → Get a `Session` from the `SessionFactory` to interact with the database.  
4. **Begin Transaction** → Start a transaction to group database operations.  
5. **Perform CRUD Operations** → Create, Read, Update, or Delete objects.  
6. **Commit Transaction** → Save all changes to the database permanently.  
7. **Close Session** → End the session after work is done.  
8. **Close SessionFactory** → Close `SessionFactory` when the application shuts down.  

---

## 5️⃣ Hibernate vs JDBC

### Without Hibernate (JDBC)
- You must write SQL queries manually.  
- You have to convert `ResultSet` data into Java objects yourself.  
- Manual management of database connections.  
- Requires a lot of boilerplate code.  
- No built-in caching mechanism.  

### With Hibernate
- Work directly with Java objects — no manual SQL for basic CRUD.  
- Hibernate automatically maps objects to database tables (ORM).  
- Handles connection pooling internally.  
- Less boilerplate code — cleaner and easier to maintain.  
- Supports caching, lazy loading, and other optimizations.

---

## 6️⃣ Relationship Between Hibernate and Spring Data JPA

- **Spring Data JPA** is a part of the Spring framework that makes working with databases easier using the **JPA (Java Persistence API)** standard.  
- **Hibernate** is one of the most popular implementations of JPA.  
- When you use Spring Data JPA in your project, under the hood it usually uses Hibernate (unless you configure another JPA provider like EclipseLink).  
- **Analogy:**  
  - JPA = a set of rules and guidelines (interface).  
  - Hibernate = a worker who follows those rules (implementation).  
  - Spring Data JPA = a manager that simplifies your interaction with the worker.  
- Benefits of using Spring Data JPA with Hibernate:  
  - Eliminates boilerplate repository code.  
  - Automatically implements common queries.  
  - Still gives access to Hibernate-specific features if needed.  

  



