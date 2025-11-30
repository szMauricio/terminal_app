package com.porfolio.strategies;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

import com.porfolio.enums.OptionType;
import com.porfolio.models.Post;
import com.porfolio.repositories.PostRepository;
import com.porfolio.utils.InputUtils;

public class UpdatePostImpl implements OptionInterface {
    @Override
    public String getMessage() {
        return getOptionType().getValue().toString().concat(": Update Post");
    }

    @Override
    public void execute(Scanner scanner) {
        List<Post> posts;

        try {
            posts = PostRepository.load();

            System.out.println("Which post do you want to update? ");
            IntStream.range(0, posts.size())
                    .forEach(i -> System.out.println(i + ": " + posts.get(i).getMessage()));

            int i = InputUtils.readInt(scanner);

            if (i >= posts.size() || i < 0) {
                System.out.println("Post not found");
            } else {
                System.out.print("Write your new post: ");
                String message = scanner.nextLine();

                Post post = posts.get(i);
                post.setMessage(message);

                PostRepository.save(posts);
                System.out.println("Post updated successfully");
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public OptionType getOptionType() {
        return OptionType.UPDATE_POST;
    }

}
