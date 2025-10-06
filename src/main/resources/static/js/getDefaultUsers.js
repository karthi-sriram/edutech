fetch("http://localhost:8080/getDefaultUser", {
  method: "GET",
  headers: {
    "Content-Type": "application/json"
  }
})
.then(response => {
  if (!response.ok) {
    throw new Error("Network response was not ok");
  }
  return response.json();
})
.then(data => {
  console.log("dataReceived:", data);
  document.getElementById("output").innerHTML = generateUserTable(data);
})
.catch(error => {
  console.error("Fetch error:", error);
  document.getElementById("output").innerHTML = "Error fetching data.";
});


function generateUserTable(data) {
  let table = `<table class='table table-bordered table-striped'>
    <thead>
      <tr>
        <th scope="col">UserID</th>
        <th scope="col">UserName</th>
        <th scope="col">EmailId</th>
        <th scope="col">Assignrole</th>
      </tr>
    </thead>
    <tbody class="table-group-divider">`;

  data.forEach(user => {
    table += `<tr>
      <td>${user.userId}</td>
      <td>${user.userName}</td>
      <td>${user.email}</td>
      <td><a href="https://example.com/add-user">➕</a></td>
    </tr>`;
  });

  table += `</tbody></table>`;
  return table;
}

