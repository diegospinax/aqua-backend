package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonNameTest {

    @Test
    void validNameShouldBeSanitizedAndUppercase() {
        PersonName name = new PersonName("Juan");
        assertEquals("JUAN", name.getValue());
    }

    @Test
    void validNameWithSpacesShouldBeSanitized() {
        PersonName name = new PersonName("Juan Carlos");
        assertEquals("JUAN_CARLOS", name.getValue());
    }

    @Test
    void invalidNameShouldThrowException() {
        assertThrows(PersonFieldException.class, () -> new PersonName(""));
        assertThrows(PersonFieldException.class, () -> new PersonName(null));
        assertThrows(PersonFieldException.class, () -> new PersonName("Juan @carlos"));
    }

    @Test
    void equalsAndHashCodeShouldWork() {
        PersonName name1 = new PersonName("Juan");
        PersonName name2 = new PersonName("JUAN");
        assertEquals(name1, name2);
        assertEquals(name1.hashCode(), name2.hashCode());
    }
}