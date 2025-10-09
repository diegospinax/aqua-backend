package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import com.dospax.aqua.person.domain.model.Area;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonAreaTest {
    @Test
    void validAreaShouldBeAccepted() {
        PersonArea area = new PersonArea("CONSULTANCY");
        assertEquals(Area.CONSULTANCY, area.getValue());
    }

    @Test
    void validAreaWithSpacesShouldBeSanitized() {
        PersonArea area = new PersonArea("  MANAGEMENT  ");
        assertEquals(Area.MANAGEMENT, area.getValue());
    }

    @Test
    void invalidAreaShouldThrowException() {
        assertThrows(PersonFieldException.class, () -> new PersonArea("INVALID"));
        assertThrows(PersonFieldException.class, () -> new PersonArea(""));
        assertThrows(PersonFieldException.class, () -> new PersonArea(null));
    }

    @Test
    void equalsAndHashCodeShouldWork() {
        PersonArea area1 = new PersonArea("SALES");
        PersonArea area2 = new PersonArea("SALES");
        assertEquals(area1, area2);
        assertEquals(area1.hashCode(), area2.hashCode());
    }
}

