// login and register pages

const loginForm = $("#loginForm");
const registerForm = $("#registerForm");

if (loginForm) {
  loginForm.addEventListener("submit", async function (e) {
    e.preventDefault();
    const button = $("#submitBtn");
    button.disabled = true;
    try {
      const result = await api("/auth/login", {
        method: "POST",
        body: { email: $("#email").value.trim(), password: $("#password").value },
      });
      if (result.message !== "Login Successful") {
        toast(result.message, true);
        return;
      }
      if (result.role === "ADMIN") {
        location.href = "/admin.html";
      } else {
        location.href = "/student.html";
      }
    } catch (err) {
      toast(err.message, true);
    } finally {
      button.disabled = false;
    }
  });
}

if (registerForm) {
  registerForm.addEventListener("submit", async function (e) {
    e.preventDefault();
    const button = $("#submitBtn");
    button.disabled = true;
    try {
      await api("/users/register", {
        method: "POST",
        body: {
          name: $("#name").value.trim(),
          rollNo: $("#rollNo").value.trim(),
          school: $("#school").value.trim(),
          email: $("#email").value.trim(),
          password: $("#password").value,
        },
      });
      toast("Registration successful! Redirecting to login...");
      setTimeout(function () {
        location.href = "/login.html";
      }, 900);
    } catch (err) {
      toast(err.message, true);
    } finally {
      button.disabled = false;
    }
  });
}
