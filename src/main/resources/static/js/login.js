//window.onload=function(){
const form=document.querySelector("form")
//if(!form){
//       console.error("Form not Found");
//       return;
//}
form.addEventListener("submit", async function (event) {
  event.preventDefault();
  try {
    const email = document.querySelector("input[name='email']").value;
    const password = document.querySelector("input[name='password']").value;
    const response = await fetch("http://localhost:8080/login", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({email, password})
    });

    if (!response.ok) {
      throw new Error("Login failed");
    }

    const data = await response.json();
    console.log("Login response:", data);
    localStorage.setItem("token", data.jwtToken);
    localStorage.setItem("roles", JSON.stringify(data.rolesVO));
    localStorage.setItem("userId", data.userId);
   window.location.href = "/ui/view/user-role-selection";
  } catch (error) {
    alert("Invalid login. Please try again.");
    console.error(error);
  }
});

document.querySelector("eyeIcon").addEventListener('click', togglePassword);

function togglePassword() {
    const passwordInput = document.getElementById("password");
    const eyeInput=document.getElementById("eyeIcon");
    if(passwordInput.type==="password"){
    passwordInput.type = "text";
    eyeInput.classList.remove("fa-eye");
    eyeInput.classList.add("fa-eye-slash");
    }

    else{
        passwordInput.type="password";
        eyeInput.classList.remove("fa-eye-slash");
        eyeInput.classList.add("fa-eye");
    }

}




///};