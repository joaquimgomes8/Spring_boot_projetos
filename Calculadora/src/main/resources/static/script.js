function somar() {

    const number_1 = Number(document.getElementById("number_1").value);
    const number_2 = Number(document.getElementById("number_2").value);
    const resultado = number_1 + number_2;

    document.getElementById("div_resultado").innerText = "Resultado: " + resultado;
}

function subtrair(){
    const number_1 = Number(document.getElementById("number_1").value);
    const number_2 = Number(document.getElementById("number_2").value);
    const resultado = number_1 - number_2;

    document.getElementById("div_resultado").innerText = "Resultado: " + resultado;
}

function multiplicar(){
    const number_1 = Number(document.getElementById("number_1").value);
    const number_2 = Number(document.getElementById("number_2").value);
    if(number_1 == 0){
        document.getElementById("div_resultado").innerText = "Numerador nao pode ser zero: ";
    }else{
        const resultado = number_1 * number_2;
        document.getElementById("div_resultado").innerText = "Resultado: " + resultado;
    }

}

function dividir(){
    const number_1 = Number(document.getElementById("number_1").value);
    const number_2 = Number(document.getElementById("number_2").value);
    if(number_2 == 0){
        document.getElementById("div_resultado").innerText = "Denominador nao pode ser zero!: ";
    }else{
        const resultado = number_1 / number_2;
        document.getElementById("div_resultado").innerText = "Resultado: " + resultado;
    }

}