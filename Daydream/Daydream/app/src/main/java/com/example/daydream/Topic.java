package com.example.daydream;

public class Topic {
    private final String name;
    private final int courseCount;
    private final int imageResourceId;

    public Topic(String name, int courseCount, int imageResourceId) {
        this.name = name;
        this.courseCount = courseCount;
        this.imageResourceId = imageResourceId;
    }

    public String getName() {
        return name;
    }

    public int getCourseCount() {
        return courseCount;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}
