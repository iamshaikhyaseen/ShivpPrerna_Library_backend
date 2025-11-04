package com.ys_tech.library_backend.DTO.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddBookRequest {
    private Long id;
    private String title;
    private String author;
    private String category;
    private String rackNo;
}
