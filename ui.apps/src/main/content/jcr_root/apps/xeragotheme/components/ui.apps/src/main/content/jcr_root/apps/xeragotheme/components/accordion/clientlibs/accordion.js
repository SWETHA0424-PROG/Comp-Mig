document.addEventListener("DOMContentLoaded", function() {
  document.querySelectorAll(".accordion-trigger").forEach(function(trigger) {
    trigger.addEventListener("click", function() {
      let item = this.parentElement;
      item.classList.toggle("active");
    });
  });
});
