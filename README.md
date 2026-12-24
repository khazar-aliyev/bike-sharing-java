# Campus Bike Sharing (Java)

A console app that simulates a bike-sharing service on a 5x5 campus grid.

## Features

- View the campus map (`a` = available, `na` = rented)
- Find or rent the nearest available bike
- Rent, return and look up a bike by ID

## How the code works

### `Bike`
Represents one bike: its ID, grid position, availability and rental count. `rentBike` only works if the bike is available, and it also increases the rental count. `equals` compares bikes by ID.

### `BikeSharingManager`
Stores the bikes in a `Bike[][]` array, where an empty cell is `null`.

- `addBike` checks that the position is inside the grid, the cell is empty and the ID is not already used.
- `findNearestBike` checks every available bike and keeps the closest one. Distance is `|row difference| + |column difference|`, and ties go to the alphabetically smaller ID.
- `rentBikeById` finds the bike and rents it only if it is available.
- `countAvailableBikes` and `countRentedBikes` scan the grid and count.

### `BikeSharingApp`
Contains `main`. It adds eight bikes and runs the menu in a `do-while` loop until the user enters 0.

## OOP concepts used

- **Encapsulation**: a bike's state changes only through its own methods
- **Composition**: the manager holds a grid of `Bike` objects
- **Method overriding**: `equals` and `toString` in `Bike`

## Run

```bash
javac *.java
java BikeSharingApp
```
