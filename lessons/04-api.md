# API

> This lesson was written in 2021 and uses Twitter's v1.1 API as its example. That API has since changed, so use it to learn how to read API docs, not as working code.

APIs are not meant to be seen or used by the end user. Instead, an API generally uses **RESTful** design to give others a large amount of organized data (usually in the form of JSON or XML)

-   RESTful APIs follow a set of rules regarding how they should send and receive information (this is an architectural style)
-   A set of programming instructions and functions used to access a website or web-based software application.

#### Practical Uses

-   Want to get the latest wind data for you current area? Use the Windy API
-   Want a build a weather app? We could use the OpenWeather API

-   Want to put a Google map on your website? use the Google Map API

## What's an API

Let's use a bank to demonstrate what an API could be used for. Let's imagine you need to pay a bill on your bank's website. You sign in, enter the amount you want to pay, and click submit.

How does the bank know that I paid my bill?

-   I clicked on button (submit button) on their website? What does clicking a button accomplish?

#### Well, Work is Being Done with APIs

Information about the user and the account your acting on is transmitted as an **instruction** to another computer on the banking system's network. 

Inside the **instruction**, contains all the information about the bill you're trying to pay, who you are, and the amount we are paying as the front end user. 

The machine on the other end:

-   Received the instruction
-   Understood the instruction
-   Submitted the transaction

How does the computer on the back end know how to interpret the information?

Answer: This is all solved by the API

**Application Programming Interface**

To use an API, we just have to meet the expectations given by the API.

For example, let's take the previous example of paying a bill online. We might have a "PayBill" endpoint:

-    `/PayBill`

The programmer who creates it, may say that **this API will take**:

-   String  - **accountNumber**
-   Integer  - **amount**
-   Integer -  **receiver** (destination account number)

When the pay bill API is invoked, it returns the balance of the user's account in an integer field called balance.

The other application's (using the API) can look at the API's that the Banking Application exposes

#### Why Would I Build an API?

We can create an API that provides:

-   Functionality (do something)
-   Information (get something)

#### The Contract

You can think of an API as a **contract**.

The creator defines the name of the api, what the api does, the arguments it will take in, and the output it will spit out. 

-   `payBill`
-   What does it do?
-   Input (accountId, amount, receiver)
-   Output (balance)

### An APIs Real Use

The internet has information and packets flying all over the place between systems. If you think about it, without structure, this would just be chaos and madness!

An API forces developers to create a plan for what they want their system to do, and encode those behaviors into APIs that will be exposed to clients.

#### Abstraction

APIs provide abstraction between systems

-   A caller (client) does not need to know **how** the API is implemented, only **what** the API promises to do 

-   The API takes an input, performs a job, and produces a certain output. An API is predictable and consistent!

As developers, we rely heavily on the developer community to allow our code to scale and become more safe and powerful very quickly. With this in mind, it's important to know that we can actually **combine APIs**! This is how we can build things together as developer community. We can plug powerful code into more powerful code. 

## API Use

Let's take the example of the [twitter api](https://developer.twitter.com/en/docs/twitter-api/v1) .

What if we wanted to post a status update? 

Check out the [Tweets](https://developer.twitter.com/en/docs/twitter-api/v1/tweets/post-and-engage/overview) section

-   Post 

Here, we can see the **different APIs made available** to us. 

**POST** – this is used to update information and when performing an action

**GET** – this is used for retrieving information 

Take a look at the **parameters** needed for using these **endpoints**!

Click on the [API Reference](https://developer.twitter.com/en/docs/twitter-api/v1/tweets/post-and-engage/api-reference/post-statuses-update). 

-   we are looking at the **formal agreements** in addition to the inputs (**parameters**) and output 
-   a lot of these parameters are optional

Mainly, we are interested in the status – our new Twitter status

#### Example Request

```
curl -XPOST 
  --url 'https://api.twitter.com/1.1/statuses/update.json?status=hello' 
  --header 'authorization: OAuth
  oauth_consumer_key="oauth_customer_key",
  oauth_nonce="generated_oauth_nonce",
  oauth_signature="generated_oauth_signature",
  oauth_signature_method="HMAC-SHA1",
  oauth_timestamp="generated_timestamp",
  oauth_token="oauth_token",
  oauth_version="1.0"'
```

-   You many want to change the status from 'hello' to something different.
-   The main thing you should pay attention to here is the first two lines: `curl -XPOST 
      --url 'https://api.twitter.com/1.1/statuses/update.json?status=hello'`
    -   Don't be confused by all of the oauth authorization! These are simply security measures. 

#### Example Response

```
{
   "created_at":"Wed Oct 10 20:19:24 +0000 2018",
   "id":1050118621198921700,
   "id_str":"1050118621198921728",
   "text":"To make room for more expression, we will now count all emojis as equal—including those with gender and skin t… https://t.co/MkGjXf9aXm",
   "truncated":true,
   "quote_count":0,
   "reply_count":0,
   "retweet_count":0,
   "favorite_count":0,
   "favorited":false,
   "retweeted":false
}
```

(response simplified for readability)

#### API Summary

To summarize, when a company like Twitter offers an API to their customers, it simply means Twitter created a set of **dedicated URLs that return data responses**. The responses won’t contain the presentation or the User Interface (like a website). 

To add on to this powerful idea and practice, any piece of software that can be **distinctively separated from its environment**. APIs are seen all over the web and can be used in your code.

---

[Previous: Database](03-database.md) | [All lessons](../README.md) | [Next: Android Studio for Java Development](05-android-studio-for-java-development.md)
