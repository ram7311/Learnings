package com.kafka.kafkapractice.config.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {



    private int id;
    private String name;
    private int age;
    private int salary;
    private String location;

}
