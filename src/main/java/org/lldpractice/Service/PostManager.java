package org.lldpractice.Service;

import org.lldpractice.Models.Post;
import org.lldpractice.Models.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class PostManager {
    private final Map<Long, Post> postMap;// map of postId to Posts
    private final UserManager userManager;//
    public PostManager() {
        postMap = new HashMap<>();
        userManager = new UserManager();
    }

    public long createNewPost(String content, User user) {
        long id = postMap.size()+1;

        Post post = new Post(id, user, content);
        postMap.put(id, post);
        user.addPost(post);
        System.out.println("Created Post:, PostId:"+ post.getId()+ " ,UserId:"+ user.getId());

        return id;
    }

    // similarly other crud operations


}
