
function openForm() {
	document.getElementById("createForm").style.display = "block";
	closeFormud();
	setTimeout(function() {
	       $('.js-select2').select2();
	   }, 0);
}
function openFormud(button,idcn,idmonhoc){
	scrollToTop();
	closeForm();
	document.getElementById("updateForm").style.display = "block";
	setTimeout(function() {
		       $('.js-select2').select2();
		   }, 0);
	let row = button.closest("tr");
	let id = document.getElementById("ipidkhoa");
	let idchuyennganh = document.getElementById("ipchuyennganh");
	let hocky = document.getElementById("iPTEN");
	id.value =idmonhoc;
	idchuyennganh.value=idcn;
	hocky.value = row.cells[2].innerText.trim();
	let name = 'selectmon'
	setSelectedValue(idmonhoc,name);
	let name1 = 'selectcn'
	setSelectedValue(idcn,name1);
}
document.addEventListener("DOMContentLoaded", function() {
	
        $('#khoaSelect').on('select2:select', function() {
			
            let idKhoa = this.value; 
			
            if (idKhoa) { 
               window.location.href = `/ChuongTrinh/filters/${idKhoa}`;
            }
        });
    });
function setSelectedValue(valueFromTable,name) {

  const selectElement = document.getElementById(name);
  for (let i = 0; i < selectElement.options.length; i++) {
    if (selectElement.options[i].value === String(valueFromTable)) {
      selectElement.selectedIndex = i; 
      break;
    }
  }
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
