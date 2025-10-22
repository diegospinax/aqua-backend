package com.dospax.aqua.person.infrastructure.adapter.outbound.mapper;

import com.dospax.aqua.person.domain.model.Person;
import com.dospax.aqua.person.domain.valueobject.*;
import com.dospax.aqua.person.infrastructure.adapter.outbound.entity.PersonEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", imports = {
        PersonId.class,
        PersonName.class,
        PersonLastname.class,
        PersonTelephone.class,
        PersonColor.class,
        PersonArea.class
})
public interface PersonOutboundMapper {
    PersonOutboundMapper mapper = Mappers.getMapper(PersonOutboundMapper.class);

    @Mapping(target = "id", source = "person.id.value",
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.SET_TO_NULL)
    @Mapping(target = "name", source = "person.name.value")
    @Mapping(target = "lastname", source = "person.lastname.value")
    @Mapping(target = "telephone", source = "person.telephone.value")
    @Mapping(target = "color", source = "person.color.value")
    @Mapping(target = "area", source = "person.area.value")
    @Mapping(target = "isActive", source = "person.isActive.value")
    PersonEntity domainToEntity(Person person);

    @Mapping(target = "id", expression = "java(new PersonId(entity.getId().toString()))")
    @Mapping(target = "name", expression = "java(new PersonName(entity.getName()))")
    @Mapping(target = "lastname", expression = "java(new PersonLastname(entity.getLastname()))")
    @Mapping(target = "telephone", expression = "java(new PersonTelephone(entity.getTelephone()))")
    @Mapping(target = "color", expression = "java(new PersonColor(entity.getColor()))")
    @Mapping(target = "area", expression = "java(new PersonArea(entity.getArea().name()))")
    @Mapping(target = "isActive", expression = "java(new PersonIsActive(entity.getIsActive()))")
    Person entityToDomain(PersonEntity entity);

}
