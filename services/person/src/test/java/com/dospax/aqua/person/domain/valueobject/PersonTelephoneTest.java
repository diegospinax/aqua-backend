package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonTelephoneTest {
    @Test
    void validTelephoneShouldBeSanitized() {
        PersonTelephone tel = new PersonTelephone("123-456-7890");
        assertEquals("1234567890", tel.getValue());
    }

    @Test
    void validTelephoneWithSpacesShouldBeSanitized() {
        PersonTelephone tel = new PersonTelephone("123 456 7890");
        assertEquals("1234567890", tel.getValue());
    }

    @Test
    void invalidTelephoneShouldThrowException() {
        assertThrows(PersonFieldException.class, () -> new PersonTelephone("123456789")); // 9 dígitos
        assertThrows(PersonFieldException.class, () -> new PersonTelephone("abcdefghij")); // no dígitos
        assertThrows(PersonFieldException.class, () -> new PersonTelephone("")); // vacío
        assertThrows(PersonFieldException.class, () -> new PersonTelephone(null)); // nulo
    }

    @Test
    void equalsAndHashCodeShouldWork() {
        PersonTelephone tel1 = new PersonTelephone("1234567890");
        PersonTelephone tel2 = new PersonTelephone("123-456-7890");
        assertEquals(tel1, tel2);
        assertEquals(tel1.hashCode(), tel2.hashCode());
    }
}

