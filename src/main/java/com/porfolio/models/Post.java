package com.porfolio.models;

public class Post {
    private String message;

    public Post(String message) {
        this.message = message;
    }

    public Post() {
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Post [message=" + message + "]";
    }

}
