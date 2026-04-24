package com.smartdebugger.smart_debugger.service;

import org.springframework.stereotype.Service;

@Service
public class ErrorAnalyzerService {

    // Get Error Type
    public String getErrorType(String error) {
        if (error == null) return "Unknown Error";

        String msg = error.toLowerCase();

        // Runtime Errors
        if (msg.contains("nullpointerexception")) return "NullPointerException";
        if (msg.contains("arrayindexoutofboundsexception")) return "ArrayIndexOutOfBoundsException";
        if (msg.contains("arithmeticexception")) return "ArithmeticException";
        if (msg.contains("stackoverflowerror")) return "StackOverflowError";
        if (msg.contains("numberformatexception")) return "NumberFormatException";

        // Compile Errors
        if (msg.contains("cannot find symbol")) return "Compilation Error";
        if (msg.contains("';' expected")) return "Syntax Error";
        if (msg.contains("incompatible types")) return "Type Mismatch";
        if (msg.contains("missing return statement")) return "Missing Return Statement";
        if (msg.contains("unreachable statement")) return "Unreachable Code";
        if (msg.contains("might not have been initialized")) return "Uninitialized Variable";

        // Special
        if (msg.contains("execution timed out")) return "Time Limit Exceeded";

        return "Unknown Error";
    }

    //  Explanation
    public String getExplanation(String error) {

        if (error == null) return "No error information available.";

        String msg = error.toLowerCase();

        // Runtime
        if (msg.contains("nullpointerexception"))
            return "You are trying to use an object that has not been initialized (null).";

        if (msg.contains("arrayindexoutofboundsexception"))
            return "You are accessing an array index that is outside its valid range.";

        if (msg.contains("arithmeticexception"))
            return "You attempted to divide a number by zero.";

        if (msg.contains("stackoverflowerror"))
            return "Your recursive function is calling itself infinitely without a stopping condition.";

        if (msg.contains("numberformatexception"))
            return "You are trying to convert a string into a number, but the format is invalid.";

        // Compile
        if (msg.contains("';' expected"))
            return "You forgot to add a semicolon at the end of a statement.";

        if (msg.contains("cannot find symbol"))
            return "Java cannot recognize a variable, method, or class. It may not be declared.";

        if (msg.contains("incompatible types"))
            return "You are assigning a value to a variable of a different data type.";

        if (msg.contains("missing return statement"))
            return "Your method is declared to return a value but does not return anything.";

        if (msg.contains("unreachable statement"))
            return "This code will never execute because of a previous return or break.";

        if (msg.contains("might not have been initialized"))
            return "You are using a variable before assigning it any value.";

        // Special
        if (msg.contains("execution timed out"))
            return "Your program took too long to execute, possibly due to an infinite loop.";

        return "An unexpected error occurred in your program.";
    }

    // Suggestion
    public String getSuggestion(String error) {

        if (error == null) return "Check your code.";

        String msg = error.toLowerCase();

        // Runtime
        if (msg.contains("nullpointerexception"))
            return "Initialize the object using 'new' before accessing it.";

        if (msg.contains("arrayindexoutofboundsexception"))
            return "Ensure the index is between 0 and array.length - 1.";

        if (msg.contains("arithmeticexception"))
            return "Check that the denominator is not zero before division.";

        if (msg.contains("stackoverflowerror"))
            return "Add a proper base case to stop recursion.";

        if (msg.contains("numberformatexception"))
            return "Ensure the string contains only numeric values before parsing.";

        // Compile
        if (msg.contains("';' expected"))
            return "Add a semicolon ';' at the end of the statement.";

        if (msg.contains("cannot find symbol"))
            return "Check spelling and declare the variable or method before using it.";

        if (msg.contains("incompatible types"))
            return "Match the variable type with the value being assigned.";

        if (msg.contains("missing return statement"))
            return "Add a return statement that matches the method's return type.";

        if (msg.contains("unreachable statement"))
            return "Remove or reposition code after return, break, or throw.";

        if (msg.contains("might not have been initialized"))
            return "Assign a value to the variable before using it.";

        // Special
        if (msg.contains("execution timed out"))
            return "Check for infinite loops or missing exit conditions.";

        return "Review the error message and correct the code accordingly.";
    }

    //  Example Code
    public String getExample(String error) {

        if (error == null) return "";

        String msg = error.toLowerCase();

        if (msg.contains("nullpointerexception"))
            return "String s = new String();";

        if (msg.contains("arrayindexoutofboundsexception"))
            return "if(index < arr.length) { System.out.println(arr[index]); }";

        if (msg.contains("arithmeticexception"))
            return "if(b != 0) { int result = a / b; }";

        if (msg.contains("numberformatexception"))
            return "int num = Integer.parseInt(\"123\");";

        if (msg.contains("';' expected"))
            return "int a = 10;";

        if (msg.contains("cannot find symbol"))
            return "int a = 5;";

        if (msg.contains("incompatible types"))
            return "int a = 10; // correct type";

        if (msg.contains("missing return statement"))
            return "return value;";

        if (msg.contains("might not have been initialized"))
            return "int a = 0;";

        return "";
    }
}