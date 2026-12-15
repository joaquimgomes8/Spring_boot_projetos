async function salvar(){
    await fetch("/calculadora/registrar", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({valor: document.getElementById("valor").value})
    });
    document.getElementById("valor").value = "";
}