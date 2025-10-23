package com.example.demo.controller.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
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

import com.example.demo.dto.SinhVienDTO;
import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.Lop;
import com.example.demo.entity.SinhVien;
import com.example.demo.servieces.ChuyenNganhService;
import com.example.demo.servieces.LopService;
import com.example.demo.servieces.SinhVienService;


@Controller
@RequestMapping("/Lop")
public class LopWebContronller {
	@Autowired
    private LopService service;
    @Autowired
    private ChuyenNganhService cnService;
    @Autowired
    private SinhVienService sinhVienService;
	@GetMapping	
	 public String showlop( Model model, @RequestParam(name = "page",defaultValue = "1") int page) {
		List<ChuyenNganh> danhSachcn = cnService.getAll();
    	Pageable pageable = PageRequest.of(page -1, 10);
    	Page<Lop> lop= service.findAll(pageable);
    	for (Lop lop1 : lop) {
			
		}
    	model.addAttribute("DsLop",lop.getContent());
    	model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", lop.getTotalPages());
    	model.addAttribute("dscn",danhSachcn); 
    	model.addAttribute("pageName","Lop");
		return "QLSV";	
	}
	
	@GetMapping("filters/{idChuyenNganh}")
	 public String showlop1( Model model,
			 @PathVariable(name = "idChuyenNganh") Long idChuyenNganh,
			 @RequestParam(name = "page",defaultValue = "1") int page) {
		List<ChuyenNganh> danhSachcn = cnService.getAll();
   	Pageable pageable = PageRequest.of(page -1, 10);
   	Page<Lop> lop= service.findAllbyudchuyennganh(pageable, idChuyenNganh);
   	model.addAttribute("DsLop",lop.getContent());
   	model.addAttribute("currentPage", page);
   	model.addAttribute("TotalPage", lop.getTotalPages());
   	model.addAttribute("dscn",danhSachcn); 
   	model.addAttribute("pageName","Lop");
		return "QLSV";	
	}
	@GetMapping("/{idLop}")
    public ResponseEntity<List<SinhVienDTO>> getSinhVienByLop(@PathVariable(name="idLop") Long idLop) {
        List<SinhVienDTO> sinhVienDTOs = sinhVienService.findSinhVinenByLopid(idLop);
        System.out.println(sinhVienDTOs.size()+"##################");
        return ResponseEntity.ok(sinhVienDTOs);
    }

	@GetMapping("/search")
    public String findName(Model model,@RequestParam(name = "query", required = false) String query
    						,@RequestParam(name="page",defaultValue = "1") int page) {
		List<ChuyenNganh> danhSachcn = cnService.getAll();
    	Pageable pageable = PageRequest.of(page -1, 10);
    	Page<Lop> lop= service.searchChuyeNganh(query, pageable);
    	model.addAttribute("DsLop",lop.getContent());
    	model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", lop.getTotalPages());
    	model.addAttribute("dscn",danhSachcn);  	
    	model.addAttribute("query",query); 
    	model.addAttribute("pageName","Lop");
		return "QLSV";	
    }

    @PostMapping
    public String create(@ModelAttribute Lop lop,@RequestParam("idChuyenNganh") Long id, RedirectAttributes redirectAttributes) {
    		ChuyenNganh chuyennganh  = cnService.getById(id);
    		lop.setChuyenNganh(chuyennganh);
    		lop.setSiSo(0);
    		service.create(lop);
            redirectAttributes.addFlashAttribute("success", "Thêm Lớp thành công!");
        return "redirect:/Lop";
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/update")
    public String update(@ModelAttribute Lop lop,@RequestParam("idChuyenNganh") Long id, RedirectAttributes redirectAttributes) {
        try {
        	
        	ChuyenNganh chuyennganh  = cnService.getById(id);
    		lop.setChuyenNganh(chuyennganh);
            service.update(lop);
            redirectAttributes.addFlashAttribute("success", "Cập nhật Lớp thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi cập nhật Lớp: " + e.getMessage());
        }
        return "redirect:/Lop";
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            service.delete(id);
            redirectAttributes.addFlashAttribute("success", "Xóa Lớp thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa Lớp: " + e.getMessage());
        }
        return "redirect:/Lop";
    }
}
