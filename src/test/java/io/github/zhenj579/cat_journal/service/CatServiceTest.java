package io.github.zhenj579.cat_journal.service;

import io.github.zhenj579.cat_journal.dto.CreateCatRequest;
import io.github.zhenj579.cat_journal.entity.CatEntity;
import io.github.zhenj579.cat_journal.repository.CatRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CatServiceTest {

    @Mock
    CatRepository catRepository;

    @InjectMocks
    CatService catService;

    @Test
    void givenCreateCatRequest_WhenCreateCat_ThenCatShouldBeSavedInRepository() {
        CreateCatRequest createCatRequest = new CreateCatRequest("Hoji", LocalDate.of(2001, 12, 26));
        CatEntity sampleCatEntity = CatEntity.builder().id(1L).name("Hoji").birthday(LocalDate.of(2001, 12, 26)).build();

        when(catRepository.save(any(CatEntity.class)))
                .thenReturn(sampleCatEntity);

        Long catId = catService.createCat(createCatRequest);

        assertEquals(sampleCatEntity.getId(), catId);
        assertEquals(sampleCatEntity.getName(), createCatRequest.name());
        assertEquals(sampleCatEntity.getBirthday(), createCatRequest.birthday());
        verify(catRepository).save(any(CatEntity.class));
    }
}
