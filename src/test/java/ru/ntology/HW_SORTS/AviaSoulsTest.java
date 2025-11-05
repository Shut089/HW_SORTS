package ru.ntology.HW_SORTS;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AviaSoulsTest {

    @Test
    public void testTicketCompareTo() {
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "СПб", 3000, 10, 12);
        Ticket ticket3 = new Ticket("Москва", "СПб", 2000, 10, 12);

        int actualLess = ticket1.compareTo(ticket2);
        Assertions.assertTrue(actualLess < 0);
        
        int actualGreater = ticket2.compareTo(ticket1);
        Assertions.assertTrue(actualGreater > 0);
        
        int expectedEqual = 0;
        int actualEqual = ticket1.compareTo(ticket3);
        Assertions.assertEquals(expectedEqual, actualEqual);
    }

    @Test
    public void testTicketEquals() {
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket3 = new Ticket("Москва", "СПб", 3000, 10, 12);
        Ticket ticket4 = new Ticket("СПб", "Москва", 2000, 10, 12);
        Ticket ticket5 = new Ticket("Москва", "СПб", 2000, 11, 12);
        Ticket ticket6 = new Ticket("Москва", "СПб", 2000, 10, 13);
        Ticket ticket7 = new Ticket("Москва", "Казань", 2000, 10, 12);
        
        boolean expectedSelfEquals = true;
        boolean actualSelfEquals = ticket1.equals(ticket1);
        Assertions.assertEquals(expectedSelfEquals, actualSelfEquals);
        
        boolean expectedEquals = true;
        boolean actualEquals = ticket1.equals(ticket2);
        Assertions.assertEquals(expectedEquals, actualEquals);
        
        boolean expectedNotEqualsPrice = false;
        boolean actualNotEqualsPrice = ticket1.equals(ticket3);
        Assertions.assertEquals(expectedNotEqualsPrice, actualNotEqualsPrice);
        
        boolean expectedNotEqualsFrom = false;
        boolean actualNotEqualsFrom = ticket1.equals(ticket4);
        Assertions.assertEquals(expectedNotEqualsFrom, actualNotEqualsFrom);
        
        boolean expectedNotEqualsTimeFrom = false;
        boolean actualNotEqualsTimeFrom = ticket1.equals(ticket5);
        Assertions.assertEquals(expectedNotEqualsTimeFrom, actualNotEqualsTimeFrom);
        
        boolean expectedNotEqualsTimeTo = false;
        boolean actualNotEqualsTimeTo = ticket1.equals(ticket6);
        Assertions.assertEquals(expectedNotEqualsTimeTo, actualNotEqualsTimeTo);
        
        boolean expectedNotEqualsTo = false;
        boolean actualNotEqualsTo = ticket1.equals(ticket7);
        Assertions.assertEquals(expectedNotEqualsTo, actualNotEqualsTo);
        
        boolean expectedNotEqualsNull = false;
        boolean actualNotEqualsNull = ticket1.equals(null);
        Assertions.assertEquals(expectedNotEqualsNull, actualNotEqualsNull);
        
        boolean expectedNotEqualsString = false;
        boolean actualNotEqualsString = ticket1.equals("строка");
        Assertions.assertEquals(expectedNotEqualsString, actualNotEqualsString);
        
        boolean expectedNotEqualsObject = false;
        boolean actualNotEqualsObject = ticket1.equals(new Object());
        Assertions.assertEquals(expectedNotEqualsObject, actualNotEqualsObject);
    }

    @Test
    public void testTicketHashCode() {
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket3 = new Ticket("Москва", "СПб", 3000, 10, 12);
        
        int expectedHashCode = ticket1.hashCode();
        int actualHashCode = ticket2.hashCode();
        Assertions.assertEquals(expectedHashCode, actualHashCode);
        
        Integer expectedNotNull = ticket3.hashCode();
        Assertions.assertNotNull(expectedNotNull);
    }

    @Test
    public void testSearchSortedByPrice() {
        AviaSouls manager = new AviaSouls();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 3000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket3 = new Ticket("Москва", "СПб", 2500, 10, 12);
        Ticket ticket4 = new Ticket("СПб", "Москва", 2000, 10, 12);
        
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        
        Ticket[] result = manager.search("Москва", "СПб");
        
        int expectedLength = 3;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        int expectedPrice1 = 2000;
        int actualPrice1 = result[0].getPrice();
        Assertions.assertEquals(expectedPrice1, actualPrice1);
        
        int expectedPrice2 = 2500;
        int actualPrice2 = result[1].getPrice();
        Assertions.assertEquals(expectedPrice2, actualPrice2);
        
        int expectedPrice3 = 3000;
        int actualPrice3 = result[2].getPrice();
        Assertions.assertEquals(expectedPrice3, actualPrice3);
    }

    @Test
    public void testSearchWithMatchingFromButDifferentTo() {
        AviaSouls manager = new AviaSouls();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Казань", 2000, 10, 12);
        
        manager.add(ticket1);
        manager.add(ticket2);
        
        Ticket[] result = manager.search("Москва", "СПб");
        
        int expectedLength = 1;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        Ticket expectedTicket = ticket1;
        Ticket actualTicket = result[0];
        Assertions.assertEquals(expectedTicket, actualTicket);
    }

    @Test
    public void testSearchAllConditions() {
        AviaSouls manager = new AviaSouls();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Казань", 2000, 10, 12);
        Ticket ticket3 = new Ticket("Казань", "СПб", 2000, 10, 12);
        
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        
        Ticket[] result = manager.search("Москва", "СПб");
        
        int expectedLength = 1;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        Ticket expectedTicket = ticket1;
        Ticket actualTicket = result[0];
        Assertions.assertEquals(expectedTicket, actualTicket);
    }

    @Test
    public void testSearchWithEmptyManager() {
        AviaSouls manager = new AviaSouls();
        
        Ticket[] result = manager.search("Москва", "СПб");
        
        int expectedLength = 0;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
    }

    @Test
    public void testSearchSingleTicket() {
        AviaSouls manager = new AviaSouls();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        manager.add(ticket1);
        
        Ticket[] result = manager.search("Москва", "СПб");
        
        int expectedLength = 1;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        Ticket expectedTicket = ticket1;
        Ticket actualTicket = result[0];
        Assertions.assertEquals(expectedTicket, actualTicket);
    }

    @Test
    public void testTicketTimeComparator() {
        TicketTimeComparator comparator = new TicketTimeComparator();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "СПб", 2000, 10, 15);
        Ticket ticket3 = new Ticket("Москва", "СПб", 2000, 10, 12);
        
        int actualLess = comparator.compare(ticket1, ticket2);
        Assertions.assertTrue(actualLess < 0);
        
        int actualGreater = comparator.compare(ticket2, ticket1);
        Assertions.assertTrue(actualGreater > 0);
        
        int expectedEqual = 0;
        int actualEqual = comparator.compare(ticket1, ticket3);
        Assertions.assertEquals(expectedEqual, actualEqual);
    }

    @Test
    public void testSearchAndSortByComparator() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 15);
        Ticket ticket2 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket3 = new Ticket("Москва", "СПб", 2000, 10, 14);
        Ticket ticket4 = new Ticket("СПб", "Москва", 2000, 10, 12);
        
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        
        Ticket[] result = manager.searchAndSortBy("Москва", "СПб", comparator);
        
        int expectedLength = 3;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        int expectedTimeTo1 = 12;
        int actualTimeTo1 = result[0].getTimeTo();
        Assertions.assertEquals(expectedTimeTo1, actualTimeTo1);
        
        int expectedTimeTo2 = 14;
        int actualTimeTo2 = result[1].getTimeTo();
        Assertions.assertEquals(expectedTimeTo2, actualTimeTo2);
        
        int expectedTimeTo3 = 15;
        int actualTimeTo3 = result[2].getTimeTo();
        Assertions.assertEquals(expectedTimeTo3, actualTimeTo3);
    }

    @Test
    public void testSearchAndSortByWithMatchingFromButDifferentTo() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Казань", 2000, 10, 12);
        
        manager.add(ticket1);
        manager.add(ticket2);
        
        Ticket[] result = manager.searchAndSortBy("Москва", "СПб", comparator);
        
        int expectedLength = 1;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        Ticket expectedTicket = ticket1;
        Ticket actualTicket = result[0];
        Assertions.assertEquals(expectedTicket, actualTicket);
    }

    @Test
    public void testSearchAndSortByAllConditions() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Москва", "Казань", 2000, 10, 12);
        Ticket ticket3 = new Ticket("Казань", "СПб", 2000, 10, 12);
        
        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        
        Ticket[] result = manager.searchAndSortBy("Москва", "СПб", comparator);
        
        int expectedLength = 1;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        Ticket expectedTicket = ticket1;
        Ticket actualTicket = result[0];
        Assertions.assertEquals(expectedTicket, actualTicket);
    }

    @Test
    public void testSearchAndSortByWithEmptyManager() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();
        
        Ticket[] result = manager.searchAndSortBy("Москва", "СПб", comparator);
        
        int expectedLength = 0;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
    }

    @Test
    public void testSearchAndSortBySingleTicket() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        manager.add(ticket1);
        
        Ticket[] result = manager.searchAndSortBy("Москва", "СПб", comparator);
        
        int expectedLength = 1;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        Ticket expectedTicket = ticket1;
        Ticket actualTicket = result[0];
        Assertions.assertEquals(expectedTicket, actualTicket);
    }

    @Test
    public void testSearchNoResults() {
        AviaSouls manager = new AviaSouls();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        manager.add(ticket1);
        
        Ticket[] result = manager.search("СПб", "Москва");
        
        int expectedLength = 0;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
    }

    @Test
    public void testSearchAndSortByNoResults() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        manager.add(ticket1);
        
        Ticket[] result = manager.searchAndSortBy("СПб", "Москва", comparator);
        
        int expectedLength = 0;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
    }

    @Test
    public void testAddAndFindAll() {
        AviaSouls manager = new AviaSouls();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("СПб", "Москва", 3000, 14, 16);
        
        manager.add(ticket1);
        manager.add(ticket2);
        
        Ticket[] all = manager.findAll();
        
        int expectedLength = 2;
        int actualLength = all.length;
        Assertions.assertEquals(expectedLength, actualLength);
        
        Ticket expectedTicket1 = ticket1;
        Ticket actualTicket1 = all[0];
        Assertions.assertEquals(expectedTicket1, actualTicket1);
        
        Ticket expectedTicket2 = ticket2;
        Ticket actualTicket2 = all[1];
        Assertions.assertEquals(expectedTicket2, actualTicket2);
    }

    @Test
    public void testSearchWithNoMatchingFrom() {
        AviaSouls manager = new AviaSouls();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Казань", "СПб", 2000, 10, 12);
        
        manager.add(ticket1);
        manager.add(ticket2);
        
        Ticket[] result = manager.search("Новосибирск", "СПб");
        
        int expectedLength = 0;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
    }

    @Test
    public void testSearchAndSortByWithNoMatchingFrom() {
        AviaSouls manager = new AviaSouls();
        TicketTimeComparator comparator = new TicketTimeComparator();
        
        Ticket ticket1 = new Ticket("Москва", "СПб", 2000, 10, 12);
        Ticket ticket2 = new Ticket("Казань", "СПб", 2000, 10, 12);
        
        manager.add(ticket1);
        manager.add(ticket2);
        
        Ticket[] result = manager.searchAndSortBy("Новосибирск", "СПб", comparator);
        
        int expectedLength = 0;
        int actualLength = result.length;
        Assertions.assertEquals(expectedLength, actualLength);
    }
}

