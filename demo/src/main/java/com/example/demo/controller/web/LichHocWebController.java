package com.example.demo.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/LichHoc")
public class LichHocWebController {
	@GetMapping	
	public String showKhoahtml()
	{
		return "LichHoc";	
	}
}
