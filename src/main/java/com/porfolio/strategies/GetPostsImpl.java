package com.porfolio.strategies;

import java.util.Scanner;

import com.porfolio.enums.OptionType;

public class GetPostsImpl implements OptionInterface {

    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Get Posts");
    }

    @Override
    public void execute(Scanner scanner) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.GET_POSTS;
    }

}
