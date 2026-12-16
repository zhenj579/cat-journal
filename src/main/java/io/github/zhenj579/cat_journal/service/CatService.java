package io.github.zhenj579.cat_journal.service;

import io.github.zhenj579.cat_journal.dto.CreateCatRequest;
import io.github.zhenj579.cat_journal.entity.CatEntity;
import io.github.zhenj579.cat_journal.repository.CatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CatService {

    private final CatRepository catRepository;

    public Long createCat(CreateCatRequest createCatRequest) {
        CatEntity catEntity = CatEntity.builder()
                .name(createCatRequest.name())
                .birthday(createCatRequest.birthday())
                .build();

        return catRepository.save(catEntity).getId();
    }

}
