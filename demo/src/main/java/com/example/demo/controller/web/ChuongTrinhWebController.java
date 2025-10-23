package com.example.demo.controller.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.ChuongTrinh;
import com.example.demo.entity.ChuongTrinhId;
import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.MonHoc;
import com.example.demo.servieces.ChuongTrinhService;
import com.example.demo.servieces.ChuyenNganhService;
import com.example.demo.servieces.MonHocService;

@Controller
@RequestMapping("/ChuongTrinh")
public class ChuongTrinhWebController {
    @Autowired
    private ChuongTrinhService service;
    @Autowired 
    private ChuyenNganhService cnServices;
    @Autowired 
    private MonHocService monsevices;
    
    
    
    @GetMapping
    public String listChuongTrinh(Model model,
                                  @RequestParam(name = "page", defaultValue = "1") int page) {
        Pageable pageable = PageRequest.of(page - 1, 10);
        Page<ChuongTrinh> chuongTrinhPage = service.getall(pageable);
        model.addAttribute("DsMonHoc",monsevices.getAll());
        model.addAttribute("DsChuyenNganh",cnServices.getAll());
        model.addAttribute("DsChuongTrinh", chuongTrinhPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("TotalPage", chuongTrinhPage.getTotalPages());
        model.addAttribute("pageName", "ChuongTrinh");

        return "QLSV";
    }

    @GetMapping("/search")
    public String search(Model model, 
                         @RequestParam(name = "idChuyenNganh", required = false) String query,
                         @RequestParam(name = "page", defaultValue = "1") int page) {
        Pageable pageable = PageRequest.of(page - 1, 11);
        Page<ChuongTrinh> chuongTrinhPage;

  
            chuongTrinhPage = service.findByChuyenNganh(query, pageable);
            System.out.println(chuongTrinhPage.getSize()+"###1");
            if (chuongTrinhPage.isEmpty()) {
                chuongTrinhPage = service.findByMonHoc(query, pageable);
            }

        model.addAttribute("DsChuongTrinh", chuongTrinhPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("TotalPage", chuongTrinhPage.getTotalPages());
        model.addAttribute("pageName", "ChuongTrinh");

        return "QLSV";
    }
    @PostMapping
    public String create(@ModelAttribute("ChuongTrinh") ChuongTrinh chuongTrinh,
    					@RequestParam("idChuyenNganh") Long idChuyenNganh, 
    					@RequestParam("idMonHoc") Long idMonHoc, RedirectAttributes redirectAttributes) {
        try {
        	ChuongTrinhId chuongTrinhId = new ChuongTrinhId(idChuyenNganh, idMonHoc);
        	MonHoc monhoc = monsevices.getById(idMonHoc);
        	ChuyenNganh chuyennganh = cnServices.getById(idChuyenNganh);
        	chuongTrinh.setChuyenNganh(chuyennganh);
        	chuongTrinh.setId(chuongTrinhId);
        	chuongTrinh.setMonHoc(monhoc);
            service.create(chuongTrinh);
            redirectAttributes.addFlashAttribute("success", "Thêm chương trình thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi thêm chương trình: " + e.getMessage());
        }
        return "redirect:/ChuongTrinh";
    }

    @PutMapping("/update")
    public String update(@ModelAttribute ChuongTrinh chuongTrinh,
    		@RequestParam("idChuyenNganh") Long idChuyenNganh, 
			@RequestParam("idMonHoc") Long idMonHoc,
			RedirectAttributes redirectAttributes) {
        try {
        	System.out.println(idChuyenNganh+"######"+idMonHoc);
        	ChuongTrinhId chuongTrinhId = new ChuongTrinhId(idChuyenNganh, idMonHoc);
        	MonHoc monhoc = monsevices.getById(idMonHoc);
        	ChuyenNganh chuyennganh = cnServices.getById(idChuyenNganh);
        	chuongTrinh.setChuyenNganh(chuyennganh);
        	chuongTrinh.setId(chuongTrinhId);
        	chuongTrinh.setMonHoc(monhoc);
            service.create(chuongTrinh);
            redirectAttributes.addFlashAttribute("success", "Cập nhật chương trình thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi cập nhật chương trình: " + e.getMessage());
        }
        return "redirect:/ChuongTrinh";
    }

    @DeleteMapping("/delete/{idChuyenNganh}/{idMonHoc}")
    public String delete(@PathVariable("idChuyenNganh") Long idChuyenNganh, @PathVariable("idMonHoc") Long idMonHoc, RedirectAttributes redirectAttributes) {
        try {
            ChuongTrinhId id = new ChuongTrinhId(idChuyenNganh, idMonHoc);
            service.delete(id);
            redirectAttributes.addFlashAttribute("success", "Xóa chương trình thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa chương trình: " + e.getMessage());
        }
        return "redirect:/ChuongTrinh";
    }
}
