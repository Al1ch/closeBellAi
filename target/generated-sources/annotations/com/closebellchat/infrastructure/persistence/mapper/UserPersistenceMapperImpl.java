package com.closebellchat.infrastructure.persistence.mapper;

import com.closebellchat.infrastructure.persistence.jpa.entity.UserJpaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-14T18:15:44-0400",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.3 (Oracle Corporation)"
)
@Component
public class UserPersistenceMapperImpl implements UserPersistenceMapper {

    @Override
    public UserJpaEntity toEntity(User user) {
        if ( user == null ) {
            return null;
        }

        UserJpaEntity.UserJpaEntityBuilder userJpaEntity = UserJpaEntity.builder();

        userJpaEntity.id( user.getId() );
        userJpaEntity.username( user.getUsername() );
        userJpaEntity.email( user.getEmail() );
        userJpaEntity.password( user.getPassword() );
        userJpaEntity.role( user.getRole() );

        return userJpaEntity.build();
    }

    @Override
    public User toDomain(UserJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.id( entity.getId() );
        user.username( entity.getUsername() );
        user.email( entity.getEmail() );
        user.password( entity.getPassword() );
        user.role( entity.getRole() );

        return user.build();
    }
}
