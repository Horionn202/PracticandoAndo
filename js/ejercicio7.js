
const btn = document.getElementById("btn");
const campo = document.getElementById("campo");
const resultado = document.getElementById("resultado");
const titulo = document.getElementById("titulo");
const btnReset = document.getElementById("btnReset");
const btnTarea = document.getElementById("btnTarea");
const campoTarea = document.getElementById("campoTarea");
const li = document.createElement("li");
const lista = document.getElementById("lista");
const numero = document.getElementById("numero");
const btnSuma = document.getElementById("btnSuma");
const btnResta = document.getElementById("btnResta");
let contador = 0;
const listaFrutas = document.getElementById("listaFrutas");
const busqueda = document.getElementById("busqueda");

btn.addEventListener("click", () =>{

        titulo.style.color = "blue";
        resultado.textContent = campo.value;
})

btnReset.addEventListener("click",() =>{
    titulo.style.color = ""
    resultado.textContent = campo.value = "";
})

btnTarea.addEventListener("click",()=>{
    li.textContent = campoTarea.value;
    lista.appendChild(li);
})

btnSuma.addEventListener("click",() => {
    contador++;
    numero.textContent = contador;
    cambioColor();
})

btnResta.addEventListener("click",() =>{
    contador--;
    numero.textContent = contador;
    cambioColor();
})

function cambioColor() {
    if (contador >= 0 ){
        numero.style.color = "green";
    } else if( contador < 0  ){
        numero.style.color = "red"
    }
}


busqueda.addEventListener("input",()=>{
    const texto = busqueda.value;
    const items = listaFrutas.querySelectorAll("li");
    items.forEach(item =>{
       if(item.textContent.includes(texto)){
        item.style.display = "";
       } else {
        item.style.display = "none";
       }
    })
    
})






