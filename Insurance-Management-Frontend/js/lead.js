if(!getToken()) window.location.href="index.html";

loadLeads();

async function loadLeads(){

    try{

        const leads=await apiRequest("/leads");
        const tbody=document.getElementById("leadTableBody");
        const role=localStorage.getItem("role");

        tbody.innerHTML="";

        leads.forEach(lead=>{

            let actions=`<button onclick="editLead(${lead.leadId})">Edit</button>`;

            if(role==="ADMIN"){
                actions+=`<button onclick="deleteLead(${lead.leadId})">Delete</button>`;
            }

            tbody.innerHTML+=`
            <tr>
                <td>${lead.leadId}</td>
                <td>${lead.prospectName}</td>
                <td>${lead.contactInfo}</td>
                <td>${lead.referralSource}</td>
                <td>${lead.leadStatus}</td>
                <td>${lead.assignedAgentName}</td>
                <td>${actions}</td>
            </tr>`;
        });

    }catch(error){

        alert(error.message);

    }
}

function showForm(){
    document.getElementById("leadForm").style.display="block";
    document.getElementById("formTitle").innerHTML="Add Lead";
    document.querySelector("button[onclick='saveLead()']").style.display="inline-block";
    document.querySelector("button[onclick='updateLead()']").style.display="none";
    clearForm();
}

function hideForm(){
    document.getElementById("leadForm").style.display="none";
}

function clearForm(){
    document.getElementById("leadId").value="";
    document.getElementById("prospectName").value="";
    document.getElementById("contactInfo").value="";
    document.getElementById("referralSource").value="";
    document.getElementById("leadStatus").value="NEW";
    document.getElementById("assignedAgentName").value="";
}

async function saveLead(){

    const lead={
        prospectName:document.getElementById("prospectName").value,
        contactInfo:document.getElementById("contactInfo").value,
        referralSource:document.getElementById("referralSource").value,
        leadStatus:document.getElementById("leadStatus").value,
        assignedAgentName:document.getElementById("assignedAgentName").value
    };

    try{
        await apiRequest("/leads","POST",lead);
        alert("Lead Added Successfully.");
        hideForm();
        loadLeads();
    }catch(error){
        alert(error.message);
    }
}

async function editLead(id){

    try{

        const lead=await apiRequest("/leads/"+id);

        showForm();

        document.getElementById("formTitle").innerHTML="Update Lead";

        document.querySelector("button[onclick='saveLead()']").style.display="none";
        document.querySelector("button[onclick='updateLead()']").style.display="inline-block";

        document.getElementById("leadId").value=lead.leadId;
        document.getElementById("prospectName").value=lead.prospectName;
        document.getElementById("contactInfo").value=lead.contactInfo;
        document.getElementById("referralSource").value=lead.referralSource;
        document.getElementById("leadStatus").value=lead.leadStatus;
        document.getElementById("assignedAgentName").value=lead.assignedAgentName;

    }catch(error){
        alert(error.message);
    }
}

async function updateLead(){

    const id=document.getElementById("leadId").value;

    const lead={
        prospectName:document.getElementById("prospectName").value,
        contactInfo:document.getElementById("contactInfo").value,
        referralSource:document.getElementById("referralSource").value,
        leadStatus:document.getElementById("leadStatus").value,
        assignedAgentName:document.getElementById("assignedAgentName").value
    };

    try{
        await apiRequest("/leads/"+id,"PUT",lead);
        alert("Lead Updated Successfully.");
        hideForm();
        loadLeads();
    }catch(error){
        alert(error.message);
    }
}

async function deleteLead(id){

    const role=localStorage.getItem("role");

    if(role!=="ADMIN"){
        alert("Only ADMIN can delete leads.");
        return;
    }

    if(!confirm("Are you sure you want to delete this lead?")) return;
    try{
        await apiRequest("/leads/"+id,"DELETE");
        alert("Lead Deleted Successfully.");
        loadLeads();
    }catch(error){
        alert(error.message);
    }
}

function logout(){
    removeToken();
    localStorage.removeItem("role");
    window.location.href="index.html";
}
