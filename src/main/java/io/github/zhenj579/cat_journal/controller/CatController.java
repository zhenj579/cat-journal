package io.github.zhenj579.cat_journal.controller;


import io.github.zhenj579.cat_journal.dto.CreateCatRequest;
import io.github.zhenj579.cat_journal.dto.CreateCatResponse;
import io.github.zhenj579.cat_journal.service.CatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cats")
@RequiredArgsConstructor
public class CatController {

    private final CatService catService;

    @PostMapping
    public ResponseEntity<CreateCatResponse> createCat(@RequestBody CreateCatRequest createCatRequest) {
        CreateCatResponse createCatResponse = new CreateCatResponse(catService.createCat(createCatRequest));
        return ResponseEntity.status(201)
                .body(createCatResponse);
    }
}
