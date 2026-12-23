package com.practice.behaviouralPatterns.template;

public class XMLFileProcessor extends FileProcessor {

    @Override
    protected boolean validate() {
        System.out.println("Validating XML");
        return true;
    }

    @Override
    protected void parse() {
        System.out.println("Parsing XML");
    }
}
