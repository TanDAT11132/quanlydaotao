
function openForm() {
	document.getElementById("createForm").style.display = "block";
	closeFormud();
	setTimeout(function() {
	       $('.js-select2').select2();
	   }, 0);
}
function setSelectedValue(valueFromTable,id) {
  const selectElement = document.getElementById(id);
  for (let i = 0; i < selectElement.options.length; i++) {
    if (selectElement.options[i].value === valueFromTable) {
      selectElement.selectedIndex = i; 
      break;
    }
	if (selectElement.options[i].text.trim() === valueFromTable.trim()) {
	      selectElement.selectedIndex = i;  
	      break;
	    }
  }
}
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
function oprnFormud(){
	scrollToTop();
	closeForm();
	document.getElementById("updateForm").style.display = "block";
	setTimeout(function() {
		       $('.js-select2').select2();
		   }, 0);
	
	
	
}
function scrollToTop() {
    window.scrollTo({
        top: 0,
        left: 0,
        behavior: "smooth" // Cuộn mượt
    });
}
function Formsubmib(){
	
	document.getElementById("khoaForm").submit();
	
}
function FormsubmibUD(){
	
	document.getElementById("khoaFormud").submit();
	
}

function closeAlert(){
	document.getElementById("notialert").style.display="none";
	
}
function closeForm() {
	setTimeout(function () {
			        document.getElementById("createForm").style.display = "none";
			    },0);
	
	
}
document.addEventListener("DOMContentLoaded", function() {
	
        $('#khoaSelect').on('select2:select', function() {
			
            let idKhoa = this.value; 
			
            if (idKhoa) { 
               window.location.href = `/SinhVien/filters/${idKhoa}`;
            }
        });
    });

function closeFormud() {
	setTimeout(function () {
		        document.getElementById("updateForm").style.display = "none";
		    },0);
}
document.addEventListener('DOMContentLoaded', function() {
        document.getElementById('searchForm').addEventListener('submit', function(event) {
            var input = document.getElementById('searchinput');
            input.value = input.value.trim(); 
        });
    });
