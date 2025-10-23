package com.example.demo.controller.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.PhanQuyen;
import com.example.demo.entity.TaiKhoan;
import com.example.demo.servieces.PhanQuyenService;
import com.example.demo.servieces.TaiKhoanService;

@Controller
@RequestMapping("/TaiKhoan")
public class TaiKhoanWebController {

    @Autowired
    private TaiKhoanService taiKhoanService;

    @Autowired
    private PhanQuyenService phanQuyenService;

    @GetMapping
    public String showCreateForm(Model model,@RequestParam(name = "query", required = false) String query
			,@RequestParam(name="page",defaultValue = "1") int page) {
    	Pageable pageable = PageRequest.of(page -1, 10);
        model.addAttribute("dsPhanQuyen", phanQuyenService.getAllRoles());
        model.addAttribute("dstaikhoan", taiKhoanService.getAllUserss(pageable));
        model.addAttribute("pageName", "PhanQuyen");
        return "QLSV";
    }
    @GetMapping("filters/{id}")
    public String showCreateForm1(Model model,@RequestParam(name = "query", required = false) String query,
    							@PathVariable(name="id") int id
								,@RequestParam(name="page",defaultValue = "1") int page) {
    	Pageable pageable = PageRequest.of(page -1, 10);
        model.addAttribute("dsPhanQuyen", phanQuyenService.getAllRoles());
        model.addAttribute("dstaikhoan", taiKhoanService.getAllUsersss(pageable, id));
        model.addAttribute("pageName", "PhanQuyen");
        return "QLSV";
    }

    @PostMapping("/create")
    public String createTaiKhoan(@ModelAttribute("taiKhoan") TaiKhoan taiKhoan,
                                 @RequestParam("idPhanQuyen") Integer idPhanQuyen,
                                 RedirectAttributes redirectAttributes) {
    	System.out.println(idPhanQuyen+"###########################");
            PhanQuyen phanQuyen = phanQuyenService.getRoleById(idPhanQuyen);
            taiKhoan.setPhanQuyen(phanQuyen);
            BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
            taiKhoan.setMatKhau(passwordEncoder.encode(taiKhoan.getMatKhau()));

            taiKhoanService.saveUser(taiKhoan);
            redirectAttributes.addFlashAttribute("success", "Tạo tài khoản thành công!");
     
        return "redirect:/TaiKhoan";
    }
    @PutMapping("/update")
    public String updateTaiKhoan(@ModelAttribute("taiKhoan") TaiKhoan taiKhoan,
                                 @RequestParam("idPhanQuyen") Integer idPhanQuyen,
                                 RedirectAttributes redirectAttributes) {
            PhanQuyen phanQuyen = phanQuyenService.getRoleById(idPhanQuyen);
            taiKhoan.setPhanQuyen(phanQuyen);
            BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
            taiKhoan.setMatKhau(passwordEncoder.encode(taiKhoan.getMatKhau()));
            taiKhoanService.updateUser(taiKhoan);
            redirectAttributes.addFlashAttribute("success", "cập nhật tài khoản thành công!");
     
        return "redirect:/TaiKhoan";
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        try {
            taiKhoanService.deleteUser(id);
            redirectAttributes.addFlashAttribute("success", "Xóa tài khoản thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa tài khoản: " + e.getMessage());
        }
        return "redirect:/Khoa";
    }
    
    
}

