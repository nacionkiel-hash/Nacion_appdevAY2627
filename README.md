Nacion, Andrew Ezekiel O.

Lab_Act 0

One of the primary challenges I encountered while setting up my native Android Java development environment was familiarizing myself with Android Studio and its different components. At first, it was confusing to navigate the IDE and understand where the source code, XML layouts, Android SDK, and project settings were located. To overcome this challenges I explored android studio and began experimenting various components and tools for the app. I used the terminal to push my code to github and encountered a git error when I checked the checkbox for readme when creating a github repository was checked thats why I couldn’t push my project. This experience helped me understand where to focus my studies with new environment.


Lab_Act1

When rotating the screen, the Activity displays another set of onCreate(), onStart(), and onResume() methods on my Android emulator because the Activity is recreated. When I press the Home button and return to the application, it goes through the onPause(), onStop(), onRestart(), onStart(), and onResume() lifecycle methods as it moves to the background and becomes active again.

Logcat helped me identify the processes being executed because it displays the lifecycle methods in order. This allowed me to observe and verify which methods were triggered during screen rotation and when returning to the application.

I had a hard time setting up the SDK and encountered a problem where my application would not run. After investigating the issue, I discovered that my project was not properly synchronized with the required SDK, which is necessary for building and running applications in Android Studio.

Lab_Act2

- ConstraintLayout is used when working with multiple components that need to be connected or aligned with one another.

- LinearLayout is used to organize components in a single direction, either vertically or horizontally.

- RelativeLayout positions components based on their relationship with other components or the parent layout, such as placing a button below a TextView.

During the activity, MainActivity uses an Explicit Intent to open StationDetailActivity. After clicking the Call Support button, it uses an Implicit Intent because it opens the phone application with the contact number ready to dial.

Lab_Act3

An Activity is responsible for managing the main screen of the application. It handles the user interface and switching between screens. Meanwhile, a Fragment is a reusable component of the user interface that operates within an Activity.

Declaring a duplicate Fragment in both the XML file using `android:name` and through FragmentTransaction creates two instances of the same Fragment. This causes overlapping UI components, where one Fragment may appear on top of the other.

The `applyCurrentFilter()` method allowed me to filter the conditions by separating each one and assigning different colors, such as Green, Amber, and Red. This keeps the UI consistent by helping users easily distinguish between each condition, even after returning from StationDetailActivity.