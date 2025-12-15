# Brewery Control System - Complexity Analysis

## Weighted Methods per Class (WMC)

The Weighted Methods per Class metric evaluates the complexity of each class by examining the number and complexity of
its methods. In this implementation, the ProductionSystem class exhibits the highest WMC value with seven methods
ranging from simple accessors to complex production logic. The makeBatch method demonstrates the highest cyclomatic
complexity with multiple conditional branches checking for recipe existence, inventoryIngredient availability, and container
availability. This method contains four distinct decision points, resulting in five linearly independent paths through
its control flow. The InventorySystem class also shows moderate complexity, particularly in the hasEnoughIngredients
and consumeIngredients methods, which iterate through recipe inventoryIngredients and perform validation checks. To minimize
complexity, most methods in simpler classes like Ingredient, Container, and RecipeIngredient contain linear code with
minimal branching, typically ranging from one to five lines of executable code per method.

## Depth of Inheritance Tree (DIT)

The Depth of Inheritance Tree metric measures how deep a class is nested within an inheritance hierarchy. In this
brewery system design, the DIT value is intentionally kept minimal at one for all classes, as every class directly
inherits only from Java's Object class and no custom inheritance hierarchies were created. This design decision was made
to reduce complexity and minimize the cascading effects of inherited behavior, making the codebase more maintainable and
easier to understand. While inheritance could have been employed to create an abstract "System" superclass for
InventorySystem, ProductionSystem, and RecipeLibrary, the composition-based approach was favored instead. This flat
inheritance structure means that each class maintains its own methods without inheriting behavior from domain-specific
parent classes, reducing the risk of unintended side effects from inherited method implementations.

## Number of Children (NOC)

The Number of Children metric counts how many immediate subclasses inherit from a given class. In this implementation,
every class has zero children, resulting in a NOC value of zero across the entire system. This design choice reflects a
preference for composition over inheritance, where classes collaborate through object references rather than extending
each other's functionality. For example, the BreweryControlSystem class contains references to InventorySystem,
ProductionSystem, and RecipeLibrary objects rather than inheriting from them. Similarly, ProductionSystem maintains
references to both InventorySystem and RecipeLibrary to coordinate brewery operations. This zero-NOC architecture means
that changes to any given class will not propagate through a hierarchy of child classes, reducing the potential ripple
effects of modifications and making the system more modular and maintainable.

## Coupling Between Objects (CBO)

Coupling Between Objects measures the interdependencies between classes that are not related through inheritance. The
BreweryControlSystem class exhibits the highest coupling, directly referencing three other classes: InventorySystem,
ProductionSystem, and RecipeLibrary. The ProductionSystem class demonstrates moderate coupling with dependencies on
Container, InventorySystem, and RecipeLibrary classes, requiring it to coordinate between inventory checks, recipe
lookups, and container management. The InventorySystem class couples with both Ingredient and Recipe classes to manage
stock levels and validate inventoryIngredient availability. This coupling is necessary and appropriate for the domain, as the
production system must verify inventoryIngredient availability before consuming them and must access recipe information to
determine requirements. To minimize unnecessary coupling, simpler classes like Ingredient, RecipeIngredient, and
Container maintain zero coupling with other custom classes, operating independently with their own state management.

## Response for a Class (RFC)

The Response for a Class metric calculates the total number of methods that could potentially be executed in response
to a message received by an object of that class, including both methods defined within the class and methods invoked
on other objects. The ProductionSystem class demonstrates the highest RFC value, containing seven methods of its own
while also invoking methods from InventorySystem (hasEnoughIngredients, consumeIngredients, checkReorderNeeds),
RecipeLibrary (findRecipe), and Container (isClean, isInUse, startBatch, finishBatch, getContainerId,
getCurrentBeverage, getBatchSize) classes. The BreweryControlSystem class also exhibits high RFC due to its role as the
system coordinator, invoking methods across all subsystems including production.makeBatch, inventory.addIngredient,
and recipeLibrary.addRecipe. The InventorySystem class shows moderate RFC by invoking methods on both Ingredient objects
(getName, getQuantity, addQuantity, subtractQuantity) and Recipe objects (getIngredient, getIngredientCount) to perform
its operations.

## Cohesion Across Methods (LCOM)

The Lack of Cohesion in Methods metric evaluates whether methods within a class operate on similar sets of instance
variables, indicating how well the class adheres to the single responsibility principle. The Container class
demonstrates excellent cohesion, as nearly all methods (markClean, markDirty, startBatch, finishBatch, isClean, isInUse)
operate on the same set of instance variables: isClean, isInUse, currentBeverage, and batchSize. This indicates the
class is focused on a single, well-defined responsibility of managing container state. Similarly, the Ingredient class
shows high cohesion with all methods manipulating the name, quantity, and unit attributes. The ProductionSystem class
exhibits slightly lower cohesion because it manages both a containers array and maintains references to external systems
(inventory and recipeLibrary), though this is justified by its coordinator role. The BreweryControlSystem class
intentionally has lower cohesion as it serves as the facade coordinating all subsystems, with different methods
operating on different subsystem references, which is appropriate for a top-level control class.