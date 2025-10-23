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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.Khoa;
import com.example.demo.servieces.ChuyenNganhService;
import com.example.demo.servieces.KhoaService;


@Controller
@RequestMapping("/ChuyenNganh")
public class ChuyenNganhWebController {
    @Autowired
    private ChuyenNganhService service;
    @Autowired
    private KhoaService kService;
	@GetMapping	
	 public String showchuyennganh( Model model, @RequestParam(name = "page",defaultValue = "1") int page) {
		List<Khoa> danhSachKhoa = kService.getAll();
    	Pageable pageable = PageRequest.of(page -1, 10);
    	Page<ChuyenNganh> chuyennganh= service.findAll(pageable);
    	model.addAttribute("DsChuyenNganh",chuyennganh.getContent());
    	model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", chuyennganh.getTotalPages());
    	model.addAttribute("dsKhoa",danhSachKhoa);  	
    	model.addAttribute("pageName","ChuyenNganh"); 
        return "QLSV";	
	}
	@GetMapping("/search")
    public String findName(Model model,@RequestParam(name = "query", required = false) String query
    						,@RequestParam(name="page",defaultValue = "1") int page) {
		List<Khoa> danhSachKhoa = kService.getAll();
    	Pageable pageable = PageRequest.of(page -1, 10);
    	Page<ChuyenNganh> chuyennganh= service.searchChuyeNganh(query, pageable);
    	model.addAttribute("DsChuyenNganh",chuyennganh.getContent());
    	model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", chuyennganh.getTotalPages());
    	model.addAttribute("query", query);
    	model.addAttribute("dsKhoa",danhSachKhoa);
    	model.addAttribute("pageName","ChuyenNganh"); 
        return "QLSV";
    }
	@GetMapping("/filters/{idKhoa}")
    public String findNamed(Model model,@PathVariable(name = "idKhoa") Long idKhoa,
    						@RequestParam(name="page",defaultValue = "1") int page) {
		List<Khoa> danhSachKhoa = kService.getAll();
    	Pageable pageable = PageRequest.of(page -1, 10);
    	Page<ChuyenNganh> chuyennganh= service.findAllbtidkhoa(pageable, idKhoa);
    	model.addAttribute("DsChuyenNganh",chuyennganh.getContent());
    	model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", chuyennganh.getTotalPages());
    	model.addAttribute("dsKhoa",danhSachKhoa);
    	model.addAttribute("pageName","ChuyenNganh"); 
        return "QLSV";
    }

    @PostMapping
    public String create(@ModelAttribute ChuyenNganh chuyennganh,@RequestParam("idKhoa") Long idKhoa, RedirectAttributes redirectAttributes) {
    		Khoa khoa = kService.getById(idKhoa);
    		chuyennganh.setKhoa(khoa);
            service.create(chuyennganh);
            redirectAttributes.addFlashAttribute("success", "Thêm chuyên ngành thành công!");
        return "redirect:/ChuyenNganh";
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/update")
    public String update(@ModelAttribute ChuyenNganh chuyennganh,@RequestParam("idKhoa") Long idKhoa, RedirectAttributes redirectAttributes) {
        try {
    
        	Khoa khoa = kService.getById(idKhoa);
    		chuyennganh.setKhoa(khoa);
            service.update(chuyennganh);
            redirectAttributes.addFlashAttribute("success", "Cập nhật Chuyên Ngành thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi cập nhật Chuyên Ngành: " + e.getMessage());
        }
        return "redirect:/ChuyenNganh";
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            service.delete(id);
            redirectAttributes.addFlashAttribute("success", "Xóa chuyên ngành thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa chuyên ngành: " + e.getMessage());
        }
        return "redirect:/ChuyenNganh";
    }
}
