package com.porfolio.strategies;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.porfolio.enums.OptionType;
import com.porfolio.models.Post;

import static com.porfolio.Main.FILE_PATH;

public class AddPostImpl implements OptionInterface {
    private final ObjectMapper objectMapper;

    public AddPostImpl() {
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Add Post");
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

            System.out.print("Write your post: ");
            String message = scanner.nextLine();
            posts.add(new Post(message));

            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, posts);
            System.out.println("Post created successfully");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.ADD_POST;
    }

}
