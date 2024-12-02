---
geometry: margin=1in
---

# PROJECT Design Documentation

> _The following template provides the headings for your Design
> Documentation. As you edit each section make sure you remove these
> commentary 'blockquotes'; the lines that start with a > character
> and appear in the generated PDF in italics but do so only **after** all team members agree that the requirements for that section and current Sprint have been met. **Do not** delete future Sprint expectations._

## Team Information

- Team name: A+
- Team members
  - Travis Brown
  - Nick DeAngelis
  - Colin Cannell
  - Alex Ruffini

## Executive Summary

This project created a u-fund style website for a non-profit organization. In our
case, a homeless shelter. Users can log into the website as helpers or admin.
Helpers can pick 'needs' from the cupboard and quantities of the needs that they
would like to add to their 'funding basket', to purchase later, effectively
donating to the non-profit. Admins can update the cupboard
full of needs for helpers to buy. They can add new needs, remove needs, or
edit current needs.
Disclaimer: This summary is subject to change as the project progresses.

### Purpose

> _**[Sprint 4]**_

The goal of this project is to create a way for a non-profit homeless shelter to fund its operations and supplies through donations.

### Glossary and Acronyms

> _**[Sprint 4]** Provide a table of terms and acronyms._

| Term | Definition             |
| ---- | ---------------------- |
| SPA  | Single Page            |
| UI   | User Interface         |
| ATP  | Acceptance Test Plan   |
| MVP  | Minimum Viable Product |

## Requirements

This section describes the features of the application.

Users can sign-up/log-in and log out to save their data and unlock functionality. Helpers can browse/search the cupboard and add quantities of needs to their baskets. Admins can manipulate the cupboard contents to reflect accurate data. Helpers can check out their funding baskets to donate to the organization. The UI should look pleasant so users want to use the site.

### Definition of MVP

> _**[update for Sprint 4]**_

The Product Owner wants an MVP with minimal authentication where users log in with a simple username. Helpers can view, search, and manage needs in their funding basket, while U-fund Managers can add, remove, and edit needs in their cupboard but cannot view funding baskets. The system must persist data to files so user actions are saved across sessions, though no database is required.

### MVP Features

> _**[Sprint 4]** Provide a list of top-level Epics and/or Stories of the MVP._

### Enhancements

> _**[Sprint 4]** Describe what enhancements you have implemented for the project._

## Application Domain

This section describes the application domain.

![Domain Model](domain-model.png)

> _**[Sprint 4]**_

The U-Fund application domain centers around two key user roles: Helpers and U-Fund Managers. Helpers can view, search, and manage various needs (such as food, hygiene, and bedding) by adding or removing them from their funding basket and proceeding to checkout for donation. U-Fund Managers, on the other hand, are responsible for maintaining the Needs Cupboard, where they can add, edit, and remove needs, but they cannot view Helpers' funding baskets. Additionally, U-Fund Managers manage volunteer schedules by allowing users to sign up, remove, or modify shifts. The system tracks contributions through a Top Contributors section and ensures that needs and volunteer data persist across sessions.

## Architecture and Design

The application follows an MVVM (Model-View-ViewModel) architecture, with a REST API enabling communication between the client and server. The Model layer handles data storage and business logic, persisting data in files. The View is the user interface that Helpers and U-Fund Managers interact with to manage needs. The ViewModel acts as an intermediary, handling API requests and responses, and updating the view based on user actions. REST endpoints handle CRUD operations for resources like Needs, Funding Baskets, and Volunteer Schedules, with HTTP methods (GET, POST, PUT, DELETE) ensuring a stateless and efficient interaction between the client and the backend. The API also controls user roles, determining access to specific features based on whether the user is logged in as a Helper or U-Fund Manager. SEE BELOW DIAGRAM FOR MORE INFORMATION.

### Summary

The following Tiers/Layers model shows a high-level view of the webapp's architecture.
**NOTE**: detailed diagrams are required in later sections of this document.

![The Tiers & Layers of the Architecture](architecture.png)

The web application, is built using the Model–View–ViewModel (MVVM) architecture pattern.

The Model stores the application data objects including any functionality to provide persistence.

The View is the client-side SPA built with Angular utilizing HTML, CSS and TypeScript. The ViewModel provides RESTful APIs to the client (View) as well as any logic required to manipulate the data objects from the Model.

Both the ViewModel and Model are built using Java and Spring Framework. Details of the components within these tiers are supplied below.

### Overview of User Interface

This section describes the web interface flow; this is how the user views and interacts with the web application.

The user opens the website and is met with a welcome message, the name of the site/non-profit, and a login button. The user can log in with an existing username or sign up with a new one. The user can also log in as 'admin' if they are a Manager of the site. After logging in, the user can browse the needs cupboard, which displays the items needed by the non-profit currently. The user can click on these items to see details about them. If the user is a Manager, they can edit the need in the need details page, changing the requested quantity, cost, description, etc. Helpers can add a certain amount of a need to their funding basket from the cupboard page, indicated by the + sign next to the need cards. After adding items, the user can browse their funding basket, which will display all of the items and the amounts of them that they added to their funding basket. The user can check out their basket - effectively donating the items to the non-profit. After they are done, the user can log out. If the user is an admin, they cannot add items to their funding basket but the cards they should see look the same. Everything on the website is very clean and intuitive, and should flow easily for a first time user.

### View Tier

> _**[Sprint 4]** Provide a summary of the View Tier UI of your architecture.
> Describe the types of components in the tier and describe their
> responsibilities. This should be a narrative description, i.e. it has
> a flow or "story line" that the reader can follow._

> _**[Sprint 4]** You must provide at least **2 sequence diagrams** as is relevant to a particular aspects
> of the design that you are describing. (**For example**, in a shopping experience application you might create a
> sequence diagram of a customer searching for an item and adding to their cart.)
> As these can span multiple tiers, be sure to include an relevant HTTP requests from the client-side to the server-side
> to help illustrate the end-to-end flow._

> _**[Sprint 4]** To adequately show your system, you will need to present the **class diagrams** where relevant in your design. Some additional tips:_
>
> - _Class diagrams only apply to the **ViewModel** and **Model** Tier_
> - _A single class diagram of the entire system will not be effective. You may start with one, but will be need to break it down into smaller sections to account for requirements of each of the Tier static models below._
> - _Correct labeling of relationships with proper notation for the relationship type, multiplicities, and navigation information will be important._
> - _Include other details such as attributes and method signatures that you think are needed to support the level of detail in your discussion._

### ViewModel Tier

- CupboardController - The RestAPI Controller class for the Needs Cupboard
- CupboardService - The Service class for the Needs Cupboard
- UserController - The RestAPI Controller class for the User Funding Basket and other User actions
- UserService - The Service class for the User Funding Basket and other User functions
- DonatorController - The RestAPI Controller class to retrieve information about donations
- DonatorService - The Service class for Donation stats
- VolunteerBoardController - The RestAPI Controller class for the volunteer board
- VolunteerService - The Service class for the volunteer board actions

> _**[Sprint 4]** Provide a summary of this tier of your architecture. This
> section will follow the same instructions that are given for the View
> Tier above._

> _At appropriate places as part of this narrative provide **one** or more updated and **properly labeled**
> static models (UML class diagrams) with some details such as associations (connections) between classes, and critical attributes and methods. (**Be sure** to revisit the Static **UML Review Sheet** to ensure your class diagrams are using correct format and syntax.)_
>
> ![Replace with your ViewModel Tier class diagram 1, etc.](model-placeholder.png)

### Model Tier

- CupboardFileDAO - The Persistence class for the Needs Cupboard
- UserFileDAO - The Persistence class for the active users and their funding baskets
- DonatorFileDAO - The Persistence class to retrieve and manipulate donators
- VolunteerBlockFileDAO - The Persistence class for the volunteer board

> _**[4]** Provide a summary of this tier of your architecture. This
> section will follow the same instructions that are given for the View
> Tier above._

This tier contains the actual methods to handle the requests. When the HTTP request is received, the service class method is called, which facilitates the methods in the model tier. After handling, the new data is saved to persistent storage in a JSON file. This ensures that the data is the same/updated for every login and request. The classes work with the file.

> _At appropriate places as part of this narrative provide **one** or more updated and **properly labeled**
> static models (UML class diagrams) with some details such as associations (connections) between classes, and critical attributes and methods. (**Be sure** to revisit the Static **UML Review Sheet** to ensure your class diagrams are using correct format and syntax.)_

![UML Class Diagram](uml-diagram.png)

## OO Design Principles

_**[Sprint 4]** Will eventually address upto **4 key OO Principles** in your final design. Follow guidance in augmenting those completed in previous Sprints as indicated to you by instructor. Be sure to include any diagrams (or clearly refer to ones elsewhere in your Tier sections above) to support your claims._

Some key design principles in our design so far are Dependency Injection, Low Coupling, Law of Demeter, .

Dependency Injection is used in all of our tiers by, instead of having each class create their dependencies internally, they recieve them through their own constructor. This is used in on our UserDAO and CupboardDAO classes, where they are injected into UserService and CupboardService respectively. CupboardService is also injected into UserService, to allow for cross-communication between Cupboard storage and User Funding Basket Storage. The UserService and CupboardService are also injected into the UserController and CupboardController respectively. This shows that the Dependency Injection principle is used at every level in our MVVM design. The use of this principle increases loose coupling, which increases the reusability, and testability, and reduces the need to change a class if a class is injected into changes. The dependencies can be seen in the UML diagram below.

Low Coupling is used in our design in multiple ways. One major place that the Low Coupling principle is used is in the connection between the UserService class and the UserFileDAO class and similarly, the CupboardService and CupboardFileDAO classes. The UserService class has all of the UserFileDAO's implementation and functions abstracted away by the interface UserDAO, which is what UserService actually interacts with. Because of this, UserService has no reliance on the internal details of UserFileDAO, and cannot even access them, as it only calls methods from the UserDAO interface. The Low Coupling principle is used at other levels in our project, but this is the most clear and direct implementation of it. The use of this principle increases the testability and reusability of the code, and most importantly, means that if the implementation of the UserFileDAO class is altered or otherwise changes, it makes no impact on the UserService class. The low coupling & loose coupling can be seen through the UML diagram below, where the Service classes interact with the FileDAO classes through the DAO interfaces.

The Law of Demeter is used in all aspects and tiers of our design. We avoid having multiple layers of .get() like functions. This is done by containing the required manipulator methods in their respective classes, and updates on objects are done specifically in their own class. At this point in our project, we have a lot of objects all working together, however, we have set them up to work beside one another and not "on top" of each other, avoiding getting all of the state from one object into another. Mostly, the only classes to manipulate the object are the ones that are directly related, aka, have the same name. Endless chaining of methods to manipulate an object is avoided in this way. This principle is used across all tiers in our design.

The High Cohesion principle is something that was implemented across our project since class and module focuses on a single, well-defined responsibility. For example, the UserController is dedicated exclusively to managing user-related business logic, such as updating user information, handling user-related funding baskets, and coordinating with the CupboardService when cross-communication is needed. Similarly, the CupboardController manages all cupboard-related operations, such as inventory and storage functionality, without overlapping into user-specific tasks. Each DAO class is solely responsible for persisting data and abstracting file-based operations through its respective interfaces. This strict adherence to a single-purpose for each module minimizes overlap and side effects between classes, making each component easier to understand, test, and maintain. Using High Cohesion enhances our code readability which ensures that changes are localized to specific classes, and supports reusability by maintaining clearly defined roles for each part of the system. This can also be visualized in our UML diagram, where class responsibilities are distinctly outlined.


![Volunteer UML Diagram](VolunteerDiagram.png)
![Cupboard Diagram](CupboardDiagram.png)
![Donator Diagram](DonatorDIagram.png)
![User Diagram](UserDiagram.png)

> _**[Sprint 4]** OO Design Principles should span across **all tiers.**_

## Static Code Analysis/Future Design Improvements

> _**[Sprint 4]** With the results from the Static Code Analysis exercise,
> **Identify 3-4** areas within your code that have been flagged by the Static Code
> Analysis Tool (SonarQube) and provide your analysis and recommendations.  
> Include any relevant screenshot(s) with each area._
> 

### Static Code Analysis
When looking over the code inside of SonarQube there were four types of errors that stood out. For the java portion of the code prior to reworking there was 300 erros of which there was two type. There was many instances were a class had been marked as public when it should not have been this means there was a lot of methods that had too much exposed access. Additionally, there was issues inside of the HTTP logging where it needed to use the built in string formatting instead of the formatting that we used. After going over and fixing the code our errors were reduced down to only 5 with 100% coverage and 0% duplication.

![Java Issue 1](api-issue-1.png)
![Java Issue 2](api-issue-2.png)


The final two error types that were most commonly present were inside of the angular code there was also two main error types. When using assining a variable to be string type we had to use the primative string type instead of the String wrapper type. Lastly, many elements and member inside of the code were marked as read only and were never reassigned. This introdced a lot of relaiability errors to the program. After fixing all of the major errors inside of the angular code there was only 19 minor errors left which means our code runs much more effictively and smoothly now. 

![Angular Issue 1](UI-issue-1.png)
![Angular Issue 2](UI-issue-1.png)

![Final Product](end-photo.png)

### Future Improvements
After looking over the way that our website works there are a few areas that we believe could use some improvements to improve the flow and functionality of the website. A lot of our improvements we found are inside of the user class. In the future sending the user that is preforming the action as a paramter to the method, as well as allowing for multiple users to be logged in at once on a single API would really improve the way the user interacts with the website. Furthermore currently the active user state is stored in the FileDAO classes where the methods use this state and the login/signup methods modify this value accordingly. By having the user sent as a paramater an infinite number of users would be able to interact with the site simultainously. Lastly, we could combine donations and user items to further imporve code efficency and functionality. Overall the code works very well as it stands however with minimal changes to how the user interacts with the website as well as combining overlapping functionality our code could be improved greatly.

### Quality of Design
The design of our code shows a strong commitment to improving maintainability and reliability but also reveals areas where adherence to object-oriented design principles could be enhanced. We improved logging by transitioning to built-in string formatting, ensuring cleaner and more consistent code. In the Angular code, switching to primitive string types instead of wrappers and resolving reliability issues with read-only members further demonstrated our focus on robust design. Even with the improvements the current design could benefit from further refinements. For example, the active user state is currently stored and modified within the FileDAO class, which violates the Single Responsibility Principle (SRP) by mixing data persistence with user state management. Refactoring this design to pass the active user as a parameter to methods would not only decouple these responsibilities but also enable support for multiple users interacting simultaneously with the API, aligning with the Open/Closed Principle (OCP) by preparing the system for future extensions without major changes. Another area for improvement involves combining similar functionalities, such as donations and user items, to reduce redundancy. While the current design has made significant progress, incorporating these refinements will align the code more closely with object-oriented design principles, resulting in a more scalable, maintainable, and robust system.


## Testing

> _This section will provide information about the testing performed
> and the results of the testing._

Our U-Fund API has full JUnit testing, with all tests passing and 100% code coverage. We currently have 191 tests.

### Acceptance Testing

> _**[Sprint 4]** Report on the number of user stories that have passed all their
> acceptance criteria tests, the number that have some acceptance
> criteria tests failing, and the number of user stories that
> have not had any testing yet. Highlight the issues found during
> acceptance testing and if there are any concerns._

All user stories developed have passed all of the acceptance criteria. There were a handful of user stories that had issues the first time they were up for review, but all missed acceptance criteria or issues were fixed and re-reviewed, and passed all criteria. There are no concerns at this time.

### Unit Testing and Code Coverage

> _**[Sprint 4]** Discuss your unit testing strategy. Report on the code coverage
> achieved from unit testing of the code base. Discuss the team's
> coverage targets, why you selected those values, and how well your
> code coverage met your targets._

> _**[Sprint 4]** **Include images of your code coverage report.** If there are any anomalies, discuss
> those._

Our original goal was 90-95% coverage for the code, and we smashed that goal by getting all files and classes to have 100% testing code coverage.

![Code Coverage at End of Sprint 2](code-coverage.png)
This image shows the code coverage of our API at the current moment. We 0 missed instructions and 0 missed branches in our API classes.

## Ongoing Rationale

> _**[Sprint 1, 2, 3 & 4]** Throughout the project, provide a time stamp **(yyyy/mm/dd): Sprint # and description** of any _**major**_ team decisions or design milestones/changes and corresponding justification._

(2024/09/30): Sprint 1 - We decided to add a service layer between the controller and fileDAO classes. This is done for seperation of layers.

(2024/10/16): Sprint 2 - We decided to implement overlays, or more accurately, modals, to implement features such as adding a new need, adding a quantity of a need to the helpers funding basket, or editing an existing need. This was done to avoid having different pages for all these functionalities, condensing the complexity of our user interface, and also to create a more appealing website for users to interact with.

(2024/11/13): Sprint 3 - We have fixed a lot of the input errors found while acceptance test planning with the other team. We also added more error checking throughout the whole website, especially in checkout, to help the user use the website smoothly. Our MVP was improved, all in adition to our 10% extra additions.
