package com.literAluraChallengeJava.literAluraChallengeJava.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResponse {
    
    @JsonAlias("count")
    private Integer count;
    
    @JsonAlias("next")
    private String next;
    
    @JsonAlias("previous")
    private String previous;
    
    @JsonAlias("results")
    private List<LibroDTO> results;
    
    // Constructor vacio
    public ApiResponse() {
    }
    
    // Getters y Setters
    public Integer getCount() {
        return count;
    }
    
    public void setCount(Integer count) {
        this.count = count;
    }
    
    public String getNext() {
        return next;
    }
    
    public void setNext(String next) {
        this.next = next;
    }
    
    public String getPrevious() {
        return previous;
    }
    
    public void setPrevious(String previous) {
        this.previous = previous;
    }
    
    public List<LibroDTO> getResults() {
        return results;
    }
    
    public void setResults(List<LibroDTO> results) {
        this.results = results;
    }
}

