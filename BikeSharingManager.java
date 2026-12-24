public class BikeSharingManager {
    private static final int ROWS = 5;
    private static final int COLS = 5;
    private Bike[][] bikes;
    public BikeSharingManager() {
        this.bikes = new Bike[ROWS][COLS];
    }
    public boolean addBike(Bike bike, int campusRow, int campusCol) {
        if (bike == null) {
            return false;
        }
        if (campusRow < 0 || campusRow >= ROWS || campusCol < 0 || campusCol >= COLS) {
            return false;
        }
        if (bikes[campusRow][campusCol] != null) {
            return false;
        }
        if (bikeExists(bike.getBikeId())) {
            return false;
        }
        bike.moveTo(campusRow, campusCol);
        bikes[campusRow][campusCol] = bike;
        return true;
    }
    private boolean bikeExists(String bikeId) {
        for (int i = 0; i < ROWS; i++) {
            for (int k = 0; k < COLS; k++) {
                if (bikes[i][k] != null && bikes[i][k].getBikeId().equals(bikeId)) {
                    return true;
                }
            }
        }
        return false;
    }
    public int countAvailableBikes() {
        int count = 0;
        for (int i = 0; i < ROWS; i++) {
            for (int k = 0; k < COLS; k++) {
                if (bikes[i][k] != null && bikes[i][k].isAvailable()) {
                    count++;
                }
            }
        }
        return count;
    }
    public void displayCampus() {
        for (int i = 0; i < ROWS; i++) {
            for (int k = 0; k < COLS; k++) {
                if (bikes[i][k] == null) {
                    System.out.print("-- ");
                } else if (bikes[i][k].isAvailable()) {
                    System.out.print(bikes[i][k].getBikeId() + "a ");
                } else {
                    System.out.print(bikes[i][k].getBikeId() + "na ");
                }
            }
            System.out.println();
        }
    }

    public Bike findBikeById(String bikeId) {
        for (int i = 0; i < ROWS; i++) {
            for (int k = 0; k < COLS; k++) {
                if (bikes[i][k] != null && bikes[i][k].getBikeId().equals(bikeId)) {
                    return bikes[i][k];
                }
            }
        }
        return null;
    }

    public int countRentedBikes() {
        int count = 0;
        for (int i = 0; i < ROWS; i++) {
            for (int k = 0; k < COLS; k++) {
                if (bikes[i][k] != null && !bikes[i][k].isAvailable()) {
                    count++;
                }
            }
        }
        return count;
    }

    public Bike findNearestBike(int studentRow, int studentCol) {
        Bike near = null;
        int minDistance = Integer.MAX_VALUE;
        for (int i = 0; i < ROWS; i++) {
            for (int k = 0; k < COLS; k++) {
                if (bikes[i][k] != null && bikes[i][k].isAvailable()) {
                    int distance = Math.abs(i - studentRow) + Math.abs(k - studentCol);
                    if (near == null || distance < minDistance ||
                        (distance == minDistance && bikes[i][k].getBikeId().compareTo(near.getBikeId()) < 0)) {
                        near = bikes[i][k];
                        minDistance = distance;
                    }
                }
            }
        }
        return near;
    }

    public boolean rentBikeById(String bikeId) {
        Bike bike = findBikeById(bikeId);
        if (bike != null && bike.isAvailable()) {
            bike.rentBike();
            return true;
        }
        return false;
    }
}