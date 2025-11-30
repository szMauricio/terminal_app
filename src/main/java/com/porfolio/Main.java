package com.porfolio;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.porfolio.enums.OptionType;
import com.porfolio.strategies.AddPostImpl;
import com.porfolio.strategies.DeletePostImpl;
import com.porfolio.strategies.ExitImpl;
import com.porfolio.strategies.GetPostsImpl;
import com.porfolio.strategies.OptionInterface;
import com.porfolio.strategies.UpdatePostImpl;
import com.porfolio.utils.InputUtils;

public class Main {
    public static final String FILE_PATH = "src/main/resources/posts.json";

    public static void main(String[] args) {
        List<OptionInterface> strategyOptions = List.of(new AddPostImpl(), new DeletePostImpl(), new ExitImpl(),
                new GetPostsImpl(), new UpdatePostImpl());

        Map<OptionType, OptionInterface> strategyOptionsMap = strategyOptions.stream()
                .collect(Collectors.toMap(OptionInterface::getOptionType, Function.identity()));

        Scanner sc = new Scanner(System.in);

        int option = 1;

        while (option != 0) {
            System.out.println("Choose an option: ");
            strategyOptions.stream().sorted(Comparator.comparingInt(value -> value.getOptionType().getValue()))
                    .forEach(optionInterface -> System.out.println(optionInterface.getMessage()));

            option = InputUtils.readInt(sc);

            OptionType optionType = OptionType.getOptionType(option);

            OptionInterface selectedOptionInterface = strategyOptionsMap.get(optionType);

            if (selectedOptionInterface != null) {
                selectedOptionInterface.execute(sc);
            }
        }

        sc.close();
    }
}