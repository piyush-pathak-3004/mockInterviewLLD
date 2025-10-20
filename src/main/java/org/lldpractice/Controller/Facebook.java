package org.lldpractice.Controller;

import org.lldpractice.Service.PostManager;
import org.lldpractice.Service.UserManager;

public class Facebook {
    private final UserManager userManager;
    private final PostManager postManager;

    public Facebook() {
        userManager = new UserManager();
        postManager = new PostManager();
    }




}
