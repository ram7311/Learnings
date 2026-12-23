package com.practice.behaviouralPatterns.template;

public abstract class FileProcessor {

    //process() is final
    //Order is enforced
    //Subclasses fill in details
    public final void process(){
        openFile();
        if(!validate())
            return;
        parse();
        closeFile();
    }

    protected void openFile(){
        System.out.println("Opening File");
    }
    protected abstract boolean validate();
    protected abstract void parse();
    protected void closeFile(){
        System.out.println("Closing file");
    }
}