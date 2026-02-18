package com.shortify.resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/test")
public class TestResource {

    @GetMapping
    public String testResource() {
        return "Sucessfully Executed";

    }
}
