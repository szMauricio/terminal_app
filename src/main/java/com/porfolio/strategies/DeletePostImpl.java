package com.porfolio.strategies;

import java.util.Scanner;

import com.porfolio.enums.OptionType;

public class DeletePostImpl implements OptionInterface {

    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Delete Post");
    }

    @Override
    public void execute(Scanner scanner) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.DELETE_POST;
    }

}
