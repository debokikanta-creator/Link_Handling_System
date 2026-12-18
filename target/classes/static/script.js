function loadLinks() {
    fetch("/links")
    .then(res => res.json())
    .then(data => {
        let list = document.getElementById("list");
        list.innerHTML = "";

        data.forEach((link, index) => {
            let div = document.createElement("div");

            div.innerHTML = `
                <a href="#" onclick="openLink('${link.url}', ${index}); return false;">
                    ${link.url}
                </a>

                <p>Purpose: ${link.purpose}</p>
                <p>Visits: ${link.visits}</p>

                <button onclick="deleteLink(${index})">❌ Delete</button>
                <hr>
            `;

            list.appendChild(div);
        });
    });
}

function addLink() {
    let url = document.getElementById("url").value;

    fetch("/add?url=" + encodeURIComponent(url), {
        method: "POST"
    })
    .then(res => res.text())
    .then(msg => {

        if (msg === "Invalid Link") {
            alert("❌ Invalid Link");
        } 
        else if (msg === "Fraudulent Link") {
            alert("🚨 Fraudulent Link");
        } 
        else {
            loadLinks();
        }

        document.getElementById("url").value = "";
    });
}

function openLink(url, index) {
    fetch("/visit/" + index, { method: "POST" })
    .then(() => {
        setTimeout(() => loadLinks(), 200);
        window.open(url, "_blank");
    });
}

function deleteLink(index) {
    fetch("/delete/" + index, { method: "DELETE" })
    .then(() => loadLinks());
}

window.onload = loadLinks;