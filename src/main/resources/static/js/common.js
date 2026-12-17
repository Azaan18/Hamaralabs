// helper functions that every page uses

function $(selector, parent) {
  return (parent || document).querySelector(selector);
}

// makes user text safe to put inside html
function esc(text) {
  if (text === null || text === undefined) return "";
  return String(text)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&#39;");
}

// calls the backend and returns the json, throws an Error with the message if it fails
async function api(path, options) {
  options = options || {};
  const settings = { method: options.method || "GET", credentials: "same-origin", headers: {} };
  if (options.formData) {
    // the browser sets the multipart content-type itself
    settings.body = options.formData;
  } else if (options.body !== undefined) {
    settings.headers["Content-Type"] = "application/json";
    settings.body = JSON.stringify(options.body);
  }

  let res;
  try {
    res = await fetch(path, settings);
  } catch (e) {
    throw new Error("Unable to connect to the server.");
  }

  const text = await res.text();
  let data = null;
  try {
    data = text ? JSON.parse(text) : null;
  } catch (e) {
    data = text;
  }

  // not logged in (or session expired) -> back to login
  if (res.status === 401 && !/login|register/.test(location.pathname)) {
    location.replace("/login.html");
    return new Promise(function () {});
  }

  if (!res.ok) {
    let message = "Request failed (" + res.status + ")";
    if (data && data.message) {
      message = data.message;
    } else if (typeof data === "string" && data) {
      message = data;
    }
    const err = new Error(message);
    err.status = res.status;
    throw err;
  }
  return data;
}

function toast(message, isError) {
  let box = $("#toast");
  if (!box) {
    box = document.createElement("div");
    box.id = "toast";
    document.body.appendChild(box);
  }
  box.textContent = message;
  box.className = isError ? "show err" : "show";
  clearTimeout(toast.timer);
  toast.timer = setTimeout(function () {
    box.className = "";
  }, 3200);
}

// makes sure someone is logged in, and that they have the right role
async function requireUser(role) {
  try {
    const me = await api("/users/me");
    if (role && me.role !== role) {
      if (me.role === "ADMIN") {
        location.replace("/admin.html");
      } else {
        location.replace("/student.html");
      }
      return new Promise(function () {});
    }
    return me;
  } catch (e) {
    location.replace("/login.html");
    return new Promise(function () {});
  }
}

async function logout() {
  try {
    await api("/auth/logout", { method: "POST" });
  } catch (e) {
    // doesn't matter, we go to login anyway
  }
  location.replace("/login.html");
}

function fmtDate(d) {
  if (!d) return "-";
  if (d.length === 10) d = d + "T00:00";
  return new Date(d).toLocaleDateString(undefined, { day: "numeric", month: "short", year: "numeric" });
}

function fmtDateTime(d) {
  if (!d) return "-";
  return new Date(d).toLocaleString(undefined, {
    day: "numeric", month: "short", year: "numeric", hour: "2-digit", minute: "2-digit",
  });
}

function badge(status) {
  return '<span class="badge ' + esc(status) + '">' + esc(status) + "</span>";
}

function today() {
  return new Date().toISOString().slice(0, 10);
}

const ACTIVITY_SECTIONS = [
  "introduction", "goals", "materials", "instructions", "observations",
  "tips", "extensions", "resources", "comments",
];

// file name as a download link (if a file was uploaded), otherwise just the name
function fileLink(submission) {
  if (submission.filePath) {
    return '<a href="/submissions/' + submission.id + '/file">' + esc(submission.fileName) + "</a>";
  }
  return esc(submission.fileName);
}

function topbarHtml(me) {
  return '<div class="brand"><i class="fa-solid fa-flask-vial"></i> Digital ATL</div>' +
    '<div class="userbox"><span><b>' + esc(me.name) + "</b> &middot; " + esc(me.role) + "</span>" +
    '<button class="btn ghost" id="logoutBtn"><i class="fa-solid fa-right-from-bracket"></i> Logout</button></div>';
}

// puts content in the popup (<dialog id="dlg">) and opens it
function openDialog(title, html) {
  const dlg = $("#dlg");
  dlg.innerHTML = '<div class="dlg-head"><h2>' + title + '</h2><button class="close" aria-label="Close">&times;</button></div>' + html;
  $(".close", dlg).onclick = function () {
    dlg.close();
  };
  dlg.showModal();
  return dlg;
}
