package com.porfolio.strategies;

import java.util.Scanner;

import com.porfolio.enums.OptionType;

public class ExitImpl implements OptionInterface {

    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Exit");
    }

    @Override
    public void execute(Scanner scanner) {
        System.out.println("Exiting...");
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.EXIT;
    }

}
