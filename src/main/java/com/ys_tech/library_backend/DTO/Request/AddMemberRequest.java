package com.ys_tech.library_backend.DTO.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddMemberRequest {
    private String name;
    private String phoneNo;
    private String email;
    private String address;
}
