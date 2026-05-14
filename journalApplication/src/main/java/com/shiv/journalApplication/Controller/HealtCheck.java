package com.shiv.journalApplication.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealtCheck
{
    @GetMapping("/healt-check")
    public String HealtCheck()
    {
        return "Jay Ganesh...";
    }
}
