package com.example.demo.controller.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.LoaiMonHoc;
import com.example.demo.entity.Lop;
import com.example.demo.entity.MonHoc;
import com.example.demo.servieces.LoaiMonHocService;
import com.example.demo.servieces.MonHocService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequestMapping("/MonHoc")
public class MonHocWebController {
	
	@Autowired
	private LoaiMonHocService Lmonservieces;
	@Autowired
	private MonHocService monhocservieces;
	@GetMapping	
	public String showmonhoc( Model model, @RequestParam(name = "page",defaultValue = "1") int page) {
		List<LoaiMonHoc> loaimon = Lmonservieces.getAll();
    	Pageable pageable = PageRequest.of(page -1, 10);
    	Page<MonHoc> dsmonhoc= monhocservieces.findAll(pageable);
    	model.addAttribute("dsmonhoc",dsmonhoc.getContent());
    	model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", dsmonhoc.getTotalPages());
    	model.addAttribute("loaimon",loaimon); 
    	model.addAttribute("pageName","MonHoc");
		return "QLSV";	
	}
	 @PostMapping
	    public String create(@ModelAttribute MonHoc monhoc,@RequestParam("idLoai") Long id, RedirectAttributes redirectAttributes) {
		 		LoaiMonHoc loaimon = Lmonservieces.getById(id);
	    		monhoc.setLoaiMonHoc(loaimon);
	    		monhocservieces.create(monhoc);
	            redirectAttributes.addFlashAttribute("success", "Thêm Lớp thành công!");
	        return "redirect:/MonHoc";
	    }
	 @PreAuthorize("hasAuthority('ADMIN')")
	 @DeleteMapping("/delete/{id}")
	    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
	        try {
	            monhocservieces.delete(id);
	            redirectAttributes.addFlashAttribute("success", "Xóa môn thành công!");
	        } catch (Exception e) {
	            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa môn: " + e.getMessage());
	        }
	        return "redirect:/MonHoc";
	    }
	 @PreAuthorize("hasAuthority('ADMIN')")
	 @PutMapping("/update")
	 public String putMethodName(@RequestParam("idLoaiMon") Long id,@ModelAttribute MonHoc monhoc,
			 RedirectAttributes redirectAttributes) {
		 		LoaiMonHoc loiamon = Lmonservieces.getById(id);
		 		monhoc.setLoaiMonHoc(loiamon);
		 		monhocservieces.update (monhoc);
		 		redirectAttributes.addFlashAttribute("success", "cập nhật môn thành công!");
	 	
	 	return "redirect:/MonHoc";
	 }
	 
	 
	 
	 
	 
}
