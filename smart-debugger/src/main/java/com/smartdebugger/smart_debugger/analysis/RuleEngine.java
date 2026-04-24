package com.smartdebugger.smart_debugger.analysis;

import com.smartdebugger.smart_debugger.model.ErrorDetail;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RuleEngine {

    public List<ErrorDetail> applyRules(String code) {

        List<ErrorDetail> issues = new ArrayList<>();

        //  Infinite loop detection
        if (code.contains("while(true)")) {
            issues.add(new ErrorDetail(
                    1,
                    "Possible infinite loop",
                    "Your loop may run forever.",
                    "Add a break condition inside the loop."
            ));
        }

        //  Unused variable (basic check)
        if (code.contains("int") && !code.contains("System.out")) {
            issues.add(new ErrorDetail(
                    1,
                    "Variable might be unused",
                    "You declared a variable but never used it.",
                    "Use the variable or remove it."
            ));
        }

        return issues;
    }
}