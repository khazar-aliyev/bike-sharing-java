public class Bike {
    private String bikeId;
    private int campusRow;
    private int campusCol;
    private boolean isAvailable;
    private int rentalCount;

    public Bike(String bikeId, int campusRow, int campusCol) {
        this.bikeId = bikeId;
        this.campusRow = campusRow;
        this.campusCol = campusCol;
        this.isAvailable = true;
        this.rentalCount = 0;
    }

    public void rentBike() {
        if (isAvailable) {
            isAvailable = false;
            rentalCount++;
        }
    }

    public void returnBike() {
        isAvailable = true;
    }

    public void moveTo(int newRow, int newCol) {
        campusRow = newRow;
        campusCol = newCol;
    }

    public String getBikeId() {
        return bikeId;
    }

    public int getRow() {
        return campusRow;
    }

    public int getCol() {
        return campusCol;
    }

    public int getRentalCount() {
        return rentalCount;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    @Override
    public String toString() {
        return "Bike " + bikeId + " at (" + campusRow + ", " + campusCol + "), available: " + isAvailable + ", rentals: " + rentalCount;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Bike)) {
            return false;
        }
        Bike other = (Bike) obj;
        return this.bikeId.equals(other.bikeId);
    }
}