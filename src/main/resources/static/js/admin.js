

// Hide all content sections
function hideAllContents() {
  document.getElementById("allCards").classList.add("d-none");
  document.querySelector(".defaultUser").classList.add("d-none");
  document.getElementById("row-selection").classList.add("d-none");
  document.querySelector(".selectroleradionbtn").classList.add("d-none");
  document.getElementById("statAdminForm").classList.add("d-none");
}


// Generate user table HTML
function generateUserTable(data) {
  let table = `<table class='table table-bordered table-striped' id="usertable">
    <thead class="table-dark">
      <tr>
        <th scope="col">User ID</th>
        <th scope="col">User Name</th>
        <th scope="col">Email ID</th>
        <th scope="col">Action</th>
      </tr>
    </thead>
    <tbody>`;

  data.forEach(user => {
    table += `<tr>
      <td>${user.userId}</td>
      <td>${user.userName}</td>
      <td>${user.email}</td>
      <td><button class="btn btn-primary btn-sm buttonclass" data-userid="${user.userId}" data-username="${user.userName}">Assign Role</button></td>
    </tr>`;
  });

  table += `</tbody></table>`;
  return table;
}



// Generate role selection form
function generateUserRoleSelection(data, userId, userName) {
  const allowedRoles = ["STATEADMIN", "DISTRICTADMIN", "SCHOOLADMIN"];

  let selectionform = `<form class="mt-5">
    <div class="mb-3">
      <label class="form-label fw-bold">User ID</label>
      <input class="form-control" type="text" name="userId" id="userid" value="${userId}" readonly>
    </div>
    <div class="mb-3">
      <label class="form-label fw-bold">User Name</label>
      <input class="form-control" type="text" name="userName" id="username" value="${userName}" readonly>
    </div>
    <div class="mb-3">
      <label class="form-label fw-bold">Select Role</label>
      <div class="dropdown">
        <button id="roleButton" class="btn btn-secondary dropdown-toggle w-100" type="button" data-bs-toggle="dropdown" aria-expanded="false">
          Choose Role
        </button>
        <ul class="dropdown-menu dropdown-menu-dark w-100">`;

  data.forEach((role) => {
    if (allowedRoles.includes(role.roleName)) {
      selectionform += `<li><a class="dropdown-item role-item" href="#" data-role="${role.roleName}" data-role-id="${role.roleId}">${role.roleName}</a></li>`;
    }
  });

  selectionform += `</ul>
      </div>
    </div>
  </form>`;

  return selectionform;
}



// Initialize when DOM is loaded
document.addEventListener("DOMContentLoaded", function () {
  const assignrole = document.getElementById("assignrole");
  if (!assignrole) {
    console.error("Assign role icon not found!");
    return;
  }

  // Click handler for assign role icon
  assignrole.addEventListener("click", async function (e) {
    e.preventDefault();
    console.log("Assign role icon clicked");

    hideAllContents();

    // Show only the user table section
    document.querySelector(".defaultUser").classList.remove("d-none");

    try {
      const response = await fetch("http://localhost:8080/getDefaultUser", {
        method: "GET",
        headers: {
          "Content-Type": "application/json"
        }
      });

      if (!response.ok) {
        throw new Error("Network response was not ok");
      }

      const data = await response.json();
      console.log("Users fetched:", data);

      document.getElementById("output").innerHTML = generateUserTable(data);

      // Attach click handlers to all "Assign Role" buttons
      attachAssignRoleHandlers();

    } catch (error) {
      console.error("Fetch error:", error);
      document.getElementById("output").innerHTML = "<div class='alert alert-danger'>Error fetching data. Please try again.</div>";
    }
  });
});

// Attach event handlers to Assign Role buttons
function attachAssignRoleHandlers() {
  const assignButtons = document.querySelectorAll(".buttonclass");
  console.log("Attaching handlers to", assignButtons.length, "buttons");

  assignButtons.forEach(button => {
    button.addEventListener("click", async function (e) {
      e.preventDefault();

      const userId = this.getAttribute("data-userid");
      const userName = this.getAttribute("data-username");
      console.log("Assign role clicked for user:", userId, userName);

      // Hide everything and show role selection
      hideAllContents();
      document.getElementById("row-selection").classList.remove("d-none");
      document.querySelector(".selectroleradionbtn").classList.remove("d-none");

      try {
        const response = await fetch("http://localhost:8080/getListOfRoles", {
          method: "GET",
          headers: {
            "Content-Type": "application/json"
          }
        });

        if (!response.ok) {
          throw new Error("Network response was not ok");
        }

        const data = await response.json();
        console.log("Roles fetched:", data);

        // Generate and display role selection form
        document.querySelector(".selectroleradionbtn").innerHTML = generateUserRoleSelection(data, userId, userName);

        // Attach role item click handlers
        attachRoleSelectionHandlers(userId);

      } catch (error) {
        console.error("Error fetching roles:", error);
        document.querySelector(".selectroleradionbtn").innerHTML = "<div class='alert alert-danger'>Error fetching roles. Please try again.</div>";
      }
    });
  });
}

// Attach handlers for role selection
function attachRoleSelectionHandlers(userId) {
  document.querySelectorAll(".role-item").forEach(item => {
    item.addEventListener("click", function (e) {
      e.preventDefault();

      const selectedRole = this.getAttribute("data-role-id");
      const selectedRoleName = this.getAttribute("data-role");
      const selectedUserId = document.getElementById("userid").value;

      console.log("Role selected:", selectedRoleName, "for user:", selectedUserId);

      // Update button text
      document.getElementById("roleButton").textContent = selectedRoleName;

      if (selectedRoleName === "STATEADMIN") {
        hideAllContents();
        document.getElementById("row-selection").classList.remove("d-none");
        document.querySelector(".selectroleradionbtn").classList.remove("d-none");
        document.getElementById("statAdminForm").classList.remove("d-none");
        loadStateDropDown(selectedUserId, selectedRole);
      }
      else if (selectedRoleName === "DISTRICTADMIN") {
        hideAllContents();
        document.getElementById("row-selection").classList.remove("d-none");
        document.querySelector(".selectroleradionbtn").classList.remove("d-none");
        document.getElementById("statAdminForm").classList.remove("d-none");
        loadDistrictAdminDropDown(selectedUserId, selectedRole);
      }
      //Changed selectedRole to selectedRoleName and fixed class/id names
      else if (selectedRoleName === "SCHOOLADMIN") {
        hideAllContents();
        document.getElementById("row-selection").classList.remove("d-none");
        document.querySelector(".selectroleradionbtn").classList.remove("d-none");
        document.getElementById("statAdminForm").classList.remove("d-none");
        loadSchoolDropDown(selectedUserId, selectedRole);
      }
    });
  });
}


// STATE ADMIN FUNCTIONS

// Load state dropdown for State Admin
async function loadStateDropDown(selectedUserId, selectedRole) {
  try {
    const response = await fetch("http://localhost:8080/getAllState", {
      method: "GET",
      headers: {
        "Content-Type": "application/json"
      }
    });

    if (!response.ok) {
      throw new Error("Failed to fetch states");
    }

    const states = await response.json();
    console.log("States fetched:", states);

    let dropDownHTML = `
    <form id="stateForm">
      <div class="mb-3">
        <label for="selectState" class="form-label fw-bold">Select State:</label>
        <select id="selectState" class="form-select">
          <option value="">Choose State</option>`;

    states.forEach(state => {
      dropDownHTML += `<option value="${state.stateId}">${state.stateName}</option>`;
    });

    dropDownHTML += `</select>
      </div>
      <button class="btn btn-primary w-100" type="submit">Submit</button>
      <div class="alert alert-info mt-3 d-none responsemessage"></div>
    </form>`;

    document.getElementById("stateDropdownContainer").innerHTML = dropDownHTML;

    // Attach submit handler
    document.getElementById("stateForm").addEventListener("submit", async function(event) {
      event.preventDefault();

      const selectedState = document.getElementById("selectState").value;

      if (!selectedState) {
        alert("Please select a state");
        return;
      }

      const payLoad = {
        usersVO: {
          userId: Number(selectedUserId)
        },
        rolesVO: {
          roleId: Number(selectedRole)
        },
        stateVO: {
          stateId: Number(selectedState)
        }
      };

      console.log("State Admin Payload:", payLoad);

      try {
        const response = await fetch("http://localhost:8080/assignStateAdminRole", {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify(payLoad)
        });

        if (!response.ok) {
          throw new Error("Network response was not ok");
        }

        const data = await response.json();
        console.log("Success:", data);

        const messageDiv = document.querySelector(".responsemessage");
        messageDiv.textContent = data.response || "Role assigned successfully!";
        messageDiv.classList.remove("d-none");
        messageDiv.classList.add("alert-success");
        messageDiv.classList.remove("alert-danger");
        messageDiv.classList.remove("alert-info");

      } catch (error) {
        console.error("Error:", error);
        const messageDiv = document.querySelector(".responsemessage");
        messageDiv.textContent = "Error assigning role: " + error.message;
        messageDiv.classList.remove("d-none");
        messageDiv.classList.add("alert-danger");
        messageDiv.classList.remove("alert-success");
        messageDiv.classList.remove("alert-info");
      }
    });

  } catch (error) {
    console.error("Error loading states:", error);
    document.getElementById("stateDropdownContainer").innerHTML = "<div class='alert alert-danger'>Error loading states</div>";
  }
}

// DISTRICT ADMIN FUNCTIONS


// Load district dropdown for District Admin
async function loadDistrictAdminDropDown(selectedUserId, selectedRole) {
  try {
    const response = await fetch("http://localhost:8080/getAllState", {
      method: "GET",
      headers: {
        "Content-Type": "application/json"
      }
    });

    if (!response.ok) {
      throw new Error("Network response was not ok");
    }

    const states = await response.json();
    console.log("States fetched for district admin:", states);

    let formHTML = `<form id="districtAdminForm">
      <div class="mb-3">
        <label for="selectState" class="form-label fw-bold">Select State:</label>
        <select id="selectState" class="form-select">
          <option value="">Choose State</option>
        </select>
      </div>
      <div class="mb-3">
        <label for="selectDistrict" class="form-label fw-bold">Select District:</label>
        <select id="selectDistrict" class="form-select" disabled>
          <option value="">Choose District</option>
        </select>
      </div>
      <button type="button" class="btn btn-primary w-100" id="submitDistrict">Submit</button>
      <div class="alert alert-info mt-3 d-none responsemessage"></div>
    </form>`;

    document.getElementById('stateDropdownContainer').innerHTML = formHTML;

    const stateSelect = document.getElementById('selectState');
    const districtSelect = document.getElementById('selectDistrict');

    // Populate states
    states.forEach(state => {
      const option = document.createElement("option");
      option.value = state.stateId;
      option.textContent = state.stateName;
      stateSelect.appendChild(option);
    });

    // Handle state change
    stateSelect.addEventListener("change", async function () {

      const choosedState = this.value;
      districtSelect.innerHTML = '<option value="">Choose District</option>';
      districtSelect.disabled = true;

      if (!choosedState)
      return;

      try {
        const districtResponse = await fetch(`http://localhost:8080/getDistrictOfSpecificState/${choosedState}`, {
          method: "GET",
          headers: {
            "Content-Type": "application/json"
          }
        });

        if (!districtResponse.ok) {
          throw new Error("Failed to fetch districts");
        }

        const districts = await districtResponse.json();
        console.log("Districts fetched:", districts);

        districts.forEach(d => {
          const option = document.createElement("option");
          option.value = d.district_Id;
          option.textContent = d.district_Name;
          districtSelect.appendChild(option);
        });

        districtSelect.disabled = false;

      }

      catch (error) {
        console.error("Error loading districts:", error);
        alert("Error loading districts");
      }

    });

    // Handle submit button
      document.getElementById("submitDistrict").addEventListener("click", async function() {
      const selectedState = stateSelect.value;
      const selectedDistrict = districtSelect.value;

      if (!selectedState || !selectedDistrict) {
        alert("Please select both state and district");
        return;
      }

      const payLoad = {
        usersVO: {
          userId: Number(selectedUserId)
        },
        rolesVO: {
          roleId: Number(selectedRole)
        },
        districtVO: {
          districtId: Number(selectedDistrict)
        }
      };

      console.log("District Admin Payload:", payLoad);

      try {
        const response = await fetch("http://localhost:8080/assignDistrictAdminRole", {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify(payLoad)
        });

        if (!response.ok) {
          throw new Error("Network response was not ok");
        }

        const data = await response.json();
        console.log("Success:", data);

        const messageDiv = document.querySelector(".responsemessage");
        messageDiv.textContent = data.response || "Role assigned successfully!";
        messageDiv.classList.remove("d-none");
        messageDiv.classList.add("alert-success");
        messageDiv.classList.remove("alert-danger");
        messageDiv.classList.remove("alert-info");

      } catch (error) {
        console.error("Error:", error);
        const messageDiv = document.querySelector(".responsemessage");
        messageDiv.textContent = "Error assigning role: " + error.message;
        messageDiv.classList.remove("d-none");
        messageDiv.classList.add("alert-danger");
        messageDiv.classList.remove("alert-success");
        messageDiv.classList.remove("alert-info");
      }
    });

  } catch (error) {
    console.error("Error loading states:", error);
    document.getElementById("stateDropdownContainer").innerHTML = "<div class='alert alert-danger'>Error loading states</div>";
  }
}
//-------------------------------------------------------------------------------------------------------------------------------------------------------------
async function loadSchoolDropDown(selectedUserId, selectedRole) {
    try {
        const response = await fetch(`http://localhost:8080/getAllState`, {
            method: "GET",
            headers: {
                "Content-Type": "application/json"
            }
        });

        if (!response.ok) {
            throw new Error("Failed to fetch states");
        }

        const states = await response.json();
        console.log("getAllStates", states);

        let formHTML = `
            <form id="schoolAdminForm">
                <div class="mb-3">
                    <label for="selectState" class="form-label fw-bold">Select State:</label>
                    <select id="selectState" class="form-select">
                        <option value="">Choose State</option>
                    </select>
                </div>

                <div class="mb-3">
                    <label for="selectDistrict" class="form-label fw-bold">Select District:</label>
                    <select id="selectDistrict" class="form-select" disabled>
                        <option value="">Choose District</option>
                    </select>
                </div>

                <div class="mb-3">
                    <label for="selectSchool" class="form-label fw-bold">Select School:</label>
                    <select id="selectSchool" class="form-select" disabled>
                        <option value="">Choose School</option>
                    </select>
                </div>

                <button type="button" class="btn btn-primary w-100" id="submitSchool">Submit</button>
                <div class="alert alert-info mt-3 d-none responsemessage"></div>
            </form>
        `;

        document.getElementById('stateDropdownContainer').innerHTML = formHTML;

        const stateSelect = document.getElementById('selectState');
        const districtSelect = document.getElementById('selectDistrict');
        const schoolSelect = document.getElementById('selectSchool');

        // Populate states
        states.forEach(state => {
            const option = document.createElement("option");
            option.value = state.stateId;
            option.textContent = state.stateName;
            stateSelect.appendChild(option);
        });

        // STATE CHANGE
        stateSelect.addEventListener("change", async function () {
            const choosedState = this.value;

            // Reset district and school dropdowns
            districtSelect.innerHTML = '<option value="">Choose District</option>';
            schoolSelect.innerHTML = '<option value="">Choose School</option>';
            districtSelect.disabled = true;
            schoolSelect.disabled = true;

            if (!choosedState) return;

            try {
                const districtResponse = await fetch(`http://localhost:8080/getDistrictOfSpecificState/${choosedState}`, {
                    method: "GET",
                    headers: {
                        "Content-Type": "application/json"
                    }
                });

                if (!districtResponse.ok) {
                    throw new Error("Failed to fetch districts");
                }

                const districts = await districtResponse.json();
                console.log("districts:", districts);

                districts.forEach(district => {
                    const option = document.createElement("option");
                    option.value = district.district_Id;        // Fixed: Added underscore
                    option.textContent = district.district_Name; // Fixed: Added underscore
                    districtSelect.appendChild(option);
                });

                districtSelect.disabled = false;
            } catch (error) {
                console.error("Error loading districts:", error);
                alert("Error loading districts");
            }
        });

        // DISTRICT CHANGE
        districtSelect.addEventListener("change", async function () {
            const choosedDistrict = this.value;
            schoolSelect.innerHTML = '<option value="">Choose School</option>';
            schoolSelect.disabled = true;

            if (!choosedDistrict) return;

            try {
                const schoolResponse = await fetch(`http://localhost:8080/getSchoolOfSpecificDistrict/${choosedDistrict}`, {
                    method: "GET",
                    headers: {
                        "Content-Type": "application/json"
                    }
                });

                if (!schoolResponse.ok) {
                    throw new Error("Failed to fetch schools");
                }

                const schools = await schoolResponse.json();
                console.log("schools:", schools);

                if (schools.length === 0) {
                    console.log("No schools found for this district");
                    schoolSelect.innerHTML = '<option value="">No schools available</option>';
                    return;
                }

                schools.forEach(school => {
                    const option = document.createElement("option");
                    option.value = school.schoolId;
                    option.textContent = school.schoolName;
                    schoolSelect.appendChild(option);
                });

                schoolSelect.disabled = false;

            } catch (error) {
                console.error("Error loading schools:", error);
                alert("Error loading schools: " + error.message);
            }
        });

        // SUBMIT BUTTON HANDLER
        document.getElementById("submitSchool").addEventListener("click", async function() {
            const selectedState = stateSelect.value;
            const selectedDistrict = districtSelect.value;
            const selectedSchool = schoolSelect.value;

            if (!selectedState || !selectedDistrict || !selectedSchool) {
                alert("Please select state, district, and school");
                return;
            }

            const payLoad = {
                usersVO: {
                    userId: Number(selectedUserId)
                },
                rolesVO: {
                    roleId: Number(selectedRole)
                },
                schoolVO: {
                    schoolId: Number(selectedSchool)
                }
            };

            console.log("School Admin Payload:", payLoad);

            try {
                const response = await fetch("http://localhost:8080/assignSchoolAdminRole", {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(payLoad)
                });

                if (!response.ok) {
                    throw new Error("Network response was not ok");
                }

                const data = await response.json();
                console.log("Success:", data);

                const messageDiv = document.querySelector(".responsemessage");
                messageDiv.textContent = data.response || "School Admin role assigned successfully!";
                messageDiv.classList.remove("d-none");
                messageDiv.classList.add("alert-success");
                messageDiv.classList.remove("alert-danger");
                messageDiv.classList.remove("alert-info");

            } catch (error) {
                console.error("Error:", error);
                const messageDiv = document.querySelector(".responsemessage");
                messageDiv.textContent = "Error assigning role: " + error.message;
                messageDiv.classList.remove("d-none");
                messageDiv.classList.add("alert-danger");
                messageDiv.classList.remove("alert-success");
                messageDiv.classList.remove("alert-info");
            }
        });

    }
     catch (error) {
        console.error("Error loading states:", error);
        document.getElementById("stateDropdownContainer").innerHTML = "<div class='alert alert-danger'>Error loading states</div>";
    }
}