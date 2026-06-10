package com.loangenius.search.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SearchResult {
    private final String id;
    private final String borrower;
    private final String summary;
}
