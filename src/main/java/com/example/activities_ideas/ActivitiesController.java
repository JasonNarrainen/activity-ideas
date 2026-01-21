package com.example.activities_ideas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
public class ActivitiesController {

    private List<Activity> activities = new ArrayList<>();
    private Random random = new Random();

    public ActivitiesController() {
        activities.addAll(List.of(
                new Activity("Cinema"),
                new Activity("House party"),
                new Activity("Soccer"),
                new Activity("Restaurant")
        ));
    }

    @GetMapping("/activities")
    List<Activity> readActivities() {
        return activities;
    }

    @GetMapping("/randomActivity")
    Activity randomActivity() {
        return activities.get(random.nextInt(activities.size()));
    }

    @PostMapping("/activities")
    public Activity createActivity(@RequestBody Activity activity) {
        activities.add(activity);
        return activities.stream().filter(currActivity -> currActivity.getName().equalsIgnoreCase(activity.getName())).findFirst().get();
    }

    public List<Activity> getActivities() {
        return activities;
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }

    public Random getRandom() {
        return random;
    }

    public void setRandom(Random random) {
        this.random = random;
    }
}
