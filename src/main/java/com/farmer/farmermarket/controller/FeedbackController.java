package com.farmer.farmermarket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.farmer.farmermarket.entity.Feedback;
import com.farmer.farmermarket.service.FeedbackService;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/feedback")
    public String feedbackPage(Model model) {

        model.addAttribute("feedback", new Feedback());

        return "feedback";
    }

    @PostMapping("/feedback")
    public String saveFeedback(Feedback feedback) {

        feedbackService.saveFeedback(feedback);

        return "feedback-success";
    }

    @GetMapping("/view-feedback")
    public String viewFeedback(Model model) {

        model.addAttribute("feedbacks",
                feedbackService.getAllFeedback());

        return "view-feedback";
    }

}
