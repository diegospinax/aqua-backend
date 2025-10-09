package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonColorTest {
    @Test
    void validColorShouldBeAccepted() {
        PersonColor color = new PersonColor("#FFFFFF");
        assertEquals("#FFFFFF", color.getValue());
    }

    @Test
    void validShortColorShouldBeAccepted() {
        PersonColor color = new PersonColor("#FFF");
        assertEquals("#FFF", color.getValue());
    }

    @Test
    void colorWithSpacesShouldBeSanitized() {
        PersonColor color = new PersonColor(" #FFF ");
        assertEquals("#FFF", color.getValue());
    }

    @Test
    void invalidColorShouldThrowException() {
        assertThrows(PersonFieldException.class, () -> new PersonColor("FFF"));
        assertThrows(PersonFieldException.class, () -> new PersonColor("#FFFF"));
        assertThrows(PersonFieldException.class, () -> new PersonColor("#GGG"));
        assertThrows(PersonFieldException.class, () -> new PersonColor(""));
        assertThrows(PersonFieldException.class, () -> new PersonColor(null));
    }

    @Test
    void equalsAndHashCodeShouldWork() {
        PersonColor color1 = new PersonColor("#FFF");
        PersonColor color2 = new PersonColor("#FFF");
        assertEquals(color1, color2);
        assertEquals(color1.hashCode(), color2.hashCode());
    }
}

