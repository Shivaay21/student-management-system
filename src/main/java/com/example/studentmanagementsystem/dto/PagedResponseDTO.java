package com.example.studentmanagementsystem.dto;

import lombok.Data;

import java.util.List;

@Data
public class PagedResponseDTO<StudentResponseDTO> {

    private List<StudentResponseDTO> content;
    private int pageNumber;
    private int  pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;
    private boolean hasNext;
    private boolean hasPrevious;


    public PagedResponseDTO(List<StudentResponseDTO> content, int pageNumber,
                            int pageSize,long totalElements,
                            int totalPages, boolean last, boolean hasNext, boolean hasPrevious){
        this.content = content;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.last = last;
        this.hasNext = hasNext;
        this.hasPrevious = hasPrevious;
    }
}
