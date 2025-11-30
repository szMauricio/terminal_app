package com.porfolio.strategies;

import static com.porfolio.Main.FILE_PATH;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.porfolio.enums.OptionType;
import com.porfolio.models.Post;

public class GetPostsImpl implements OptionInterface {
    private final ObjectMapper objectMapper;

    public GetPostsImpl() {
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Get Posts");
    }

    @Override
    public void execute(Scanner scanner) {
        File file = new File(FILE_PATH);
        List<Post> posts;

        try {
            if (file.exists()) {
                posts = objectMapper.readValue(file, new TypeReference<>() {
                });
            } else {
                posts = new ArrayList<>();
            }

            System.out.println("List of posts: ");
            posts.stream().map(Post::getMessage).map("- "::concat).forEach(System.out::println);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.GET_POSTS;
    }

}
