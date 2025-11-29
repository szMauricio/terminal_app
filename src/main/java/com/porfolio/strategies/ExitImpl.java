package com.porfolio.strategies;

import com.porfolio.enums.OptionType;

public class ExitImpl implements OptionInterface {

    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Exit");
    }

    @Override
    public void execute() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.EXIT;
    }

}
