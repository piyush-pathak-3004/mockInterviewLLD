package org.lldpractice.mockInterview1.Models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private long id;
    private String name;
    private String email;
    private List<Post> posts;
    private List<User> follower;
    private List<User> follows;

    public User(long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        posts = new ArrayList<>();
        follower = new ArrayList<>();
        follows = new ArrayList<>();
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public List<User> getFollower() {
        return follower;
    }

    public List<User> getFollows() {
        return follows;
    }


    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }

    public void setFollower(List<User> follower) {
        this.follower = follower;
    }

    public void setFollows(List<User> follows) {
        this.follows = follows;
    }

    public void addFollows(User user) {
        this.follows.add(user);
    }

    public void addFollower(User user) {
        this.follower.add(user);
    }

    public void addPost(Post post) {
        this.posts.add(post);
    }
}
