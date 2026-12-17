// student page - shows the activities assigned to the logged in student

let me;
let activities = {};     // all activities, by id
let assignments = [];    // activities assigned to me
let submissions = [];    // my submissions
let currentTab = "activities";
let sortBy = "latest";

// label, field name, show on the same line?
const FIELDS = [
  ["Introduction", "introduction", true],
  ["Goals", "goals", false],
  ["Materials", "materials", false],
  ["Instructions", "instructions", false],
  ["Observation", "observations", false],
  ["Tips", "tips", false],
  ["Extensions", "extensions", false],
  ["Resources", "resources", false],
  ["Comments", "comments", false],
];

const EMPTY_TABS = {
  competitions: "Student Competitions",
  courses: "Student Courses",
  sessions: "Student Sessions",
};

async function startPage() {
  me = await requireUser("STUDENT");

  $("#school").innerHTML = "<option>" + esc(me.school) + "</option>";
  $("#student").innerHTML = "<option>" + esc(me.name) + "</option>";
  $("#drawerUser").textContent = me.name;

  // side menu
  const drawer = $("#drawer");
  const scrim = $("#scrim");
  function setMenu(open) {
    drawer.classList.toggle("open", open);
    scrim.classList.toggle("show", open);
  }
  $("#menuBtn").onclick = function () {
    setMenu(!drawer.classList.contains("open"));
  };
  scrim.onclick = function () {
    setMenu(false);
  };
  $("#logoutBtn").onclick = logout;

  // tabs
  $("#tabs").addEventListener("click", function (e) {
    const button = e.target.closest(".snap-tab");
    if (!button) return;
    currentTab = button.dataset.tab;
    const all = document.querySelectorAll(".snap-tab");
    for (let i = 0; i < all.length; i++) {
      all[i].classList.toggle("active", all[i] === button);
    }
    render();
  });

  await loadData();
}

async function loadData() {
  try {
    const results = await Promise.all([
      api("/activities"),
      api("/assigned-activities/student/" + me.id),
      api("/submissions/student/" + me.id),
    ]);
    const allActivities = results[0] || [];
    activities = {};
    for (let i = 0; i < allActivities.length; i++) {
      activities[allActivities[i].id] = allActivities[i];
    }
    assignments = results[1] || [];
    submissions = results[2] || [];
  } catch (err) {
    toast(err.message, true);
  }
  render();
}

function render() {
  if (currentTab === "activities") {
    renderActivities();
  } else if (currentTab === "pathway") {
    renderPathway();
  } else {
    $("#panel").innerHTML = '<p class="muted" style="margin-top:1.6rem">No ' +
      esc(EMPTY_TABS[currentTab].toLowerCase()) + " to show yet.</p>";
  }
}

function submissionsFor(assignmentId) {
  return submissions.filter(function (s) {
    return s.assignmentId === assignmentId;
  });
}

function taId(id) {
  return "TA" + String(id).padStart(6, "0");
}

function compareByDate(a, b) {
  const byDate = (a.assignedDate || "").localeCompare(b.assignedDate || "");
  if (byDate !== 0) return byDate;
  return a.id - b.id;
}

function sortedAssignments() {
  const list = assignments.slice();
  if (sortBy === "oldest") {
    list.sort(compareByDate);
  } else if (sortBy === "title") {
    list.sort(function (a, b) {
      return (a.activityTitle || "").localeCompare(b.activityTitle || "");
    });
  } else {
    // latest first
    list.sort(function (a, b) {
      return compareByDate(b, a);
    });
  }
  return list;
}

function fieldHtml(label, value, sameLine) {
  const text = (value || "").trim();
  if (sameLine) {
    return '<p class="ta-field"><b>' + label + ":</b> " + esc(text) + "</p>";
  }
  return '<p class="ta-field"><b>' + label + ':</b><span class="val">' + esc(text) + "</span></p>";
}

function activityCard(a) {
  const act = activities[a.activityId] || {};
  const mySubmissions = submissionsFor(a.id);

  // latest reviewed submission (for marks + feedback)
  let reviewed = null;
  for (let i = 0; i < mySubmissions.length; i++) {
    if (mySubmissions[i].status === "REVIEWED") reviewed = mySubmissions[i];
  }

  let html = '<article class="ta-card">';
  html += "<h2>" + esc(a.activityTitle) + "</h2>";
  html += '<p class="ta-field"><b>TA ID:</b> ' + taId(a.activityId) + "</p>";

  for (let i = 0; i < FIELDS.length; i++) {
    html += fieldHtml(FIELDS[i][0], act[FIELDS[i][1]], FIELDS[i][2]);
  }

  html += '<p class="ta-field"><b>Assigned On:</b> ' + fmtDate(a.assignedDate) + "</p>";
  html += '<p class="ta-field"><b>Status:</b> <span class="st ' + esc(a.status) + '">' + esc(a.status) + "</span></p>";

  for (let i = 0; i < mySubmissions.length; i++) {
    const s = mySubmissions[i];
    html += '<p class="ta-field"><b>Submitted:</b> ' + fileLink(s) + " (" + fmtDateTime(s.submittedAt) + ")";
    if (s.remarks) html += " &ndash; " + esc(s.remarks);
    html += "</p>";
  }

  if (reviewed) {
    html += '<p class="ta-field"><b>Marks:</b> ' + esc(reviewed.marks) + "</p>";
    html += fieldHtml("Feedback", reviewed.feedback, false);
  }

  if (a.status !== "COMPLETED") {
    html += '<div class="ta-actions"><button class="snap-btn dark" onclick="submitDialog(' + a.id +
      ')"><i class="fa-solid fa-upload"></i> Submit my work</button></div>';
  }

  html += "</article>";
  return html;
}

function sortOption(value, text) {
  const selected = sortBy === value ? "selected" : "";
  return '<option value="' + value + '" ' + selected + ">" + text + "</option>";
}

function renderActivities() {
  let html = '<div class="sort">Sort by: <select id="sortBy">' +
    sortOption("latest", "Date - Latest") +
    sortOption("oldest", "Date - Oldest") +
    sortOption("title", "Title - A to Z") +
    "</select></div>";

  if (assignments.length === 0) {
    html += '<p class="muted">No tinkering activities have been assigned to you yet.</p>';
  } else {
    const list = sortedAssignments();
    for (let i = 0; i < list.length; i++) {
      html += activityCard(list[i]);
    }
  }

  $("#panel").innerHTML = html;
  $("#sortBy").onchange = function (e) {
    sortBy = e.target.value;
    renderActivities();
  };
}

function renderPathway() {
  if (assignments.length === 0) {
    $("#panel").innerHTML = '<p class="muted" style="margin-top:1.6rem">Your learning pathway will appear here once activities are assigned.</p>';
    return;
  }

  const list = assignments.slice().sort(compareByDate);
  let done = 0;
  for (let i = 0; i < list.length; i++) {
    if (list[i].status === "COMPLETED") done++;
  }
  const percent = Math.round((done / list.length) * 100);

  let html = '<p class="muted" style="margin-top:1.6rem"><b>' + done + " of " + list.length +
    " completed (" + percent + '%)</b></p><div class="bar" style="margin-left:.9rem"><div style="width:' + percent + '%"></div></div>';

  for (let i = 0; i < list.length; i++) {
    const a = list[i];
    html += '<article class="ta-card"><h2>Step ' + (i + 1) + ": " + esc(a.activityTitle) + "</h2>" +
      '<p class="ta-field"><b>Assigned On:</b> ' + fmtDate(a.assignedDate) + "</p>" +
      '<p class="ta-field"><b>Status:</b> <span class="st ' + esc(a.status) + '">' + esc(a.status) + "</span></p></article>";
  }
  $("#panel").innerHTML = html;
}

const MAX_FILE_MB = 20;

function submitDialog(assignmentId) {
  const a = assignments.find(function (x) {
    return x.id === assignmentId;
  });
  const dlg = openDialog("Submit: " + esc(a.activityTitle),
    '<form id="subForm">' +
    '<label class="up-label" for="remarks">Comments:</label>' +
    '<textarea class="up-text" id="remarks"></textarea>' +
    '<div class="up-row"><span class="up-label">Upload File:</span>' +
    '<button type="button" class="up-btn" id="pickFile" title="Choose a file from your computer"><i class="fa-solid fa-upload"></i></button>' +
    '<input type="file" id="fileInput" hidden><span class="up-file" id="chosenFile"></span></div>' +
    '<div class="btn-row"><button type="submit" class="btn-update" id="updateBtn">Update</button>' +
    '<button type="reset" class="btn-reset">Reset</button></div></form>');

  const form = $("#subForm", dlg);
  const fileInput = $("#fileInput", dlg);
  const chosen = $("#chosenFile", dlg);

  $("#pickFile", dlg).onclick = function () {
    fileInput.click();
  };

  fileInput.onchange = function () {
    const file = fileInput.files[0];
    if (!file) {
      chosen.textContent = "";
      return;
    }
    if (file.size > MAX_FILE_MB * 1024 * 1024) {
      toast("That file is too big (limit is " + MAX_FILE_MB + " MB)", true);
      fileInput.value = "";
      chosen.textContent = "";
      return;
    }
    chosen.textContent = file.name + " (" + Math.max(1, Math.round(file.size / 1024)) + " KB)";
  };

  // Reset clears the comments and the chosen file
  form.onreset = function () {
    chosen.textContent = "";
  };

  form.onsubmit = async function (e) {
    e.preventDefault();
    if (fileInput.files.length === 0) {
      toast("Please choose a file to upload", true);
      return;
    }
    const data = new FormData();
    data.append("assignmentId", assignmentId);
    data.append("remarks", $("#remarks", dlg).value.trim());
    data.append("file", fileInput.files[0]);

    const button = $("#updateBtn", dlg);
    button.disabled = true;
    button.textContent = "Uploading...";
    try {
      await api("/submissions/upload", { method: "POST", formData: data });
      dlg.close();
      toast("Submission sent!");
      await loadData();
    } catch (err) {
      toast(err.message, true);
      button.disabled = false;
      button.textContent = "Update";
    }
  };
}

startPage();
