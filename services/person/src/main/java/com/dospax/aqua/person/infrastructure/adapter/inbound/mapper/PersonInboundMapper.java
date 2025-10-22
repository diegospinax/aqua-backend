package com.dospax.aqua.person.infrastructure.adapter.inbound.mapper;

import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.*;
import com.dospax.aqua.person.infrastructure.dto.PersonRequest;
import com.dospax.aqua.person.infrastructure.dto.PersonResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", imports = {
        PersonId.class,
        PersonName.class,
        PersonLastname.class,
        PersonTelephone.class,
        PersonColor.class,
        PersonArea.class,
        PersonIsActive.class
})
public interface PersonInboundMapper {
    PersonInboundMapper mapper = Mappers.getMapper(PersonInboundMapper.class);

//  Este mapper está mal, la propiedad id no debería mapearse en la creación.
    @Mapping(target = "id", expression = "java(request.id() != null ? new PersonId(request.id()) : null)")
    @Mapping(target = "name", expression = "java(new PersonName(request.name()))")
    @Mapping(target = "lastname", expression = "java(new PersonLastname(request.lastname()))")
    @Mapping(target = "telephone", expression = "java(new PersonTelephone(request.telephone()))")
    @Mapping(target = "color", expression = "java(new PersonColor(request.color()))")
    @Mapping(target = "area", expression = "java(new PersonArea(request.area()))")
    @Mapping(target = "isActive", expression = "java(new PersonIsActive(true))")
    Person createRequestToDomain(PersonRequest request);

    @Mapping(target = "id", source = "person.id.value")
    @Mapping(target = "name", source = "person.name.value")
    @Mapping(target = "lastname", source = "person.lastname.value")
    @Mapping(target = "telephone", source = "person.telephone.value")
    @Mapping(target = "color", source = "person.color.value")
    @Mapping(target = "area", source = "person.area.value")
    @Mapping(target = "isActive", source = "person.isActive.value")
    PersonResponse domainToResponse(Person person);

    @Mapping(target = "id", expression = "java(new PersonId(request.id()))")
    @Mapping(target = "name", expression = "java(request.name() != null ? new PersonName(request.name()) : null)")
    @Mapping(target = "lastname", expression = "java(request.lastname() != null ? new PersonLastname(request.lastname()) : null)")
    @Mapping(target = "telephone", expression = "java(request.telephone() != null ? new PersonTelephone(request.telephone()) : null)")
    @Mapping(target = "color", expression = "java(request.color() != null ? new PersonColor(request.color()) : null)")
    @Mapping(target = "area", expression = "java(request.area() != null ? new PersonArea(request.area()) : null)")
    Person updateRequestToDomain(PersonRequest request);
}
