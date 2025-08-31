# My Personal Project

## My Card Collection

*Proposal:*

This application keeps track of a user's personal card collection for a game called **Magic the Gathering** (also referred to as **MTG**). Magic the Gathering is a card game where the cards represent different creatures, spells, characters, or lands used to play the game. Each of these **card types** have specific characteristics. For example, creatures have a **power** and **toughness** (similar to strength and health in a video game). However, one problem is that it is really hard to keep track of your growing card collection! So, I think that it would be really good to have an application designed specifically for this, where you can input your card (with its type and the details of the type) all into one place. I want the application to be able to **add** new cards of different types and be able to **search** through existing cards, for example, if a user wants to check if they have a card with a specific name or not. This application could be used by anyone who enjoys playing MTG and wants to keep track of their collection, whether it be for all their cards, or just the special ones (for example, very rare or expensive cards). Additionally, a user may be able to make different **decks** in the application, and keep track of the cards in each deck. This project interests me because I like playing MTG, but it is a bit of a hassle to check if I have specific cards sometimes, so it would be nice if I could easily search that up. As well, I think that the functionality of being to see which cards are in a certain deck could be very helpful.

*Brief Overview:*
My application will keep track of the user's collection of MTG cards.
MTG cards have different types that have different card abilities:

- Creature cards have power and toughness, and sometimes special abilities
- Spell cards have text that describe what they do
- All cards have a mana cost

I want the app to be able to track these things to save a user's organized card collection.


### User Stories

**Phase 0:**
- As a user, I want to be able to add a new card to my collection, and to a specific deck if I so choose 
- As a user, I want to be able to view all the cards and all the decks in my collection
- As a user, I want to be able to select a card and see its specifics
- As a user, I want to be able to search for a specific card in my collection by its name

**Phase 2:**
- As a user, I want to be able to save the state of my collection to file
- As a user, I want to have the option to open the previous saved state of my collection from file when I start the application


**Phase 3:**
## Instructions for End User
- You can generate the first required action related to the user story "adding multiple Xs to a Y" by selecting either of the tabs "Creature" or "Spell" to add either a creature or spell card to the collection
- You can generate the second required action related to the user story "adding multiple Xs to a Y" by selecting the tab "Decks" to add a new deck to the collection or view all the cards in a deck you specify
- You can locate my visual components as a splashscreen, by clicking either of the "Creature" or "Spell" tabs (the colour selector has images for each colour), or going to the "Save/Load" tab
- You can save the state of my application by going to the "Save/Load" tab and clicking the "Save" button
- You can reload the state of my application by going to the "Save/Load" tab and clicking the "Load" button


**Phase 4: Task 2**

Wed Mar 26 17:18:31 PDT 2025
Added Green deck to Collection

Wed Mar 26 17:19:31 PDT 2025
Added Creature card Questing Beast to Green deck

Wed Mar 26 17:19:31 PDT 2025
Added Creature card Questing Beast to Collection

Wed Mar 26 17:20:05 PDT 2025
Added Spell card Spell Counter to Collection

Wed Mar 26 17:20:17 PDT 2025
Viewed cards in Green deck


**Phase 4: Task 3**

One major refactoring that I would use would be to implement the Observer Pattern in my program. In my GUI, the tabs that display all the cards or decks in the collection must update every time one is added to the collection. Since we learned about the Observer Pattern after I did Phase 3, this was implemented by calling methods to clear and reset the text in the display screens of those tabs. For example, in the Creature and Spell tabs, when the new card is added to the collection, there are also lines of code right below that to clear the Cards tab and print the list of updated cards. To do this, I passed the Cards tab as a parameter to the Creature and Spell tabs when they were initially instantiated in the Collection GUI. I also did something similar for the Save/Load tab, as when the collection is loaded, the display screens must also be updated, so I passed both tabs to display cards and decks as a parameter there. This is not ideal, and the Observer Pattern would help this, with the Creature, Spell, and Save/Load tabs being Observers, and the Collection being Observable. The Observer Pattern would be helpful to allow the Observers to change in response to actions in an easier way than what I have implemented.