# Database

A database is simply a collection of data stored in an organized way

-   The database is stored on the **server**
-   Types of databases:
    -   **NoSQL databases** 
        -   NoSQL databases are designed to handle the more complex, unstructured data, (such as texts, social media posts, photos, videos, email) 
        -   NoSQL database store unstructured or semi-structured data, often in key-value pairs or JSON documents.
    -   **Relational databases** 
        -   Relational databases store related data tables (relational)
        -   Relational databases have been a common technology for decades

#### What is SQL?

Instead of being a programming language similar to what we'll use for iOS and Android applications, **SQL** is a language that enables storing, retrieving, and manipulating data in databases.

SQL stands for **Structured Query Language**  - e.g.  `SELECT * FROM CUSTOMERS`

-   SQL allows for Create, Read, Update, and Delete (CRUD) with a database. 

(SQL is often pronounced in two ways. 

You can pronounce it by speaking each letter individually like “S-Q-L”, or pronounce it using the word “sequel”

A relational database management system (RDBMS) is a program that allows you to create, update, and administer a relational database. For example:

-   MySQL
-   PostgreSQL
-   Microsoft SQL Server

## Structure and Access Differences

#### Relational Database with SQL

**Structure**

-   Rows (the individual entitiies) and columns (the types)
-   Must have a primary key (unique ID that identifies a specific row)
-   Foreign keys are links to other tables
-   We have constraints (VARCHAR is only a certain size allowed, etc.)
-   We have **relationships** with other **tables** which allow for powerful queries!  ( e.g. Give me all accounts with an ID of ...)

**Access**

-   Raw SQL
-   Direct database connection
-   Object Relational Mappers to create queries (generating queries)

#### NoSQL

NoSQL databases are anything that is non relational. They are built to **scale up** with high performance, but queries are less flexible. 

NoSQL databases have many implementations:

-   Table
-   Document
-   Graph

**Structure**

-   Tables, JSON (Documents), Graphs (think Facebook with friends having friends)
-   Key Value Storage

**Access**

-   REST APIs - hit a specific endpoint with a specific functionality associated with it 
-   CRUD in vendor specific language 

#### When to use what?

**SQL**

-   Performing flexible queries (stay flexible)
-   Relational queries 

**NoSQL**

-   When we know exactly how we will be interacting with our database
-   Primary key is known 
-   High performance and low latency 

## Database Assignment

Given the following data, create a database structure for a NoSQL Database and a Relational Database.

Part 1 - create a **SQL** (relational database) design given the following data

Part 2 - create a **NoSQL** database design given the following data

**Note**: Your uploaded design may be in the form of a drawing using pen and paper (image upload), in a simple text document, or a screenshot of your work. 

#### Tables

| User       | Data Type |
| ---------- | --------- |
| User_ID    | INT       |
| First Name | STRING    |
| Last Name  | STRING    |
| Email      | STRING    |

| Message    | Data Type |
| ---------- | --------- |
| Message_ID | INT       |
| Message    | STRING    |
| Date       | STRING    |
| SentByUser | STRING    |

| Conversation  | Data Type |
| ------------- | --------- |
| User_ID       | INT       |
| Messages      | STRING    |
| LatestMessage | STRING    |

---

[Previous: Front End and Backend Development](02-front-end-and-backend-development.md) | [All lessons](../README.md) | [Next: API](04-api.md)
