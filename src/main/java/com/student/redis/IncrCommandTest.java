package com.student.redis;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class IncrCommandTest {

    @Test
    void createsTheKeyThenCounts() {
        CommandRegistry registry = new CommandRegistry(new Store());
        assertEquals("(integer) 1", registry.execute("INCR visits"));
        assertEquals("(integer) 2", registry.execute("INCR visits"));
    }

    @Test
    void worksOnAnExistingNumber() {
        CommandRegistry registry = new CommandRegistry(new Store());
        registry.execute("SET n 41");
        assertEquals("(integer) 42", registry.execute("INCR n"));
    }

    @Test
    void rejectsTextAndLists() {
        CommandRegistry registry = new CommandRegistry(new Store());
        registry.execute("SET s abc");
        assertEquals(Replies.NOT_AN_INTEGER, registry.execute("INCR s"));
        registry.execute("RPUSH l a");
        assertEquals(WrongTypeException.MESSAGE, registry.execute("INCR l"));
    }
}
