package com.loangenius.search;

import com.loangenius.search.dto.SearchResult;
import com.loangenius.search.service.SearchService;
import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.response.QueryResponse;
import org.apache.solr.common.SolrDocumentList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class SearchServiceTest {

    @Mock
    private SolrClient solrClient;

    private SearchService searchService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        searchService = new SearchService(solrClient);
    }

    @Test
    void shouldReturnSearchResultsWhenQuerySucceeds() throws Exception {
        QueryResponse response = org.mockito.Mockito.mock(QueryResponse.class);
        SolrDocumentList documents = new SolrDocumentList();
        var doc = new org.apache.solr.common.SolrDocument();
        doc.setField("id", "1");
        doc.setField("borrower", "Test Borrower");
        doc.setField("summary", "Loan request summary");
        documents.add(doc);
        when(response.getResults()).thenReturn(documents);
        when(solrClient.query(any())).thenReturn(response);

        List<SearchResult> results = searchService.searchLoans("borrower:Test");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getBorrower()).isEqualTo("Test Borrower");
    }
}
