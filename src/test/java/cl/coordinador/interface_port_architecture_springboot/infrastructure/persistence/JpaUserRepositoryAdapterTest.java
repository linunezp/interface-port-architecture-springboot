package cl.coordinador.interface_port_architecture_springboot.infrastructure.persistence;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mapstruct.factory.Mappers;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.mapper.UserPersistenceMapper;

import cl.coordinador.interface_port_architecture_springboot.domain.model.User;

class JpaUserRepositoryAdapterTest {

    private SpringDataUserRepository springDataRepo;
    private JpaUserRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
    springDataRepo = mock(SpringDataUserRepository.class);
    UserPersistenceMapper mapper = Mappers.getMapper(UserPersistenceMapper.class);
    adapter = new JpaUserRepositoryAdapter(springDataRepo, mapper);
    }

    @Test
    void save_mapsDomainToEntity_andBack() {
        User toSave = new User(null, "John", "Smith");
        UserEntity persisted = new UserEntity(5L, "John", "Smith");
        when(springDataRepo.save(any(UserEntity.class))).thenReturn(persisted);

        User result = adapter.save(toSave);

        assertEquals(5L, result.id());
        assertEquals("John", result.name());
        assertEquals("Smith", result.lastName());

        ArgumentCaptor<UserEntity> captor = ArgumentCaptor.forClass(UserEntity.class);
        verify(springDataRepo).save(captor.capture());
        assertNull(captor.getValue().getId());
        assertEquals("John", captor.getValue().getName());
        assertEquals("Smith", captor.getValue().getLastName());
    }

    @Test
    void findById_mapsEntityToDomain() {
        UserEntity entity = new UserEntity(7L, "Ana", "Perez");
        when(springDataRepo.findById(7L)).thenReturn(Optional.of(entity));

        Optional<User> result = adapter.findById(7L);

        assertTrue(result.isPresent());
        assertEquals(7L, result.get().id());
        assertEquals("Ana", result.get().name());
        assertEquals("Perez", result.get().lastName());
    }
}
