# Model View Controller

Model-View-Controller builds on top of Object-Oriented Programming. It structures the flow of data and interaction in your app. 

```mermaid
flowchart LR
  V[View] -- user action --> C[Controller]
  C -- update --> V
  C -- update --> M[Model]
  M -- notify --> C
```

1.   **MVC increases the modularity of your code**
2.   **MVC encourages code reuse.** 

In programming, we used the **Don’t Repeat Yourself (DRY)** principle. This means that we want to avoid duplicating similar lines of code as much as possible.

When you’re asking yourself: “How should I pass data from one part of my app to another?” then Model-View-Controller is a great answer in mobile development.

Model-View-Controller is a fundamental concept to understand, especially in iOS and Android development.

#### Model

The Model stores application **data** 

#### View

The View is responsible for the **user interface**

#### Controller

Core application logic that creates the **relationship between the view and the model** 

-   The controller is informed of the **user’s behavior** and updates the **Model** when needed

---

[Previous: Programming Paradigms](08-programming-paradigms.md) | [All lessons](../README.md) | [Next: Delegation Pattern](10-delegation-pattern.md)
