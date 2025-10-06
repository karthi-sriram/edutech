window.addEventListener("DOMContentLoaded",()=>{

  const rolesJson = localStorage.getItem("roles");
  const roles=JSON.parse(rolesJson);
  const rolegrid=document.getElementById("rolegrid");


  for(let i=0;i<roles.length;i++){

        const role=roles[i];
        const roleName=role.roleName;
        const roleUrl=`/ui/view/${roleName.toLowerCase()}-dashboard`;

        const col=document.createElement("div");
        col.className="col d-flex justify-content-center";

        const card=document.createElement("div");
        card.className="card role-card text-white bg-secondary h-100 text-center";
        card.setAttribute("data-url", roleUrl);

        card.addEventListener("click",()=>{
        window.location.href=roleUrl;
        });

        const img = document.createElement("img");
        img.src = "/images/usericon.png";
        img.className = "role-icon";
        img.alt = "User Icon";

        const cardBody = document.createElement("div");
        cardBody.className = "card-body d-flex flex-column justify-content-center card-role";

        const title=document.createElement("h5");
        title.className="card-title";
        title.textContent=roleName;

        cardBody.appendChild(title);
        card.appendChild(img);
        card.appendChild(cardBody);
        col.appendChild(card);
        rolegrid.appendChild(col);


  }

});
