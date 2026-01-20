package com.coderjd.practice.spring_boot_internationalization.controller;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LocaleController {
    @RequestMapping("/locale")
public String locale() {
    return "locale";
}
}
