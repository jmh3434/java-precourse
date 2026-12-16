# Front End and Backend Development

We will be using Java to demonstrate coding concepts that extend past Swift and Kotlin. Since both Swift, Kotlin, and Java are C based languages, Java emerges as a language that is perfect for this learning opportunity. 

It's important to note that Java is more verbose than Swift and Kotlin. With this in mind, be sure to focus on the main principles at hand and don't get too caught up on the small intricacies of Java.

## The Big Picture

When we are building applications with Swift and Kotlin, we will be building full stack applications. The **front end** of the application is the client side (user-facing) and the **backend** is the server side of an application. 

#### Front End

The front end is the visible part of an application facing the user (responsible for user experience)

-   Front End Language Examples: HTML, CSS, JavaScript etc. 
-   Front End Famework Examples: Angular, React, Bootstrap, etc. 

#### Back End

The back end is what the client doesn't see. Think databases, backend logic, APIs, and servers. Take the example of a user submitting form data to a website. The user types in their email and password and this gets processed by the server and stored in a **database**. None of this processing or storage is seen by the user.

**Recap**: So with the back end, we have backend languages, servers, databases, and APIs. 

Backend languages Examples:  Java, Python, PHP, Node.js, JavaScript, etc ..

#### Server

-   A server is a computer or computers that send data over a network
-   receives and responds to requests
-   Just about any computer can function as a server! But, computers suited for this particular need do a better job of handling many requests at once for a very long time. 

## Client Server Model

The client server model describes how machines communicate with each other. Apply this client sever model to what you already know about servers, databases, and APIs. 

#### What's a Client?

-   A client could be a web browser
-   A client could be an iPhone, iPad, Tablet 
-   A client could even be a Python, Java, or C++ program running on your computer!

Clients are the ones **requesting** information (they want to get information from somewhere else)

-   Clients speak to servers in some network protocol language (HTTP usually)

#### What's a Server?

A Sever doesn't have to be single machine. Instead, this is more of a concept in the software development world. 

The **server** is the **provider** of information 

-   The server has access to information and tied to database usually 
-   The server exposes a set of APIs

The **client** requests information through HTTP Requests

-   Clients make requests to a server and the server receives that request
-   When the client calls the API, the server gets the information, queries the database, and returns that information back to the client
    -   Servers are listening for traffic on certain ports (API is associated with the server)
    -   When an API is called, the server knows how to perform a job, and return a result back to the client.

**Recap**: The client server model demonstrates how how the internet works everywhere in the world.

---

[Previous: Introduction](01-introduction.md) | [All lessons](../README.md) | [Next: Database](03-database.md)
