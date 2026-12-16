package io.github.zhenj579.cat_journal.controller;

import io.github.zhenj579.cat_journal.dto.CreateCatRequest;
import io.github.zhenj579.cat_journal.service.CatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CatController.class)
class CatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CatService catService;

    @Test
    void givenCreateCatRequest_WhenCreateCat_ThenReturn201() throws Exception {

        when(catService.createCat(any(CreateCatRequest.class)))
                .thenReturn(1L);

        mockMvc.perform(post("/cats")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "Hoji",
                        "birthday": "2001-12-26"
                    }
                       """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }
}
