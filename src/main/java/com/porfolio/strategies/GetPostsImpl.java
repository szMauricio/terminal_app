package com.porfolio.strategies;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import com.porfolio.enums.OptionType;
import com.porfolio.models.Post;
import com.porfolio.repositories.PostRepository;

public class GetPostsImpl implements OptionInterface {
    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Get Posts");
    }

    @Override
    public void execute(Scanner scanner) {
        List<Post> posts;

        try {
            posts = PostRepository.load();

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
