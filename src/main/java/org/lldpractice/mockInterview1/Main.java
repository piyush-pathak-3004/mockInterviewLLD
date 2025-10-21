package org.lldpractice.mockInterview1;

import org.lldpractice.mockInterview1.Models.Post;
import org.lldpractice.mockInterview1.Service.PostManager;
import org.lldpractice.mockInterview1.Service.UserManager;

import java.util.List;

public class Main {
    public static void main(String[] args) {


        UserManager userManager = new UserManager();
        PostManager postManager = new PostManager();

        System.out.println("here1......");


        long userPiyushId = userManager.createNewUser("Piyush", "piysuhpathak2004@gmail,com");
        long userHemantId = userManager.createNewUser("Hemant", "hemant@gmail,com");
        long userCronicId =userManager.createNewUser("Cronic", "cronic@gmail,com");

        System.out.println("here2......");

        userManager.follow(userCronicId, userHemantId); //cronic followes hemant

        long hematPostId1 = postManager.createNewPost("my first post", userManager.getUser(userHemantId));
        long hematPostId2 = postManager.createNewPost("my second post", userManager.getUser(userHemantId));
        long hematPostId3 = postManager.createNewPost("my third post", userManager.getUser(userHemantId));
        long hematPostId4 = postManager.createNewPost("my fourth post", userManager.getUser(userHemantId));


        List<Post> posts = userManager.getPaginatedPostList(userHemantId, 0, 2);

        System.out.println(posts);


    }
}


/*
*POST Entity
* post_id, content, created_AT, author
*
*
*
*USER Entity
* id, name, email, List<Post>, List<User>
*
*
*
* PostManager
* -------------------------
* creatPost()
* deletePost();
* getPost();
* UpdatePost()
*
*
*
* UserManager
* -----------------------------
* createUser()
* deleteuser()
* getUser()
* UpdateUser()
*
*
*
* MiniBlog
* ------------------------------------
* PostManager
* UserManager
*
* ---------------------------------------------
* createPost(userId, Post)
*
* */