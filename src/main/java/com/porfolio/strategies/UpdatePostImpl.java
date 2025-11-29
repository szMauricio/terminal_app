package com.porfolio.strategies;

import java.util.Scanner;

import com.porfolio.enums.OptionType;

public class UpdatePostImpl implements OptionInterface {

    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Update Post");
    }

    @Override
    public void execute(Scanner scanner) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.UPDATE_POST;
    }

}
