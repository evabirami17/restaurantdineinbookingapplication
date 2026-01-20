/* =====================================
  GLOBAL UTILITIES
  ===================================== */
function showAlert(message) {
   alert(message);
}
/* =====================================
  BOOKING PAGE LOGIC
  ===================================== */
/*
 This function is called before submitting
 the booking form to ensure confirmation
*/
function confirmBooking() {
   const confirmation = prompt("Type CONFIRM to confirm your booking");
   if (confirmation === null) {
       return false;
   }
   if (confirmation.trim().toUpperCase() !== "CONFIRM") {
       alert("Booking not confirmed. Please type CONFIRM.");
       return false;
   }
   alert("Your booking for this date is confirmed. Thank you!");
   return true;
}
/* =====================================
  REVIEW PAGE LOGIC
  ===================================== */
function validateReviewForm() {
   const rating = document.getElementById("rating").value;
   const comment = document.getElementById("comment").value;
   if (rating < 1 || rating > 5) {
       alert("Rating must be between 1 and 5");
       return false;
   }
   if (comment.trim().length < 5) {
       alert("Please enter a meaningful review");
       return false;
   }
   return true;
}
/* =====================================
  LOGOUT CONFIRMATION
  ===================================== */
function confirmLogout() {
   return confirm("Are you sure you want to logout?");
}
/* =====================================
  PASSWORD RESET VALIDATION
  ===================================== */
function validateResetPassword() {
   const password = document.getElementById("newPassword").value;
   if (password.length < 6) {
       alert("Password must be at least 6 characters long");
       return false;
   }
   return true;
}