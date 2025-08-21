Use this file to record your reflection on this assignment.

- Which methods did you decide to `overload`, and why?

In the Cafe class, I overloaded sellCoffee() to allow a simplified version where the customer doesn’t specify sugar and cream amounts—they default to 1 each. This mirrors a “quick order” behavior, which is realistic in a cafe setting.

In the Library class, I overloaded checkOut() so that it can accept both just a title or a title and the borrower’s name. This makes the method more informative and extensible.

In the House class, I overloaded moveIn() and moveOut() to allow for options like moving in silently (no confirmation printed) or adding a farewell note when someone moves out. These additions felt personal and user-friendly—especially for a place where people live.



- What worked, what didn't, what advice would you give someone taking this course in the future?

What worked well was starting with clean, simple base classes and slowly layering complexity through inheritance, overriding, and overloading. Using super and writing reusable helper methods made the code easier to maintain. I also enjoyed customizing the buildings based on my real Smith experience—it made the assignment fun and meaningful.

What didn’t work initially was managing method signatures across interfaces and subclasses. I had to go back and align the HouseRequirements interface with my actual method definitions. Also, juggling overridden methods and overloaded versions sometimes caused confusion in how the Java compiler interpreted them—especially with similar parameter types.

My advice to future students is: start small, test often, and use print statements to check what's going on. Don’t rush inheritance—understand how the superclass and subclass interact, and don’t be afraid to draw diagrams or write pseudocode first. 