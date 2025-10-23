package com.example.demo.controller.web;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Lop;
import com.example.demo.entity.SinhVien;
import com.example.demo.servieces.LopService;
import com.example.demo.servieces.SinhVienService;


@Controller
@RequestMapping("/SinhVien")
public class SinhVienWebController {
	
	private static final String UPLOAD_DIR = "C:/imagesinhvien/";
	
	@Autowired
    private SinhVienService sinhVienService;
	
	@Autowired
	private LopService lopservieces;
	@GetMapping	
	public String showsvhtml(Model model,
							@RequestParam(name = "query", required = false) String query,
							@RequestParam(name="page",defaultValue = "1") int page){
		Pageable pageable = PageRequest.of(page -1, 10);
    	Page<SinhVien> sinhvien= sinhVienService.findAll(pageable);
		List<Lop> dsLop = lopservieces.getAll();
		model.addAttribute("dsLop", dsLop);
		model.addAttribute("danhsachsv", sinhvien);
		model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", sinhvien.getTotalPages());
		model.addAttribute("pageName", "SinhVien");
		return "QLSV";	
	}
	@GetMapping("/filters/{idLop}")
	public String showsvhtml1(Model model,
							@PathVariable(name ="idLop") long idLop,
							@RequestParam(name="page",defaultValue = "1") int page){
		Pageable pageable = PageRequest.of(page -1, 10);
    	Page<SinhVien> sinhvien= sinhVienService.findAllbyidlop(pageable, idLop);
		List<Lop> dsLop = lopservieces.getAll();
		model.addAttribute("dsLop", dsLop);
		model.addAttribute("danhsachsv", sinhvien);
		model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", sinhvien.getTotalPages());
		model.addAttribute("pageName", "SinhVien");
		return "QLSV";	
	}
	@GetMapping("/image/{filename}")
    public ResponseEntity<Resource> getImage(@PathVariable("filename") String filename) {
        try {
            Path filePath = Paths.get(UPLOAD_DIR).resolve(filename).normalize();
            System.out.println(filePath.toString());
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
	
	@PostMapping
    public String themSinhVien(@ModelAttribute SinhVien sinhVien,
    						   @RequestParam("idLop") Long id,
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
            sinhVien.setHinhanh(fileName);
            Lop lop = lopservieces.getById(id);
            sinhVien.setLop(lop);
            sinhVienService.create(sinhVien);
            lop.setSiSo(lop.getSiSo()+1);
            lopservieces.create(lop);

            redirectAttributes.addFlashAttribute("success", "Thêm sinh viên thành công!");
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi lưu ảnh!");
        }

        return "redirect:/SinhVien";
    }
	@PreAuthorize("hasAuthority('ADMIN')")
	@DeleteMapping("delete/{id}")	
	public String deleteMethodName(@PathVariable(name="id") long id,Model model) {
		
		SinhVien sinhvien= sinhVienService.getById(id);
		sinhVienService.delete(id);
		Lop lop = lopservieces.getById(sinhvien.getLop().getIdLop());
		lop.setSiSo(lop.getSiSo()-1);
		
		return "redirect:/SinhVien";
	}
	@GetMapping("Detail/{id}")	
	public String getMethodName(@PathVariable(name="id") long id,Model model) {
		
		SinhVien sinhvien= sinhVienService.getById(id);
		model.addAttribute("sinhVien", sinhvien);
		model.addAttribute("pageName", "Details");
		return "QLSV";
	}
	@PreAuthorize("hasAuthority('ADMIN')")
	@GetMapping("/update/{id}")
	public String showupdate(Model model,
			@PathVariable(name="id") long id){
		List<Lop> dsLop = lopservieces.getAll();
		model.addAttribute("dsLop", dsLop);
		model.addAttribute("pageName", "svUpdate");
		SinhVien sinhvienn= sinhVienService.getById(id);
		model.addAttribute("sinhVien", sinhvienn);
		return "QLSV";
	}
	@PreAuthorize("hasAuthority('ADMIN')")
	@PutMapping("/updatesv")
	  public String update(@ModelAttribute SinhVien sinhVien,
			   @RequestParam("idLop") Long id,
              @RequestParam("hinhAnh") MultipartFile file,
              RedirectAttributes redirectAttributes) {
				sinhVienService.getById(sinhVien.getIdSinhVien());
			try {
				File uploadDir = new File(UPLOAD_DIR);
				if (!uploadDir.exists()) {
					uploadDir.mkdirs();
				}
				String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
				Path filePath = Paths.get(UPLOAD_DIR + fileName);
				file.transferTo(filePath.toFile());
				sinhVien.setHinhanh(fileName);
				Lop lop = lopservieces.getById(id);
				sinhVien.setLop(lop);
				sinhVienService.create(sinhVien);
				
				redirectAttributes.addFlashAttribute("success", "cập nhật sinh viên thành công!");
			} catch (IOException e) {
				redirectAttributes.addFlashAttribute("error", "Lỗi khi lưu ảnh!");
					}

			return "redirect:/SinhVien";
		}
		@GetMapping("/search")
		public String getMethodName(Model model,
							@RequestParam(name = "query", required = false) String query,
							@RequestParam(name="page",defaultValue = "1") int page){
		Pageable pageable = PageRequest.of(page -1, 10);
    	Page<SinhVien> sinhvien= sinhVienService.search(query, pageable);
		List<Lop> dsLop = lopservieces.getAll();
		model.addAttribute("dsLop", dsLop);
		model.addAttribute("danhsachsv", sinhvien);
		model.addAttribute("query", query);
		model.addAttribute("pageName", "SinhVien");
		model.addAttribute("currentPage", page);
    	model.addAttribute("TotalPage", sinhvien.getTotalPages());
		return "QLSV";	
	}
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
