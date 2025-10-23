function themanh(){
	document.getElementById("previewImage").click();
	document.getElementById('hinhAnhInput').addEventListener('change', function(event) {
	        var file = event.target.files[0]; // Lấy file đã chọn
	        if (file) {
	            var reader = new FileReader(); // Đọc file ảnh
	            reader.onload = function(e) {
	                document.getElementById('previewImage').src = e.target.result; // Hiển thị ảnh
	            }
	            reader.readAsDataURL(file); // Đọc file dưới dạng URL
	        }
	    });
}
document.getElementById("btnClose").addEventListener("click", function(event) {
    event.preventDefault(); 
    window.location.href = "/GiangVien"; 
});

