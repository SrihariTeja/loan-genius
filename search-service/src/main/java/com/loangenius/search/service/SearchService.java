package com.loangenius.search.service;

import com.loangenius.search.dto.SearchResult;
import lombok.RequiredArgsConstructor;
import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.SolrQuery;
import org.apache.solr.client.solrj.response.QueryResponse;
import org.apache.solr.common.SolrDocument;
import org.apache.solr.common.SolrInputDocument;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final SolrClient solrClient;

    public void indexLoan(String id, String borrower, String summary) {
        SolrInputDocument document = new SolrInputDocument();
        document.addField("id", id);
        document.addField("borrower", borrower);
        document.addField("summary", summary);
        try {
            solrClient.add(document);
            solrClient.commit();
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to index loan document.", ex);
        }
    }

    public List<SearchResult> searchLoans(String query) {
        try {
            SolrQuery solrQuery = new SolrQuery();
            solrQuery.setQuery(query);
            solrQuery.setRows(20);
            QueryResponse response = solrClient.query(solrQuery);
            return response.getResults().stream()
                    .map(this::toSearchResult)
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            throw new IllegalStateException("Search operation failed.", ex);
        }
    }

    private SearchResult toSearchResult(SolrDocument document) {
        return new SearchResult(
                document.getFieldValue("id").toString(),
                document.getFieldValue("borrower").toString(),
                document.getFieldValue("summary").toString()
        );
    }
}
