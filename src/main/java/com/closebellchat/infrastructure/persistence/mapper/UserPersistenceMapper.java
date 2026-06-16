package com.closebellchat.infrastructure.persistence.mapper;

import com.closebellchat.infrastructure.persistence.jpa.entity.UserJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    UserJpaEntity toEntity(User user);

    User toDomain(UserJpaEntity entity);
}
