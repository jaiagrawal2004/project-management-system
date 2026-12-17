package com.jai.controller;

import com.jai.domain.PlanType;
import com.jai.exception.ProjectException;
import com.jai.exception.UserException;
import com.jai.model.Subscription;
import com.jai.model.User;
import com.jai.service.SubscriptionService;
import com.jai.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<Subscription> createSubscription(
            @RequestHeader("Authorization") String jwt) throws UserException, ProjectException {
        User user = userService.findUserProfileByJwt(jwt);
        Subscription createdSubscription = subscriptionService.createSubscription(user);
        return new ResponseEntity<>(createdSubscription, HttpStatus.CREATED);
    }

    @GetMapping("/user")
    public ResponseEntity<Subscription> getUserSubscription(
            @RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUserProfileByJwt(jwt);
        Subscription userSubscription = subscriptionService.getUserSubscription(user.getId());

        if (userSubscription != null) {
            return new ResponseEntity<>(userSubscription, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/upgrade")
    public ResponseEntity<Subscription> upgradeSubscription(
            @RequestHeader("Authorization") String jwt,
            @RequestParam PlanType planType) throws UserException, ProjectException {
        User user = userService.findUserProfileByJwt(jwt);
        Subscription upgradedSubscription = subscriptionService.upgradeSubscription(user.getId(), planType);
        return new ResponseEntity<>(upgradedSubscription, HttpStatus.OK);
    }

    @GetMapping("/isValid/{userId}")
    public ResponseEntity<Boolean> isValidSubscription(@PathVariable Long userId) throws Exception {
        Subscription subscription = subscriptionService.getUserSubscription(userId);
        if (subscription != null) {
            boolean isValid = subscriptionService.isValid(subscription);
            return new ResponseEntity<>(isValid, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}