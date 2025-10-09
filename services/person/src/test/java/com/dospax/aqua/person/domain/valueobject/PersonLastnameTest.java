package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonLastnameTest {
    @Test
    void validLastnameShouldBeSanitizedAndAccepted() {
        PersonLastname lastname = new PersonLastname("PEREZ");
        assertEquals("PEREZ", lastname.getValue());
    }

    @Test
    void validDoubleLastnameShouldBeSanitizedAndAccepted() {
        PersonLastname lastname = new PersonLastname("PEREZ_GOMEZ");
        assertEquals("PEREZ_GOMEZ", lastname.getValue());
    }

    @Test
    void invalidLastnameShouldThrowException() {
        assertThrows(PersonFieldException.class, () -> new PersonLastname("") );
        assertThrows(PersonFieldException.class, () -> new PersonLastname(null));
        assertThrows(PersonFieldException.class, () -> new PersonLastname("PEREZ @GOMEZ"));
    }

    @Test
    void equalsAndHashCodeShouldWork() {
        PersonLastname lastname1 = new PersonLastname("PEREZ_GOMEZ");
        PersonLastname lastname2 = new PersonLastname("PEREZ_GOMEZ");
        assertEquals(lastname1, lastname2);
        assertEquals(lastname1.hashCode(), lastname2.hashCode());
    }
}
