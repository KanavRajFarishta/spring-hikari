package com.krf.project.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.krf.project.service.DemoService;

@RestController
@RequestMapping("/api")
public class DemoController {
	
	private final DemoService service;
	
	public DemoController(DemoService service) {
        this.service = service;
    }
	
	@GetMapping("/test")
    public ResponseEntity<String> test() {
        service.performDbCalls();
        return ResponseEntity.ok("DB calls done. Check logs.");
    }

}
