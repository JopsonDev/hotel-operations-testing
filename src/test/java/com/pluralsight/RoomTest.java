package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {


    @Test
    public void checkIN_MakeRoomDirtyAndOccupied_DirtyOccupiedAreTrue(){
        Room room1 = new Room(2, 100);
        boolean expectedOccupied = true;
        boolean expectedDirty = true;

        room1.checkIn();

        boolean actualOccupied = room1.isOccupied();
        boolean actualDirty = room1.isDirty();

        assertEquals(actualOccupied, expectedOccupied);
        assertEquals(actualDirty, expectedDirty);
    }

    @Test
    public void checkIn_NoCheckInToRoomOccupied_ShouldntBeAvailable(){
        Room room2 = new Room(1, 150);
        room2.checkIn();
        boolean expectedAvailability = false;
        boolean expectedOccupied = true;

        room2.checkIn();

        boolean actualAvailability = room2.isAvailable();
        boolean actualOccupied = room2.isOccupied();

        assertEquals(expectedAvailability, actualAvailability);
        assertEquals(expectedOccupied, actualOccupied);
    }

    @Test
    public void checkOut_GuestCheckOutsOfRoom_BeDirtyAndNotOccupied(){
        Room room3 = new Room(2, 500);
        room3.checkIn();

        boolean expectedAvailability = false;
        boolean expectedOccupied = false;
        boolean expectedDirty = true;

        room3.checkOut();

        boolean actualAvailability = room3.isAvailable();
        boolean actualOccupied = room3.isOccupied();
        boolean actualDirty = room3.isDirty();

        assertEquals(expectedAvailability, actualAvailability);
        assertEquals(expectedOccupied, actualOccupied);
        assertEquals(expectedDirty, actualDirty);
    }

    @Test
    public void cleanroom_HouseKeepingComesToRoom_CleanAndNotOccupied(){
        Room room4 = new Room(2, 500);
        room4.checkIn();
        room4.checkOut();

        boolean expectedAvailability = true;
        boolean expectedOccupied = false;
        boolean expectedDirty = false;

        room4.cleanroom();

        boolean actualAvailability = room4.isAvailable();
        boolean actualOccupied = room4.isOccupied();
        boolean actualDirty = room4.isDirty();

        assertEquals(expectedAvailability, actualAvailability);
        assertEquals(expectedOccupied, actualOccupied);
        assertEquals(expectedDirty, actualDirty);
    }

    @Test
    public void cleanroom_HouseKeepingComesToOccupiedRoom_CantCleanAndNothingHappens(){
        Room room5 = new Room(2, 500);
        room5.checkIn();

        boolean expectedAvailability = false;
        boolean expectedOccupied = true;
        boolean expectedDirty = true;

        room5.cleanroom();

        boolean actualAvailability = room5.isAvailable();
        boolean actualOccupied = room5.isOccupied();
        boolean actualDirty = room5.isDirty();

        assertEquals(expectedAvailability, actualAvailability);
        assertEquals(expectedOccupied, actualOccupied);
        assertEquals(expectedDirty, actualDirty);
    }


}