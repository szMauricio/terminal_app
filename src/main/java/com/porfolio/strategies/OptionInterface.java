package com.porfolio.strategies;

import java.util.Scanner;

import com.porfolio.enums.OptionType;

public interface OptionInterface {
    String getMessage();

    void execute(Scanner scanner);

    OptionType getOptionType();

}
