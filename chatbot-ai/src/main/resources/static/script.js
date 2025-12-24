const chatBox = document.getElementById("chatBox");
const input = document.getElementById("messageInput");

input.addEventListener("keypress", function (e) {
    if (e.key === "Enter") {
        sendMessage();
    }
});

function addMessage(text, sender) {
    const div = document.createElement("div");
    div.className = "message " + sender;
    div.innerText = text;
    chatBox.appendChild(div);
    chatBox.scrollTop = chatBox.scrollHeight;
}

function sendMessage() {
    const message = input.value.trim();
    if (!message) return;

    addMessage(message, "user");
    input.value = "";

    addMessage("Typing...", "bot");

    fetch("http://localhost:8080/api/chat", {
        method: "POST",
        headers: { "Content-Type": "text/plain" },
        body: message
    })
    .then(res => res.text())
    .then(reply => {
        chatBox.lastChild.remove(); // remove typing
        addMessage(reply, "bot");
    })
    .catch(err => {
        chatBox.lastChild.remove();
        addMessage("Error contacting server", "bot");
    });
}
