package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class PersonIdTest {
    @Test
    void validUUIDShouldBeAccepted() {
        String uuid = UUID.randomUUID().toString();
        PersonId id = new PersonId(uuid);
        assertEquals(UUID.fromString(uuid), id.getValue());
    }

    @Test
    void invalidUUIDShouldThrowException() {
        assertThrows(PersonFieldException.class, () -> new PersonId("not-a-uuid"));
        assertThrows(PersonFieldException.class, () -> new PersonId(""));
        assertThrows(PersonFieldException.class, () -> new PersonId(null));
    }

    @Test
    void equalsAndHashCodeShouldWork() {
        String uuid = UUID.randomUUID().toString();
        PersonId id1 = new PersonId(uuid);
        PersonId id2 = new PersonId(uuid);
        assertEquals(id1, id2);
        assertEquals(id1.hashCode(), id2.hashCode());
    }
}

