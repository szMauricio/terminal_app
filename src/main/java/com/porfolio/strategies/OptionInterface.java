package com.porfolio.strategies;

import com.porfolio.enums.OptionType;

public interface OptionInterface {
    String getMessage();

    void execute();

    OptionType getOptionType();

}
