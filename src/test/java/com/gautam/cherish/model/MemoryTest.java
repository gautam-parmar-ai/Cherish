package com.gautam.cherish.model;

import org.junit.jupiter.api.Test;

import com.gautam.cherish.exception.CherishException;

import static org.junit.jupiter.api.Assertions.*;


public class MemoryTest {
    @Test 
    public void testMemoryTitle() throws CherishException{
        Memory memory = new Memory( "First Day in Italy",
    "2026-12-23",
    "Verona",
    Mood.GOLDEN,
    true);
        assertEquals("First Day in Italy", memory.getTitle());
    }
    @Test
    public void testEmptyTitle() {
       
   CherishException exception = assertThrows(CherishException.class, () -> {
        Memory memory = new Memory( "",
        "2026-12-23",
        "Verona",
        Mood.GOLDEN,
        true);
    });
    assertEquals("Title can not be left empty!", exception.getMessage());
    }
    @Test
    public void testEmptyDate() {
         assertThrows(CherishException.class, () -> {
        Memory memory = new Memory( "First Day in Verona!",
        "",
        "Verona",
        Mood.GOLDEN,
        true);
    });
    }

     @Test
    public void testEmptyPlace() {
         assertThrows(CherishException.class, () -> {
        Memory memory = new Memory( "First Day in Verona!",
        "2026-12-23",
        "",
        Mood.GOLDEN,
        true);
    });
    }
    @Test
    public void testNullMood() {
        assertThrows(CherishException.class, () -> {
            Memory memory = new Memory( "First Day in Verona!",
            "2026-12-23",
            "Verona",
            null,
            true);
        });
    }
    @Test
    public void testMemorySummary() throws CherishException {
        Memory memory = new Memory( "First Day in Verona!",
        "2026-12-23",
        "Verona",
        Mood.GOLDEN,
        true);
        assertEquals("- First Day in Verona! ( 2026-12-23 ) @ Verona [ golden ] *", memory.summary());
    }

    
   
    
}
