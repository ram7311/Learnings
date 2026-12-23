package com.now.feignclient.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Post {

    private int userId;
    private int id;
    private String title;
    private String body;
}
