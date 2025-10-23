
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
function oprnFormud(button){
	
	scrollToTop();
	closeForm();
	document.getElementById("updateForm").style.display = "block";
	setTimeout(function() {
		       $('.js-select2').select2();
		   }, 0);
	let row = button.closest("tr");
	let idlop= document.getElementById("ipLop");
	let tenkhoa= document.getElementById("iptenkhoa");
	let tenlop=document.getElementById("iPTEN");
	let tennganh= row.cells[2].innerText.trim();
	idlop.value= row.cells[0].innerText.trim();
	tenkhoa.value= row.cells[3].innerText.trim();
	tenlop.value= row.cells[1].innerText.trim();
	setSelectedValue(tennganh,"selected");	
	
	
}
document.addEventListener("DOMContentLoaded", function() {
	
        $('#khoaSelect').on('select2:select', function() {
			
            let idKhoa = this.value; 
			
            if (idKhoa) { 
               window.location.href = `/Lop/filters/${idKhoa}`;
            }
        });
    });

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
