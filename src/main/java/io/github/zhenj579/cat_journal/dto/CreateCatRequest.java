package io.github.zhenj579.cat_journal.dto;

import java.time.LocalDate;

public record CreateCatRequest(
        String name,
        LocalDate birthday
) {}
