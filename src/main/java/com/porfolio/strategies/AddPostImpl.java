package com.porfolio.strategies;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import com.porfolio.enums.OptionType;
import com.porfolio.models.Post;
import com.porfolio.repositories.PostRepository;

public class AddPostImpl implements OptionInterface {
    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Add Post");
    }

    @Override
    public void execute(Scanner scanner) {
        List<Post> posts;
        try {
            posts = PostRepository.load();

            System.out.print("Write your post: ");
            String message = scanner.nextLine();
            posts.add(new Post(message));

            PostRepository.save(posts);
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
