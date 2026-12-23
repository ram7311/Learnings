package com.boot.springboot_demo.scope;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ScopeExample2 {

    @Autowired
    private SimpleClass simpleClass2;


}
