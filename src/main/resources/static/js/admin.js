// admin page - activities, assigning, reviewing submissions, students

let me;
let users = [];
let activities = [];
let assignments = [];
let submissions = [];
let currentTab = "activities";
let editingId = null;      // id of the activity being edited (null = adding a new one)
let submissionFilter = "ALL";

async function startPage() {
  me = await requireUser("ADMIN");
  $("#topbar").innerHTML = topbarHtml(me);
  $("#logoutBtn").onclick = logout;

  $("#tabs").addEventListener("click", function (e) {
    const button = e.target.closest(".tab");
    if (!button) return;
    currentTab = button.dataset.tab;
    const all = document.querySelectorAll(".tab");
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
      api("/users"),
      api("/activities"),
      api("/assigned-activities"),
      api("/submissions"),
    ]);
    users = results[0] || [];
    activities = results[1] || [];
    assignments = results[2] || [];
    submissions = results[3] || [];
  } catch (err) {
    toast(err.message, true);
  }
  render();
}

function getStudents() {
  return users.filter(function (u) {
    return u.role === "STUDENT";
  });
}

function findById(list, id) {
  for (let i = 0; i < list.length; i++) {
    if (list[i].id === id) return list[i];
  }
  return null;
}

function statBox(label, number) {
  return '<div class="stat"><div class="n">' + number + '</div><div class="l">' + label + "</div></div>";
}

function render() {
  let toReview = 0;
  for (let i = 0; i < submissions.length; i++) {
    if (submissions[i].status === "SUBMITTED") toReview++;
  }
  $("#stats").innerHTML = statBox("Students", getStudents().length) +
    statBox("Activities", activities.length) +
    statBox("Assignments", assignments.length) +
    statBox("To review", toReview);

  if (currentTab === "activities") renderActivities();
  else if (currentTab === "assign") renderAssign();
  else if (currentTab === "submissions") renderSubmissions();
  else renderStudents();
}

/* ---------- activities ---------- */

// one input or textarea for the activity form
function formField(current, key, label, isTextarea, required) {
  const star = required ? " *" : "";
  const req = required ? "required" : "";
  let input;
  if (isTextarea) {
    input = '<textarea id="f_' + key + '" ' + req + ">" + esc(current[key]) + "</textarea>";
  } else {
    input = '<input id="f_' + key + '" ' + req + ' value="' + esc(current[key]) + '">';
  }
  return '<div class="field"><label>' + label + star + "</label>" + input + "</div>";
}

function renderActivities() {
  const current = editingId ? (findById(activities, editingId) || {}) : {};

  let form = '<form class="card" id="actForm"><h3>' + (editingId ? "Edit activity" : "New activity") + "</h3><br>";
  form += formField(current, "title", "Title", false, true);
  form += formField(current, "introduction", "Introduction", true, true);
  form += formField(current, "goals", "Goals", true, true);
  form += formField(current, "materials", "Materials", true, false);
  form += formField(current, "instructions", "Instructions", true, false);
  form += formField(current, "observations", "Observations", true, false);
  form += formField(current, "tips", "Tips", true, false);
  form += formField(current, "extensions", "Extensions", true, false);
  form += formField(current, "resources", "Resources", true, false);
  form += formField(current, "comments", "Comments", true, false);
  form += '<button class="btn" type="submit">' + (editingId ? "Update" : "Save activity") + "</button>";
  if (editingId) {
    form += ' <button class="btn ghost" type="button" id="cancelEdit">Cancel</button>';
  }
  form += "</form>";

  let list = "";
  if (activities.length === 0) {
    list = '<div class="empty"><i class="fa-solid fa-flask-vial"></i><h3>No activities yet</h3><p>Create your first tinkering activity.</p></div>';
  }
  for (let i = 0; i < activities.length; i++) {
    const a = activities[i];
    list += '<div class="card" style="margin-bottom:14px"><h3>' + esc(a.title) + "</h3>" +
      '<div class="meta">By ' + esc(a.createdByName) + " &middot; " + fmtDateTime(a.assignedOn) + "</div>" +
      '<p class="pre">' + esc((a.introduction || "").slice(0, 200)) + "</p>" +
      '<div class="actions">' +
      '<button class="btn ghost" onclick="viewActivity(' + a.id + ')">View</button>' +
      '<button class="btn ghost" onclick="editActivity(' + a.id + ')">Edit</button>' +
      '<button class="btn danger" onclick="deleteActivity(' + a.id + ')">Delete</button>' +
      "</div></div>";
  }

  $("#panel").innerHTML = '<div class="two-col">' + form + "<div>" + list + "</div></div>";

  $("#actForm").onsubmit = async function (e) {
    e.preventDefault();
    const body = { createdById: me.id, title: $("#f_title").value.trim() };
    for (let i = 0; i < ACTIVITY_SECTIONS.length; i++) {
      const key = ACTIVITY_SECTIONS[i];
      body[key] = $("#f_" + key).value.trim();
    }
    try {
      if (editingId) {
        await api("/activities/" + editingId, { method: "PUT", body: body });
        toast("Activity updated");
      } else {
        await api("/activities", { method: "POST", body: body });
        toast("Activity created");
      }
      editingId = null;
      await loadData();
    } catch (err) {
      toast(err.message, true);
    }
  };

  const cancel = $("#cancelEdit");
  if (cancel) {
    cancel.onclick = function () {
      editingId = null;
      renderActivities();
    };
  }
}

function editActivity(id) {
  editingId = id;
  renderActivities();
  window.scrollTo({ top: 0, behavior: "smooth" });
}

async function deleteActivity(id) {
  if (!confirm("Delete this activity?")) return;
  try {
    await api("/activities/" + id, { method: "DELETE" });
    toast("Activity deleted");
    await loadData();
  } catch (err) {
    toast(err.message, true);
  }
}

function viewActivity(id) {
  const act = findById(activities, id);
  let html = "";
  for (let i = 0; i < ACTIVITY_SECTIONS.length; i++) {
    const key = ACTIVITY_SECTIONS[i];
    if (act[key] && act[key].trim()) {
      html += '<div class="section-h">' + key + '</div><p class="pre">' + esc(act[key]) + "</p>";
    }
  }
  openDialog(esc(act.title), html);
}

/* ---------- assign ---------- */

function renderAssign() {
  const students = getStudents();

  let activityOptions = '<option value="">-- Select activity --</option>';
  for (let i = 0; i < activities.length; i++) {
    activityOptions += '<option value="' + activities[i].id + '">' + esc(activities[i].title) + "</option>";
  }

  let studentChecks = "";
  for (let i = 0; i < students.length; i++) {
    studentChecks += '<label><input type="checkbox" name="stu" value="' + students[i].id + '"> ' +
      esc(students[i].name) + " (" + esc(students[i].rollNo) + ")</label>";
  }
  if (students.length === 0) studentChecks = "<em>No students registered yet</em>";

  let rows = "";
  for (let i = 0; i < assignments.length; i++) {
    const a = assignments[i];
    rows += "<tr><td>" + esc(a.activityTitle) + "</td><td>" + esc(a.studentName) + "</td><td>" +
      fmtDate(a.assignedDate) + "</td><td>" + badge(a.status) + "</td>" +
      '<td><button class="btn danger" onclick="deleteAssignment(' + a.id + ')">Delete</button></td></tr>';
  }
  if (assignments.length === 0) {
    rows = '<tr><td colspan="5" style="text-align:center;color:var(--muted)">No assignments yet</td></tr>';
  }

  $("#panel").innerHTML = '<div class="two-col">' +
    '<form class="card" id="assignForm"><h3>Assign an activity</h3><br>' +
    '<div class="field"><label>Activity *</label><select id="a_activity" required>' + activityOptions + "</select></div>" +
    '<div class="field"><label>Students *</label><div class="checks">' + studentChecks + "</div></div>" +
    '<div class="field"><label>Assigned date *</label><input type="date" id="a_date" value="' + today() + '" required></div>' +
    '<button class="btn" type="submit">Assign</button></form>' +
    '<div class="table-wrap"><table><thead><tr><th>Activity</th><th>Student</th><th>Date</th><th>Status</th><th></th></tr></thead><tbody>' +
    rows + "</tbody></table></div></div>";

  $("#assignForm").onsubmit = async function (e) {
    e.preventDefault();
    const checked = document.querySelectorAll("input[name=stu]:checked");
    if (checked.length === 0) {
      toast("Select at least one student", true);
      return;
    }
    try {
      for (let i = 0; i < checked.length; i++) {
        await api("/assigned-activities", {
          method: "POST",
          body: {
            activityId: Number($("#a_activity").value),
            studentId: Number(checked[i].value),
            assignedDate: $("#a_date").value,
          },
        });
      }
      toast("Assigned to " + checked.length + (checked.length > 1 ? " students" : " student"));
      await loadData();
    } catch (err) {
      toast(err.message, true);
    }
  };
}

async function deleteAssignment(id) {
  if (!confirm("Delete this assignment?")) return;
  try {
    await api("/assigned-activities/" + id, { method: "DELETE" });
    toast("Assignment deleted");
    await loadData();
  } catch (err) {
    toast(err.message, true);
  }
}

/* ---------- submissions ---------- */

function renderSubmissions() {
  let filterOptions = "";
  const filters = ["ALL", "SUBMITTED", "REVIEWED"];
  for (let i = 0; i < filters.length; i++) {
    filterOptions += "<option" + (filters[i] === submissionFilter ? " selected" : "") + ">" + filters[i] + "</option>";
  }

  let rows = "";
  for (let i = 0; i < submissions.length; i++) {
    const s = submissions[i];
    if (submissionFilter !== "ALL" && s.status !== submissionFilter) continue;

    const assignment = findById(assignments, s.assignmentId);
    const activityName = assignment ? assignment.activityTitle : "Assignment #" + s.assignmentId;
    const marks = s.marks === null || s.marks === undefined ? "-" : s.marks;

    rows += "<tr><td>" + esc(s.studentName) + "</td><td>" + esc(activityName) + "</td><td>" + fileLink(s);
    if (s.remarks) rows += '<br><small style="color:var(--muted)">' + esc(s.remarks) + "</small>";
    rows += "</td><td>" + fmtDateTime(s.submittedAt) + "</td><td>" + badge(s.status) + "</td><td>" + marks + "</td>" +
      '<td style="white-space:nowrap"><button class="btn ghost" onclick="reviewSubmission(' + s.id + ')">' +
      (s.status === "REVIEWED" ? "Re-review" : "Review") + "</button> " +
      '<button class="btn danger" onclick="deleteSubmission(' + s.id + ')">Delete</button></td></tr>';
  }
  if (rows === "") {
    rows = '<tr><td colspan="7" style="text-align:center;color:var(--muted)">No submissions</td></tr>';
  }

  $("#panel").innerHTML = '<div class="field" style="max-width:220px"><select id="subFilter">' + filterOptions + "</select></div>" +
    '<div class="table-wrap"><table><thead><tr><th>Student</th><th>Activity</th><th>File</th><th>Submitted</th><th>Status</th><th>Marks</th><th></th></tr></thead><tbody>' +
    rows + "</tbody></table></div>";

  $("#subFilter").onchange = function (e) {
    submissionFilter = e.target.value;
    renderSubmissions();
  };
}

function reviewSubmission(id) {
  const s = findById(submissions, id);
  const oldMarks = s.marks === null || s.marks === undefined ? "" : s.marks;

  const dlg = openDialog("Review: " + esc(s.studentName),
    '<p class="pre"><b>' + fileLink(s) + "</b>" + (s.remarks ? "\n" + esc(s.remarks) : "") + "</p><br>" +
    '<form id="revForm">' +
    '<div class="field"><label>Marks (0-100)</label><input type="number" id="marks" min="0" max="100" required value="' + oldMarks + '"></div>' +
    '<div class="field"><label>Feedback</label><textarea id="feedback" required>' + esc(s.feedback) + "</textarea></div>" +
    '<button class="btn" type="submit">Save review</button></form>');

  $("#revForm", dlg).onsubmit = async function (e) {
    e.preventDefault();
    const marks = encodeURIComponent($("#marks", dlg).value);
    const feedback = encodeURIComponent($("#feedback", dlg).value.trim());
    try {
      await api("/submissions/" + id + "?marks=" + marks + "&feedback=" + feedback, { method: "PUT" });
      dlg.close();
      toast("Review saved");
      await loadData();
    } catch (err) {
      toast(err.message, true);
    }
  };
}

async function deleteSubmission(id) {
  if (!confirm("Delete this submission?")) return;
  try {
    await api("/submissions/" + id, { method: "DELETE" });
    toast("Submission deleted");
    await loadData();
  } catch (err) {
    toast(err.message, true);
  }
}

/* ---------- students ---------- */

function renderStudents() {
  const students = getStudents();
  let rows = "";
  for (let i = 0; i < students.length; i++) {
    const u = students[i];
    let assigned = 0;
    let completed = 0;
    for (let j = 0; j < assignments.length; j++) {
      if (assignments[j].studentId === u.id) {
        assigned++;
        if (assignments[j].status === "COMPLETED") completed++;
      }
    }
    rows += "<tr><td>" + esc(u.name) + "</td><td>" + esc(u.rollNo) + "</td><td>" + esc(u.school) + "</td><td>" +
      esc(u.email) + "</td><td>" + assigned + "</td><td>" + completed + "</td></tr>";
  }
  if (rows === "") {
    rows = '<tr><td colspan="6" style="text-align:center;color:var(--muted)">No students registered yet</td></tr>';
  }

  $("#panel").innerHTML = '<div class="table-wrap"><table><thead><tr><th>Name</th><th>Roll No</th><th>School</th><th>Email</th><th>Assigned</th><th>Completed</th></tr></thead><tbody>' +
    rows + "</tbody></table></div>";
}

startPage();
