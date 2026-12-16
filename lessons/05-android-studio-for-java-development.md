# Android Studio for Java Development

### **Note: You can skip this part if you've already downloaded Android Studio**

Now that we have some of the basic concepts down for programming, lets jump right in and download Android Studio. The reason we are using Android Studio for our learning purposes instead of an IDE like Eclipse is that it makes setting up our environment easy (such as downloading the SDK and readying our environment for development)

Note: we are not building Android applications at this point. Instead, we are using Android Studio as our IDE (Integrated Development Environment) so we can build on our development skills!

**For Mac Users:** 

1.  Go to https://developer.android.com/studio and click download Android Studio (with Intel or Apple Chip depending on if you have an older Mac vs Newer M1.)

2.  Launch the Android Studio DMG file.

3.  Drag and drop Android Studio into the Applications folder, then launch Android Studio.

4.  Select whether you want to import previous Android Studio settings, then click **OK**.

5.  The Android Studio Setup Wizard guides you through the rest of the setup, which includes downloading Android SDK components that are required for development.

6.  Create a new project (Phone and Tablet) with **No Activity** 

### Creating a new Java Module and Class

You can have Java modules and Android modules in the same project and also have the ability to compile and run Java modules as stand alone Java projects.

1.  Open your Android project in Android Studio. If you do not have one, create one.
2.  Click **File > New Module**. Select **Java Library** and click **Next**.
3.  Fill in the package name, etc and click **Finish**. You should now see a Java module inside your Android project.
4.  Add your code to the Java module you've just created.
5.  Click on the drop down to the left of the run button. Click **Edit Configurations...**
6.  In the new window, click on the plus sign at the top left of the window and select **Application**
7.  A new application configuration should appear, enter in the details such as your main class and classpath of your module.
8.  Click **OK**. Now if you click run, this should compile and run your Java module.

---

[Previous: API](04-api.md) | [All lessons](../README.md) | [Next: Object Oriented Programming](06-object-oriented-programming.md)
