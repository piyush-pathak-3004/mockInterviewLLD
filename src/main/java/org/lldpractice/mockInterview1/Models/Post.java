package org.lldpractice.mockInterview1.Models;

import java.util.Date;

public class Post {
    private long id;
    private String content;
    private Date create_At;
    private User user;

    public Post(long id, User user, String content) {
        this.id = id;
        this.content = content;
        this.user = user;
        this.create_At = new Date();
    }

    public long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public Date getCreate_At() {
        return create_At;
    }

    public User getUser() {
        return user;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreate_At(Date create_At) {
        this.create_At = create_At;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Id: "+ this.id + ", content: " + this.content;
    }
}
