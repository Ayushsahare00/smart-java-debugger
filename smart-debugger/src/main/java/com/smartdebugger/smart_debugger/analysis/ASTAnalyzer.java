package com.smartdebugger.smart_debugger.analysis;

import org.springframework.stereotype.Component;
import com.smartdebugger.smart_debugger.model.ErrorDetail;

import java.util.ArrayList;
import java.util.List;

@Component
public class ASTAnalyzer {

    public List<ErrorDetail> analyze(String code) {

        List<ErrorDetail> issues = new ArrayList<>();

        //  Example Rule 1: Missing main method
        if (!code.contains("public static void main")) {
            issues.add(new ErrorDetail(
                    1,
                    "Missing main method",
                    "Your program does not have a main method.",
                    "Add: public static void main(String[] args)"
            ));
        }

        //  Example Rule 2: System.out typo
        if (code.contains("System.out.print") && !code.contains("System.out.println")) {
            issues.add(new ErrorDetail(
                    1,
                    "Possible typo in print",
                    "You might be missing 'ln' in println.",
                    "Use System.out.println() if you want newline."
            ));
        }

        return issues;
    }
}