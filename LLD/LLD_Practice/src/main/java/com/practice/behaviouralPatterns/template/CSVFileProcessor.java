package com.practice.behaviouralPatterns.template;

public class CSVFileProcessor extends FileProcessor {

    @Override
    protected boolean validate() {
        System.out.println("Validating CSV");
        return true;
    }

    @Override
    protected void parse() {
        System.out.println("Parsing CSV");
    }
}
