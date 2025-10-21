package org.lldpractice.mockInterview1.Service;

import org.lldpractice.mockInterview1.Models.Post;
import org.lldpractice.mockInterview1.Models.User;

import java.util.*;
import java.util.stream.Collectors;

public class UserManager {
    private final Map<Long, User> userMap;


    public UserManager() {
        this.userMap = new HashMap<>();
    }

    public long createNewUser(String name, String email) {

        long id = userMap.size();

        User user = new User(id+1, name, email);
        userMap.put(id, user);

        System.out.println("Created User, UserId: "+ user.getId());

        return id;
    }

    public User getUser(long id) {
        return userMap.get(id);
    }

    // userA follows UserB
    public void follow(long  userAId, long userBId) {
        User userA = userMap.get(userAId);
        User userB = userMap.get(userBId);

        userA.addFollows(userB);
        userB.addFollower(userA);


        userMap.put(userA.getId(), userA);
        userMap.put(userB.getId(), userB);
    }


    public List<Post> getPaginatedPostList(long id, int offset, int pageSize) {
        User user = userMap.get(id);
        return user.getPosts().subList(offset, Math.min(user.getPosts().size(), offset+pageSize));
    }


    public List<Post> getPaginatedHomeFeed(long id, int pageSize) {
        User user = userMap.get(id);
        List<Post> feedPosts = user.getFollows().stream()
                .filter(followed -> followed.getPosts() != null)
                .flatMap(followed -> followed.getPosts().stream()
                        .sorted(Comparator.comparing(Post::getCreate_At).reversed())
                        .limit(3)) // take top 3 per followed user
                .sorted(Comparator.comparing(Post::getCreate_At).reversed()) // sort all combined posts
                .limit(pageSize) // cap by page size
                .collect(Collectors.toList());

        return feedPosts;
    }


}
