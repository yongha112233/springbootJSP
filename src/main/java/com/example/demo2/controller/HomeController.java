package com.example.demo2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	// 회원 전체 보기
	@GetMapping("/")
	public String indexGet(Model model) {
		model.addAttribute("message", "(접속자 : admin)");
		return "index";
	}
	
	
}
