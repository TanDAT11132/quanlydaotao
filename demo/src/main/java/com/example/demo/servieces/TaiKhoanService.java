package com.example.demo.servieces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entity.TaiKhoan;
import com.example.demo.repository.TaiKhoanRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TaiKhoanService implements UserDetailsService {

    @Autowired
    private TaiKhoanRepository taiKhoanRepository;

    public List<TaiKhoan> getAllUsers() {
        return taiKhoanRepository.findAll();
    }
    public Page<TaiKhoan> getAllUserss(Pageable paggeable) {
        return taiKhoanRepository.findAll(paggeable);
    }
    public Page<TaiKhoan> getAllUsersss(Pageable paggeable, int id) {
        return taiKhoanRepository.findByPhanQuyen_id(paggeable, id);
    }
    @Override
    public UserDetails loadUserByUsername(String UserName) throws UsernameNotFoundException{
    	TaiKhoan taikhoan = taiKhoanRepository.findByTenDangNhap(UserName)
    			.orElseThrow(()->new UsernameNotFoundException("Không tìm thấy tài khoản: " + UserName));
        return User.builder()
        		.username(taikhoan.getTenDangNhap())
        		.password(taikhoan.getMatKhau())
        		.authorities(taikhoan.getPhanQuyen().getTenQuyen())
        		.build();
        		
        	
    }
    public Optional<TaiKhoan> getUserById(Integer id) {
        return taiKhoanRepository.findById(id);
    }
    
    public Optional<TaiKhoan> getUserByUsername(String username) {
        return taiKhoanRepository.findByTenDangNhap(username);
    }

    public TaiKhoan saveUser(TaiKhoan taiKhoan) {
    	try {
            return taiKhoanRepository.save(taiKhoan);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Tên đăng nhập đã tồn tại trong hệ thống!");
        }
    }
    public TaiKhoan updateUser(TaiKhoan taiKhoan) {
    	
    		if(taiKhoanRepository.existsById(taiKhoan.getId()))
    		{
    			throw new RuntimeException("Không tìm thấy tài khoản để cập nhật với ID: " + taiKhoan.getId());
    		}
    		try {
            return taiKhoanRepository.save(taiKhoan);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Tên đăng nhập đã tồn tại trong hệ thống!");
        }
    }

    public void deleteUser(Integer id) {
        taiKhoanRepository.deleteById(id);
    }
}
