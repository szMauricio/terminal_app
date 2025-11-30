package com.porfolio.repositories;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.porfolio.Main;
import com.porfolio.models.Post;

public class PostRepository {
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final File file = new File(Main.FILE_PATH);

    public static List<Post> load() throws IOException {
        if (!file.exists())
            return new ArrayList<>();
        return mapper.readValue(file, new TypeReference<>() {
        });
    }

    public static void save(List<Post> posts) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, posts);
    }
}
