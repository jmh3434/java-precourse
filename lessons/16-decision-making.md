# Decision Making

As programmers, we cannot and will not reinvent the wheel. 

-   How do you choose the right tech stack for your app? 

-   Which platforms, databases, programming languages, should we use? 

-   We should choose the right tools, platforms and libraries. 

We have questions to ask ourselves:

-   What platforms do you want to use? What’s your personal preference?
-   What’s your expertise? Which tools do you know best?
-   Which solutions costs a lot of effort to implement? What do you have time for?

Start by making a list of “requirements”. Things like:

-   Should the database be available through the cloud?
-   What's your budget? Maybe $50 max?
-   You’re building a prototype now, but version 2 should scale to 100k users
-   You want to keep the number of 3rd-party libraries to a minimum

Here’s an example of such a potential tech stack:

-   Databases:  Firebase, Parse Server, SQLite, Realm
-   Platforms: iOS, Web, Android, J2ME
-   Frameworks: Cocoa Touch, Angular, React
-   Design Tools: Sketch, Photoshop
-   Languages: Java, Swift, Objective-C, JavaScript, Kotlin, Python, C#
-   Libraries: Alamofire, SDWebImage

### Dependencies and Package Managers

We should avoid spending time and effort solving problems that others have already solved. As a developer, the most common way of putting this principle into practice is by using third-party libraries

At scale, life is easier when you rely on as few third-party libraries as you can get away with. Fortunately, you don't need that many.

Let's take **iOS Development** for an example: 

Imagine you’re working on an iOS app, and you want to use a third-party library in your project. That third-party library, a dependency, includes code that you want to use in your app, such as for HTTP networking, working with databases, or handling JSON. 

Here are some popular libraries for iOS Developers:

1. AFNetworking
2. Realm

2. SDWebImage

3.   Alamofire
4.   MBProgressHUD
5.   SwiftyJSON

#### How are you going to “add” that code to your own iOS app project?

A few approaches might work:

1.   You download the library’s code from GitHub, or from the author’s website, and copy it manually into your Xcode project

2.   You use a git submodule to add the code to your project, and then sync it via Git\
3.   You use a package manager, such as CocoaPods, Carthage or Swift Package Manager

Of those 3 options, using a package manager makes the most sense. Here’s why:

-   super convenient, only a couple of lines of code are needed for configuration
-   helps you manage libraries your code depends on

-   automatically adds the latest version of a library to your Xcode project
-   you can specify exactly which version of a library you want
-   resolves dependencies between libraries, so you won’t run into conflicts
-   automatically downloads, compiles and links libraries, which speeds up project compile times

## Thinking Through Options

Firebase has supported real-time push and data binding from the start. It’s “serverless”, so you don’t have to run and maintain your own servers. 

1.   Firebase has two different kinds of cloud database platforms: (Realtime Database and Firestore). 
2.   If you choose Firebase, you’ll have to apply the tech stack framework again to discover what this means for your app.

### The Solution:

1.   Discover tools, frameworks, libraries and their alternatives
2.   Apply requirements to the things you found, filtering them
3.   Make a decision, based on the above, and stick with it

## Decision Making Assignment

Using pen and paper, OR in a simple text-editor, write down a prediction for the following questions:

1.   The design patterns you plan to implement with both iOS Development and Android
2.   How you plan to incorporate the backend of your app with the front end ... using the principles of OOP. 
3.   Which platforms would you like to utilize in your app? For what reason? For example, what would be the benefits and drawbacks of using something like Firebase?
4.   Which languages are you most familiar with? How will this affect your decisions for the previous question?

---

[Previous: Algorithms and Big O](15-algorithms-and-big-o.md) | [All lessons](../README.md)
