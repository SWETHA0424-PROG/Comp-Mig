document.addEventListener("DOMContentLoaded",function(){
  document.querySelectorAll("[data-dialog-content]").forEach(function(content){
    var id=content.getAttribute("data-dialog-content");
    var overlay=document.querySelector("[data-dialog-overlay='"+id+"']");
    var cancel=content.querySelector("[data-dialog-cancel]");
    var openOnLoad=content.classList.contains("open-init");

    function openDialog(){overlay.hidden=false;content.hidden=false;overlay.classList.add("is-open");}
    function closeDialog(){overlay.hidden=true;content.hidden=true;overlay.classList.remove("is-open");}

    if(openOnLoad){openDialog();}
    if(cancel){cancel.addEventListener("click",closeDialog);}
    if(overlay){overlay.addEventListener("click",closeDialog);}
  });
});