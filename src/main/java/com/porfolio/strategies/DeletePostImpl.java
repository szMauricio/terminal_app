package com.porfolio.strategies;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

import com.porfolio.enums.OptionType;
import com.porfolio.models.Post;
import com.porfolio.repositories.PostRepository;
import com.porfolio.utils.InputUtils;

public class DeletePostImpl implements OptionInterface {
    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Delete Post");
    }

    @Override
    public void execute(Scanner scanner) {
        List<Post> posts;

        try {
            posts = PostRepository.load();

            System.out.println("Which post do you want to delete? ");
            IntStream.range(0, posts.size())
                    .forEach(i -> System.out.println(i + ": " + posts.get(i).getMessage()));

            int i = InputUtils.readInt(scanner);

            if (i >= posts.size() || i < 0) {
                System.out.println("Post not found");
            } else {
                posts.remove(i);
                PostRepository.save(posts);
                System.out.println("Post deleted successfully");
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.DELETE_POST;
    }

}
