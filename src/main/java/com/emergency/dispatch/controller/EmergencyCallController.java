package com.emergency.dispatch.controller;

import com.emergency.dispatch.model.EmergencyCall;
import com.emergency.dispatch.service.DispatcherUserService;
import com.emergency.dispatch.service.EmergencyCallService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/calls")
public class EmergencyCallController {

    private final EmergencyCallService callService;
    private final DispatcherUserService userService;

    public EmergencyCallController(EmergencyCallService callService,
                                   DispatcherUserService userService) {
        this.callService = callService;
        this.userService = userService;
    }

    @GetMapping
    public String listCalls(Model model) {
        model.addAttribute("calls", callService.findAllWithDispatcher());
        return "list-calls";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("call", new EmergencyCall());
        model.addAttribute("users", userService.findAll());
        return "create-call";
    }

    @PostMapping("/create")
    public String createCall(@ModelAttribute EmergencyCall call) {
        callService.save(call);
        return "redirect:/calls";
    }

    @GetMapping("/edit/{id}")
    public String editCall(@PathVariable Long id, Model model) {
        model.addAttribute("call", callService.findById(id));
        model.addAttribute("users", userService.findAll());
        return "update-call";
    }

    @PostMapping("/edit/{id}")
    public String updateCall(@PathVariable Long id,
                             @ModelAttribute EmergencyCall updated) {
        callService.update(id, updated);
        return "redirect:/calls";
    }
}
