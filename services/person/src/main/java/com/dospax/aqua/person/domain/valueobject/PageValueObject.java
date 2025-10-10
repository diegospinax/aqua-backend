package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PageFieldException;

public class PageValueObject {
    public final int size;
    public final int page;

    public PageValueObject(Integer size, Integer page) {
        validateSize(size);
        validatePage(page);
        this.size = size;
        this.page = page;
    }

    private void validateSize(Integer size) {
        if (size == null || size < 1 || size > 100)
            throw new PageFieldException("Page size must be between 1 and 100");
    }

    private void validatePage(Integer page) {
        if (page == null || page < 1)
            throw new PageFieldException("Invalid page number.");
    }
}
