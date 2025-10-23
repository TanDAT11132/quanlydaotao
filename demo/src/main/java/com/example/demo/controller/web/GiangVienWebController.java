package com.example.demo.controller.web;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.ChuyenNganh;
import com.example.demo.entity.GiangVien;
import com.example.demo.entity.Khoa;
import com.example.demo.entity.Lop;
import com.example.demo.entity.SinhVien;
import com.example.demo.servieces.ChuyenNganhService;
import com.example.demo.servieces.GiangVienService;
import com.example.demo.servieces.KhoaService;


@Controller
@RequestMapping("/GiangVien")
public class GiangVienWebController {
	private static final String UPLOAD_DIR = "C:/imagesinhvien/";
	 @Autowired
	    private GiangVienService service;
	    @Autowired
	    private KhoaService kService;
		@GetMapping	
		 public String showchuyennganh( Model model, @RequestParam(name = "page",defaultValue = "1") int page) {
			List<Khoa> danhSachKhoa = kService.getAll();
	    	Pageable pageable = PageRequest.of(page -1, 10);
	    	Page<GiangVien> gaingvien= service.findAll(pageable);
	    	model.addAttribute("dsgv",gaingvien.getContent());
	    	model.addAttribute("currentPage", page);
	    	model.addAttribute("TotalPage", gaingvien.getTotalPages());
	    	model.addAttribute("dsKhoa",danhSachKhoa);  	
	    	model.addAttribute("pageName","GiangVien"); 
	        return "QLSV";	
		}
		@GetMapping("/filters/{idKhoa}")	
		 public String showchuyennganh( Model model,
				 @PathVariable(name="idKhoa") long idKhoa,
				 @RequestParam(name = "page",defaultValue = "1") int page) {
			List<Khoa> danhSachKhoa = kService.getAll();
	    	Pageable pageable = PageRequest.of(page -1, 10);
	    	Page<GiangVien> gaingvien= service.findAllbyidkhoa(pageable, idKhoa);
	    	model.addAttribute("dsgv",gaingvien.getContent());
	    	model.addAttribute("currentPage", page);
	    	model.addAttribute("TotalPage", gaingvien.getTotalPages());
	    	model.addAttribute("dsKhoa",danhSachKhoa);  	
	    	model.addAttribute("pageName","GiangVien"); 
	        return "QLSV";	
		}
		@GetMapping("/search")
	    public String findName(Model model,@RequestParam(name = "query", required = false) String query
	    						,@RequestParam(name="page",defaultValue = "1") int page) {
			List<Khoa> danhSachKhoa = kService.getAll();
	    	Pageable pageable = PageRequest.of(page -1, 10);
	    	Page<GiangVien> gaingvien= service.searchChuyeNganh(query, pageable);
	    	model.addAttribute("dsgv",gaingvien.getContent());
	    	model.addAttribute("currentPage", page);
	    	model.addAttribute("TotalPage", gaingvien.getTotalPages());
	    	model.addAttribute("query", query);
	    	model.addAttribute("dsKhoa",danhSachKhoa);
	    	model.addAttribute("pageName","GiangVien"); 
	        return "QLSV";
	    }

	   
		@PreAuthorize("hasAuthority('ADMIN')")
	    @GetMapping("/update/{id}")
	    public String update(Model model,@PathVariable(name = "id") Long id, RedirectAttributes redirectAttributes) {
	        GiangVien giangvien= service.getGiangVienById(id);
	        List<Khoa> khoa = kService.getAll();
	        model.addAttribute("giangVien",giangvien);
	        model.addAttribute("pageName", "udGiangvien");
	        model.addAttribute("dsKhoa", khoa);
	        return "QLSV";
	    }
	    @PostMapping
	    public String themgiangVien(@ModelAttribute GiangVien giangvien,
	    						   @RequestParam("idKhoa") Long idKhoa,
	                               @RequestParam("hinhAnh") MultipartFile file,
	                               RedirectAttributes redirectAttributes) {
	        try {
	            File uploadDir = new File(UPLOAD_DIR);
	            if (!uploadDir.exists()) {
	                uploadDir.mkdirs();
	            }
	            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
	            Path filePath = Paths.get(UPLOAD_DIR + fileName);
	            file.transferTo(filePath.toFile());
	            giangvien.setHinhanh(fileName);
	            Khoa khoa = kService.getById(idKhoa);
	            giangvien.setKhoa(khoa);
	            service.create(giangvien);

	            redirectAttributes.addFlashAttribute("success", "Thêm giảng viên thành công!");
	        } catch (IOException e) {
	            redirectAttributes.addFlashAttribute("error", "Lỗi khi lưu ảnh!");
	        }

	        return "redirect:/GiangVien";
	    }
	    @GetMapping("Detail/{id}")	
		public String getMethodName(@PathVariable(name="id") long id,Model model) {
			
			GiangVien giangvien  = service.getGiangVienById(id);
			model.addAttribute("giangVien",giangvien);
			model.addAttribute("pageName", "Detailgv");
			return "QLSV";
		}
	    @PreAuthorize("hasAuthority('ADMIN')")
	    @PutMapping("/updategv")
		  public String update(@ModelAttribute GiangVien giangvien,
				   @RequestParam("idKhoa") Long id,
	              @RequestParam("hinhAnh") MultipartFile file,
	              RedirectAttributes redirectAttributes) {
	    		
				try {
					File uploadDir = new File(UPLOAD_DIR);
					if (!uploadDir.exists()) {
						uploadDir.mkdirs();
					}
					String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
					Path filePath = Paths.get(UPLOAD_DIR + fileName);
					file.transferTo(filePath.toFile());
					giangvien.setHinhanh(fileName);
					Khoa khoa =kService.getById(id);
					giangvien.setKhoa(khoa);
					service.create(giangvien);
					redirectAttributes.addFlashAttribute("success", "cập nhật giảng viên viên thành công!");
				} catch (IOException e) {
					redirectAttributes.addFlashAttribute("error", "Lỗi khi lưu ảnh!");
						}

				return "redirect:/GiangVien";
			}
	    @PreAuthorize("hasAuthority('ADMIN')")
	    @DeleteMapping("/delete/{id}")
	    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
	        try {
	            service.delete(id);
	            redirectAttributes.addFlashAttribute("success", "Xóa khoa thành công!");
	        } catch (Exception e) {
	            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa khoa: " + e.getMessage());
	        }
	        return "redirect:/GiangVien";
	    }
}
